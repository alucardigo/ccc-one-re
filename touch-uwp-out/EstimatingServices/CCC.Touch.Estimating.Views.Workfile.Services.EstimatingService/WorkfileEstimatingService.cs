using System;
using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;
using CCC.APD.Estimating;
using CCC.APD.Estimating.DomainObjects;
using CCC.APD.Estimating.Utility;
using CCC.Touch.DomainObjects;
using CCC.Touch.DomainObjects.Aftermarket;
using CCC.Touch.DomainObjects.Authentication;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Estimating.LineData;
using CCC.Touch.DomainObjects.Estimating.Utility;
using CCC.Touch.DomainObjects.EventLog;
using CCC.Touch.DomainObjects.Frame;
using CCC.Touch.DomainObjects.Insurance;
using CCC.Touch.DomainObjects.Motor;
using CCC.Touch.DomainObjects.Profiles;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.DomainObjects.Rates.Extensions;
using CCC.Touch.DomainObjects.ReferenceData;
using CCC.Touch.DomainObjects.RepairMethods;
using CCC.Touch.DomainObjects.Rules;
using CCC.Touch.DomainObjects.Workfile;
using CCC.Touch.Estimating.Events;
using CCC.Touch.Estimating.Extensions;
using CCC.Touch.Estimating.Serialization.PathwaysXml;
using CCC.Touch.Estimating.Services;
using CCC.Touch.Estimating.Services.EstimatingService;
using CCC.Touch.Estimating.Services.Messages;
using CCC.Touch.Estimating.Services.Messages.EstimateLock;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Diagnostics.Tracing;
using CCC.Touch.Framework.Extensions;
using CCC.Touch.Framework.Patterns.IoC;
using CCC.Touch.Framework.Patterns.Messaging;
using CCC.Touch.Framework.Serialization;
using CCC.Touch.Framework.Threading;
using CCC.Touch.Framework.Windows.Threading;

namespace CCC.Touch.Estimating.Views.Workfile.Services.EstimatingService;

public sealed class WorkfileEstimatingService : WorkfileServiceBase, IWorkfileEstimatingService
{
	private bool _isWorkfileLoaded;

	private bool _computeInitialEstimates;

	private readonly IMessengerHub _messengerHub;

	private readonly IWorkfileRatesService _ratesService;

	private readonly IWorkfileEstimateComputationService _estimateComputationService;

	private readonly IWorkfileVehicleOptionService _vehicleOptionsService;

	private readonly Dictionary<short, EstimateLogicWrapper> _estimateLogicCollection = new Dictionary<short, EstimateLogicWrapper>();

	private List<BlendRules> _cachedBlendRules;

	private EstimateComp _cachedEstimateComp;

	private RepairFacilityEstimatics _cachedEstimatingConfig;

	private Estimate _currentEstimate;

	private AsyncLock _asyncLock = new AsyncLock();

	private Dictionary<short, Estimate> _estimates = new Dictionary<short, Estimate>();

	public bool IsChanged
	{
		get
		{
			if (!_estimateLogicCollection.Values.Any((EstimateLogicWrapper x) => x.Estimate.IsDirty))
			{
				return _estimates.Values.Any((Estimate x) => x.TrackingFlag != TrackableFlag.None);
			}
			return true;
		}
	}

	public Estimate CurrentEstimate
	{
		get
		{
			return _currentEstimate;
		}
		private set
		{
			if (_currentEstimate == null || _currentEstimate.EstimateId != value.EstimateId)
			{
				_currentEstimate = value;
				_cachedEstimateComp.CurrentEstimateId = value.EstimateId;
				signalEstimateChangedAsync(value.EstimateId);
			}
		}
	}

	public Estimate LastEstimate => Estimates.Last();

	public IEnumerable<IEstimateLine> EstimateLines => getEstimateLogic(_currentEstimate.EstimateId).Estimate.EstimateLines;

	public IEnumerable<Estimate> Estimates => _estimates.Values.Where((Estimate estimate) => estimate.EstimateType < EstimateType.CentralReviewRedline).ToArray();

	public IEnumerable<Estimate> AllEstimates => _estimates.Values.ToArray();

	public RepairFacilityEstimatics EstimatingConfig => _cachedEstimatingConfig;

	public EstimateRules EstimateRules => _cachedEstimateComp.EstimateRules;

	public EstimateSequenceType SequenceType => _cachedEstimateComp.EstimateSequenceType;

	public bool EstimateLinesExist => Estimates.Any((Estimate estimate) => estimate.Lines.Any());

	public List<BlendRules> BlendRules => _cachedBlendRules;

	public WorkfileEstimatingService(IContainer container)
		: base(container)
	{
		_messengerHub = container.Resolve<IMessengerHub>();
		_ratesService = container.Resolve<IWorkfileRatesService>();
		_estimateComputationService = container.Resolve<IWorkfileEstimateComputationService>();
		_vehicleOptionsService = container.Resolve<IWorkfileVehicleOptionService>();
		Messenger.Subscribe(this, (WorkfileEstimatingService target, EstimateRecomputedMessage message) => target.onEstimateRecomputMessageReceivedAsync(message)).RegisterWith(this);
		Messenger.Subscribe(this, (WorkfileEstimatingService target, RatesUpdatedMessage message) => target.onRatesUpdatedMessageReceivedAsync(message)).RegisterWith(this);
		Messenger.Subscribe(this, (WorkfileEstimatingService target, MotorChapterChangedMessage message) => target.onMotorChapterChangedMessageReceivedAsync(message)).RegisterWith(this);
		Messenger.Subscribe(this, (WorkfileEstimatingService target, VehicleOptionsChangedMessage message) => target.onVehicleOptionsChangedMessageReceivedAsync(message)).RegisterWith(this);
		Messenger.Subscribe(this, (WorkfileEstimatingService target, StandardVehicleChangeCompleteMessage message) => target.onStandardVehicleChangedReceivedAsync(message)).RegisterWith(this);
		Messenger.Subscribe(this, (WorkfileEstimatingService target, WorkfileLoadCompletedMessage message) => target.onWorkfileLoadCompleteAsync(message)).RegisterWith(this);
		Messenger.Subscribe(this, (WorkfileEstimatingService target, InsuranceDataChangedMessage message) => target.onInsuranceDataChangedAsync(message)).RegisterWith(this);
		Messenger.Subscribe(this, (WorkfileEstimatingService target, WorkfileLoadCompletedMessage message) => target.onWorkfileLoadCompletedMessageReceivedAsync(message)).RegisterWith(this);
	}

	public async Task<EstimateComp> GetEstimateCompAsync()
	{
		if (_cachedEstimateComp == null)
		{
			try
			{
				WorkfileEstimatingService workfileEstimatingService = this;
				_ = workfileEstimatingService._cachedEstimateComp;
				workfileEstimatingService._cachedEstimateComp = await PathwaysXmlManager.ConstructAsync<EstimateComp>();
				await _ratesService.GetRatesCompAsync();
				IWorkfileLocationService locationService = Container.Resolve<IWorkfileLocationService>();
				RepairFacilityReferenceData repairFacility = (await Container.Resolve<IReferenceDataService>().GetSingleOrDefaultAsync(new RepairFacilityReferenceDataCollection())).Dictionary[locationService.WorkfileLocation.RepairFacilityID];
				IEnumerableExtensions.ForEach(_cachedEstimateComp.Estimates, (Estimate x) =>
				{
					x.TrackingFlag = TrackableFlag.None;
				});
				if (_cachedEstimateComp.Estimates.Count == 0)
				{
					PwayWorkfile pwayWorkfile = await PathwaysXmlManager.ConstructAsync<PwayWorkfile>();
					_cachedEstimateComp.EstMgrId = pwayWorkfile.TrackingID;
					_computeInitialEstimates = true;
					string selectedVehicleOptions = Container.Resolve<IWorkfileVehicleOptionService>().SelectedVehicleOptions;
					Estimate estimate = new Estimate();
					estimate.TrackingFlag = TrackableFlag.New;
					estimate.EstimateId = 10;
					estimate.EstimateState = EstimateState.PRELIMINARY;
					estimate.VehicleOptions = selectedVehicleOptions;
					_cachedEstimateComp.Estimates.Add(estimate);
					Estimate estimate2 = new Estimate();
					estimate2.TrackingFlag = TrackableFlag.New;
					estimate2.EstimateId = 30;
					estimate2.EstimateState = EstimateState.PRELIMINARY;
					estimate2.VehicleOptions = selectedVehicleOptions;
					_cachedEstimateComp.Estimates.Add(estimate2);
					Estimate estimate3 = new Estimate();
					estimate3.TrackingFlag = TrackableFlag.New;
					estimate3.EstimateId = 51;
					estimate3.EstimateState = EstimateState.PRELIMINARY;
					estimate3.VehicleOptions = selectedVehicleOptions;
					_cachedEstimateComp.Estimates.Add(estimate3);
					_cachedEstimateComp.CurrentEstimateId = 51;
					_cachedEstimateComp.LastEstimateId = 51;
					_cachedEstimateComp.LastEstimateState = EstimateState.PRELIMINARY;
					_cachedEstimateComp.EstimateSequenceType = repairFacility.Estimatics.EstimateSequence ?? EstimateSequenceType.None;
					IProfileComponentFactory<EstimateRulesProfileComponent> profileFactory = Container.Resolve<IProfileComponentFactory<EstimateRulesProfileComponent>>();
					EstimateRuleSourceType estimateRuleSourceType = EstimateRuleSourceType.ClaimOffice;
					EstimateRulesProfileComponent estimateRulesProfileComponent = await profileFactory.CreateAsync(null, ProfileType.ClaimOffice);
					if (estimateRulesProfileComponent == null)
					{
						estimateRuleSourceType = EstimateRuleSourceType.RepairFacility;
						estimateRulesProfileComponent = await profileFactory.CreateAsync(null, ProfileType.RepairFacility);
					}
					EstimateComp cachedEstimateComp = _cachedEstimateComp;
					cachedEstimateComp.EstimateRules = await estimateRulesProfileComponent.AsEstimateRules();
					_cachedEstimateComp.EstimateRuleSourceType = estimateRuleSourceType;
				}
				_cachedEstimatingConfig = repairFacility.Estimatics.Clone();
				_cachedBlendRules = _cachedEstimatingConfig.BlendRules;
				if (_cachedBlendRules == null || _cachedBlendRules.Count == 0)
				{
					_cachedBlendRules = new List<BlendRules> { BlendRulesDefaults.DefaultBlendRules };
				}
				_estimates = _cachedEstimateComp.Estimates.ToDictionary((Estimate e) => e.EstimateId);
				_cachedEstimateComp.LastEstimateId = AllEstimates.Max((Estimate e) => e.EstimateId);
				_cachedEstimateComp.LastEstimateState = _estimates[_cachedEstimateComp.LastEstimateId].EstimateState;
				short key = ((_cachedEstimateComp.CurrentEstimateId < 200) ? _cachedEstimateComp.CurrentEstimateId : Estimates.Max((Estimate e) => e.EstimateId));
				CurrentEstimate = _estimates[key];
			}
			catch (Exception)
			{
				_cachedBlendRules = new List<BlendRules> { BlendRulesDefaults.ErrorBlendRules };
				throw;
			}
		}
		return _cachedEstimateComp;
	}

	public Estimate GetEstimate(short estimateId)
	{
		if (!_estimates.TryGetValue(estimateId, out var value))
		{
			throw new CCCException($"Invalid estimate id [{estimateId}]");
		}
		return value;
	}

	public EstimateDecorator GetEstimateDecorator(short estimateId)
	{
		if (!_estimates.TryGetValue(estimateId, out var value))
		{
			throw new CCCException($"Invalid estimate id [{estimateId}]");
		}
		return new EstimateDecorator(getEstimateLogic(value.EstimateId).Estimate);
	}

	public EstimateDecorator GetEstimateDecorator(Estimate estimate)
	{
		return new EstimateDecorator(getEstimateLogic(estimate.EstimateId).Estimate);
	}

	public void SetCurrentEstimate(short estimateId)
	{
		CurrentEstimate = _estimates[estimateId];
	}

	public IEstimateLineProperty CreateLineProperties()
	{
		short estimateId = CurrentEstimate.EstimateId;
		return EstimateLinePropertyFactory.Create(getEstimateLogic(estimateId).Estimate);
	}

	public IEstimateLineProperty CreateLineProperties(IEstimateLine estimateLine, short estimateId)
	{
		Guard.AssertRange("estimateId", estimateId, 10, 199);
		return EstimateLinePropertyFactory.Create(getEstimateLogic(estimateId).Estimate, estimateLine);
	}

	public async Task<EstimateTotals> ComputeLineCostAsync(IEstimateLineProperty estimateLineProperty, Action<IEstimateLine> action)
	{
		Estimate estimate = new Estimate
		{
			EstimateId = CurrentEstimate.EstimateId,
			ClearCoatTotal = CurrentEstimate.ClearCoatTotal
		};
		IWorkfileVehicleOptionService workfileVehicleOptionService = Container.Resolve<IWorkfileVehicleOptionService>();
		estimate.VehicleOptions = workfileVehicleOptionService.SelectedVehicleOptions;
		IEstimate estimate2 = EstimatingModule.CreateEstimate(estimate.Lines);
		EstimateDecorator estimateDecorator = new EstimateDecorator(estimate2);
		IEstimateLine estimateLine = estimate2.CreateLine();
		estimateLine.SetIDBData(new EstimateLineData());
		estimateLine.OriginalEstID = estimate.EstimateId;
		estimateLineProperty.SetPropertyToLine(estimateLine);
		action?.Invoke(estimateLine);
		estimate2.AppendLine(estimateLine, 0, string.Empty, out var _);
		await _estimateComputationService.RecomputeEstimateAsync(estimate, estimateDecorator, signalRecomputedMessage: false);
		return estimate.Totals;
	}

	public Task UpsertChargesAsync(IEnumerable<EstimateOtherCharge> updatedCharges)
	{
		return Task.Run(async () =>
		{
			Guard.RequireIsNotNull(updatedCharges, "updatedCharges");
			OtherChargesProfileComponent otherChargesProfileComponent = await Container.Resolve<IProfileComponentFactory<OtherChargesProfileComponent>>().CreateAsync(new OtherChargesProfileComponent());
			RateStruct rateStruct = Container.Resolve<IWorkfileRatesService>().CurrentRates.RateStruct;
			foreach (EstimateOtherCharge otherCharge in updatedCharges)
			{
				Guard.RequireIsNotNull(rateStruct.FindChargeCategoryBySubType(otherCharge.ChargeType), "chargeCategory");
				CurrentEstimate.OtherCharges.RemoveAll((EstimateOtherCharge x) => x.Id == otherCharge.Id);
				otherCharge.ModifiedByEstimateId = CurrentEstimate.EstimateId;
				bool flag = true;
				if (otherCharge.Quantity == 0)
				{
					flag = otherChargesProfileComponent.OtherCharges.Exists((OtherChargeProfileElement oc) => oc.Description == otherCharge.Description);
				}
				if (flag)
				{
					CurrentEstimate.OtherCharges.Add(otherCharge);
				}
			}
			CurrentEstimate.NewCopyOfEstimate = true;
			CurrentEstimate.TrackingFlag = ((CurrentEstimate.TrackingFlag != TrackableFlag.New) ? TrackableFlag.Updated : CurrentEstimate.TrackingFlag);
			return _estimateComputationService.RecomputeEstimateAsync(CurrentEstimate.EstimateType);
		});
	}

	public Task<MotorInsertLineResult> InsertManualLineAsync(int insertPosition, bool silent = false)
	{
		return Task.Run(async () =>
		{
			int actualInsertPosition = insertPosition;
			short estimateId = CurrentEstimate.EstimateId;
			EstimateLogicWrapper estimateLogic = getEstimateLogic(estimateId);
			IEstimate estimateLogic2 = estimateLogic.Estimate;
			MotorLogic motorLogic = estimateLogic.MotorLogic;
			EstimateRestorePoint restorePoint = await CreateEstimateRestorePointAsync(estimateId);
			motorLogic.CanAddEstimateLine(estimateLogic2, ref actualInsertPosition, 0);
			IEstimateLine estimateLine = estimateLogic2.CreateLine();
			estimateLogic2.InitManualLine(estimateLine);
			EstimateLineData iDBData = new EstimateLineData();
			estimateLine.SetIDBData(iDBData);
			estimateLine.LaborCategory = 1;
			IEstimateLineProperty estimateLineProperty = EstimateLinePropertyFactory.Create(estimateLogic2, estimateLine, verify: false);
			estimateLineProperty.SetLineToProperty(estimateLine);
			estimateLineProperty.PartQuantity = 1;
			estimateLineProperty.LineOperation = EstimateOperationType.Blank;
			estimateLineProperty.LaborCategory = 1;
			estimateLineProperty.SetPropertyToLine(estimateLine);
			using (await _asyncLock.LockAsync("InsertManualLineAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\EstimatingService\\WorkfileEstimatingService.cs", 448))
			{
				try
				{
					estimateLogic2.ClearAddsDeletesList();
					int key = motorLogic.DBMotorLogicAdvise(new NoPromptsMotorEvents(Container, EstimateOperationType.None, CurrentEstimate));
					estimateLogic2.InsertLine(estimateLine, 0, string.Empty, ref actualInsertPosition);
					motorLogic.DBMotorLogicUnadvise(key);
				}
				catch (Exception)
				{
					RestoreEstimateAsync(restorePoint).Wait();
					throw;
				}
			}
			await logNewLineEstimateEventAsync();
			CurrentEstimate.TrackingFlag = ((CurrentEstimate.TrackingFlag != TrackableFlag.New) ? TrackableFlag.Updated : CurrentEstimate.TrackingFlag);
			CurrentEstimate.EstimateWritten = true;
			postModifyEstimateProcessing(estimateId);
			if (!silent)
			{
				await signalEstimateChangedAsync(CurrentEstimate.EstimateId);
			}
			return new MotorInsertLineResult(actualInsertPosition, estimateLine);
		});
	}

	public Task<Dictionary<PartCodeProfileElement, MotorInsertLineResult>> InsertPartCodeLinesAsync(IEnumerable<PartCodeProfileElement> partCodes, int insertPosition, bool insertPartCodes)
	{
		return Task.Run(async () =>
		{
			Dictionary<PartCodeProfileElement, MotorInsertLineResult> results = new Dictionary<PartCodeProfileElement, MotorInsertLineResult>();
			int actualInsertPosition = insertPosition;
			short estimateId = CurrentEstimate.EstimateId;
			EstimateLogicWrapper estimateLogic = getEstimateLogic(estimateId);
			IEstimate estimateLogic2 = estimateLogic.Estimate;
			PartCodeLogic partCodeLogic = estimateLogic.PartCodeLogic;
			MotorLogic motorLogic = estimateLogic.MotorLogic;
			EstimateRestorePoint restorePoint = await CreateEstimateRestorePointAsync(estimateId);
			try
			{
				foreach (PartCodeProfileElement partCode in partCodes)
				{
					short groupNumber = 0;
					string groupName = string.Empty;
					if (!string.IsNullOrEmpty(partCode.GroupId) && short.TryParse(partCode.GroupId, out var groupId))
					{
						StandardGroup standardGroup = await Container.Resolve<IReferenceDataService>().GetGroupAsync(groupId);
						if (standardGroup != null)
						{
							groupNumber = groupId;
							groupName = standardGroup.Description;
						}
					}
					NoPromptsMotorEvents motorEvents = new NoPromptsMotorEvents(Container, partCode.OperationType, CurrentEstimate);
					IEstimateLine estimateLine;
					using (await _asyncLock.LockAsync("InsertPartCodeLinesAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\EstimatingService\\WorkfileEstimatingService.cs", 515))
					{
						estimateLogic2.ClearAddsDeletesList();
						int key = partCodeLogic.DBMotorLogicAdvise(motorEvents);
						int key2 = motorLogic.DBMotorLogicAdvise(motorEvents);
						estimateLine = estimateLogic2.InsertDatabaseLine((PartCodePart)partCode, partCode.OperationType, groupName, groupNumber, (PartCodeData)partCode, ref actualInsertPosition);
						motorLogic.DBMotorLogicUnadvise(key2);
						partCodeLogic.DBMotorLogicUnadvise(key);
					}
					results.Add(partCode, new MotorInsertLineResult(actualInsertPosition, estimateLine));
					if (!insertPartCodes)
					{
						actualInsertPosition = EstimateLines.Count();
					}
				}
			}
			catch (Exception)
			{
				RestoreEstimateAsync(restorePoint).Wait();
				throw;
			}
			await logNewLineEstimateEventAsync();
			CurrentEstimate.TrackingFlag = ((CurrentEstimate.TrackingFlag != TrackableFlag.New) ? TrackableFlag.Updated : CurrentEstimate.TrackingFlag);
			CurrentEstimate.EstimateWritten = true;
			postModifyEstimateProcessing(estimateId);
			await _estimateComputationService.RecomputeEstimateAsync(CurrentEstimate.EstimateType);
			return results;
		});
	}

	public Task<MotorInsertLineResult> InsertLineAsync(IMotorEventPrompts motorEventPrompts, EstimateOperationType operation, GlassData glassData, MotorGroup motorGroup, MotorPart motorPart, int insertPosition, ChargeCategorySubType? chargeCategory = null)
	{
		return Task.Run(async () =>
		{
			Guard.Require(operation != EstimateOperationType.Pdr, "Insert Pdr line is not allowed.");
			IEstimateLine estimateLine = null;
			int actualInsertPosition = insertPosition;
			short estimateId = CurrentEstimate.EstimateId;
			EstimateLogicWrapper estimateLogic = getEstimateLogic(estimateId);
			IEstimate estimateLogic2 = estimateLogic.Estimate;
			MotorLogic motorLogic = estimateLogic.MotorLogic;
			InsertLineMotorEvents motorEvents = new InsertLineMotorEvents(Container, operation, glassData, chargeCategory, motorEventPrompts, CurrentEstimate);
			EstimateRestorePoint restorePoint = await CreateEstimateRestorePointAsync(estimateId);
			using (await _asyncLock.LockAsync("InsertLineAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\EstimatingService\\WorkfileEstimatingService.cs", 567))
			{
				Exception ex = null;
				try
				{
					estimateLogic2.ClearAddsDeletesList();
					int key = motorLogic.DBMotorLogicAdvise(motorEvents);
					estimateLine = estimateLogic2.InsertDatabaseLine(motorPart, operation, motorGroup.Description1, motorGroup.ID, null, ref actualInsertPosition);
					fixAlternatePartOriginalValues(estimateLine, estimateLogic2, estimateId);
					motorLogic.DBMotorLogicUnadvise(key);
				}
				catch (Exception ex2)
				{
					ex = ex2;
				}
				if (motorEvents.RestoreEstimate || ex != null)
				{
					await RestoreEstimateAsync(restorePoint);
				}
				if (ex != null)
				{
					throw new CCCException("Error inserting line.", ex);
				}
			}
			await logNewLineEstimateEventAsync();
			CurrentEstimate.TrackingFlag = ((CurrentEstimate.TrackingFlag != TrackableFlag.New) ? TrackableFlag.Updated : CurrentEstimate.TrackingFlag);
			CurrentEstimate.EstimateWritten = true;
			postModifyEstimateProcessing(estimateId);
			await _estimateComputationService.RecomputeEstimateAsync(CurrentEstimate.EstimateType);
			return new MotorInsertLineResult(actualInsertPosition, estimateLine);
		});
	}

	public Task<MotorInsertLineResult> InsertLineAsync(IMotorEventPrompts motorEventPrompts, MotorGroup motorGroup, MotorPart motorPart, EstimateLinePdr estimateLinePdr, int insertPosition)
	{
		return Task.Run(async () =>
		{
			int actualInsertPosition = insertPosition;
			short estimateId = CurrentEstimate.EstimateId;
			EstimateLogicWrapper estimateLogic = getEstimateLogic(estimateId);
			IEstimate estimateLogic2 = estimateLogic.Estimate;
			MotorLogic motorLogic = estimateLogic.MotorLogic;
			EstimateRestorePoint restorePoint = await CreateEstimateRestorePointAsync(estimateId);
			IEstimateLine estimateLine;
			using (await _asyncLock.LockAsync("InsertLineAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\EstimatingService\\WorkfileEstimatingService.cs", 626))
			{
				try
				{
					estimateLogic2.ClearAddsDeletesList();
					int key = motorLogic.DBMotorLogicAdvise(new InsertPdrLineMotorEvents(Container, estimateLinePdr, motorEventPrompts, CurrentEstimate));
					estimateLine = estimateLogic2.InsertDatabaseLine(motorPart, EstimateOperationType.Pdr, motorGroup.Description1, motorGroup.ID, null, ref actualInsertPosition);
					fixAlternatePartOriginalValues(estimateLine, estimateLogic2, estimateId);
					motorLogic.DBMotorLogicUnadvise(key);
				}
				catch (Exception)
				{
					RestoreEstimateAsync(restorePoint).Wait();
					throw;
				}
			}
			await logNewLineEstimateEventAsync();
			CurrentEstimate.TrackingFlag = ((CurrentEstimate.TrackingFlag != TrackableFlag.New) ? TrackableFlag.Updated : CurrentEstimate.TrackingFlag);
			CurrentEstimate.EstimateWritten = true;
			postModifyEstimateProcessing(estimateId);
			await _estimateComputationService.RecomputeEstimateAsync(CurrentEstimate.EstimateType);
			return new MotorInsertLineResult(actualInsertPosition, estimateLine);
		});
	}

	public Task<MotorInsertLineResult> InsertLineAsync(IMotorEventPrompts motorEventPrompts, EstimateOperationType operation, IUpdateEstimateLineProperties updater, MotorGroup motorGroup, MotorPart motorPart, int insertPosition)
	{
		return Task.Run(async () =>
		{
			int actualInsertPosition = insertPosition;
			short estimateId = CurrentEstimate.EstimateId;
			EstimateLogicWrapper estimateLogic = getEstimateLogic(estimateId);
			IEstimate estimateLogic2 = estimateLogic.Estimate;
			MotorLogic motorLogic = estimateLogic.MotorLogic;
			EstimateRestorePoint restorePoint = await CreateEstimateRestorePointAsync(estimateId);
			IEstimateLine estimateLine;
			using (await _asyncLock.LockAsync("InsertLineAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\EstimatingService\\WorkfileEstimatingService.cs", 676))
			{
				try
				{
					estimateLogic2.ClearAddsDeletesList();
					int key = motorLogic.DBMotorLogicAdvise(new InsertShoppingLineMotorEvents(Container, updater, motorEventPrompts, CurrentEstimate));
					estimateLine = estimateLogic2.InsertDatabaseLine(motorPart, operation, motorGroup.Description1, motorGroup.ID, null, ref actualInsertPosition);
					fixAlternatePartOriginalValues(estimateLine, estimateLogic2, estimateId);
					motorLogic.DBMotorLogicUnadvise(key);
				}
				catch (Exception)
				{
					RestoreEstimateAsync(restorePoint).Wait();
					throw;
				}
			}
			await logNewLineEstimateEventAsync();
			CurrentEstimate.TrackingFlag = ((CurrentEstimate.TrackingFlag != TrackableFlag.New) ? TrackableFlag.Updated : CurrentEstimate.TrackingFlag);
			CurrentEstimate.EstimateWritten = true;
			postModifyEstimateProcessing(estimateId);
			await _estimateComputationService.RecomputeEstimateAsync(CurrentEstimate.EstimateType);
			return new MotorInsertLineResult(actualInsertPosition, estimateLine);
		});
	}

	private void fixAlternatePartOriginalValues(IEstimateLine estimateLine, IEstimate estimateLogic, short estimateId)
	{
		if (estimateLine == null)
		{
			return;
		}
		foreach (IEstimateLine item in new EstimateDecorator(estimateLogic).FindGroupedLines(estimateLine))
		{
			IEstimateLineProperty estimateLineProperty = CreateLineProperties(item, estimateId);
			estimateLineProperty.BuildAlternatePartMetadata(EstimateRules);
			estimateLineProperty.SetPropertyToLine(item);
		}
	}

	public Task<MotorModifyLineResult> ModifyLineAsync(IEstimateLineProperty estimateLineProperty)
	{
		return Task.Run(async () =>
		{
			short estimateId = CurrentEstimate.EstimateId;
			EstimateLogicWrapper estimateLogic = getEstimateLogic(estimateId);
			IEstimate estimateLogic2 = estimateLogic.Estimate;
			MotorLogic motorLogic = estimateLogic.MotorLogic;
			List<AftermarketPartStatus> partStatusValues = await Container.Resolve<IPartService>().GetPartStatusAsync();
			estimateLineProperty.LineData.LineModifyEstID = estimateId;
			estimateLineProperty.LineData.PrefixDescription = estimateLineProperty.BuildPrefixDescription(EstimateRules, partStatusValues);
			estimateLineProperty.LineData.SuffixDescription = estimateLineProperty.BuildSuffixDescription();
			estimateLineProperty.BuildAlternatePartMetadata(EstimateRules);
			IEstimateLine estimateLine;
			using (await _asyncLock.LockAsync("ModifyLineAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\EstimatingService\\WorkfileEstimatingService.cs", 746))
			{
				estimateLogic2.ClearAddsDeletesList();
				int key = motorLogic.DBMotorLogicAdvise(new NoPromptsMotorEvents(Container, estimateLineProperty.LineOperation, CurrentEstimate));
				estimateLine = estimateLogic2.ModifyLine(estimateLineProperty);
				motorLogic.DBMotorLogicUnadvise(key);
			}
			CurrentEstimate.TrackingFlag = ((CurrentEstimate.TrackingFlag != TrackableFlag.New) ? TrackableFlag.Updated : CurrentEstimate.TrackingFlag);
			postModifyEstimateProcessing(estimateId);
			await _estimateComputationService.RecomputeEstimateAsync(CurrentEstimate.EstimateType);
			return new MotorModifyLineResult(estimateLine);
		});
	}

	public Task<MotorModifyLineResult> SilentModifyLineAsync(IEstimateLineProperty estimateLineProperty)
	{
		return Task.Run(async () =>
		{
			short estimateId = CurrentEstimate.EstimateId;
			EstimateLogicWrapper estimateLogic = getEstimateLogic(estimateId);
			IEstimate estimateLogic2 = estimateLogic.Estimate;
			MotorLogic motorLogic = estimateLogic.MotorLogic;
			List<AftermarketPartStatus> partStatusValues = await Container.Resolve<IPartService>().GetPartStatusAsync();
			estimateLineProperty.LineData.LineModifyEstID = estimateId;
			estimateLineProperty.LineData.PrefixDescription = estimateLineProperty.BuildPrefixDescription(EstimateRules, partStatusValues);
			estimateLineProperty.LineData.SuffixDescription = estimateLineProperty.BuildSuffixDescription();
			estimateLineProperty.BuildAlternatePartMetadata(EstimateRules);
			IEstimateLine estimateLine;
			using (await _asyncLock.LockAsync("SilentModifyLineAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\EstimatingService\\WorkfileEstimatingService.cs", 779))
			{
				estimateLogic2.ClearAddsDeletesList();
				int key = motorLogic.DBMotorLogicAdvise(new NoPromptsMotorEvents(Container, estimateLineProperty.LineOperation, CurrentEstimate));
				estimateLine = estimateLogic2.ModifyLine(estimateLineProperty);
				motorLogic.DBMotorLogicUnadvise(key);
			}
			CurrentEstimate.TrackingFlag = ((CurrentEstimate.TrackingFlag != TrackableFlag.New) ? TrackableFlag.Updated : CurrentEstimate.TrackingFlag);
			postModifyEstimateProcessing(estimateId);
			await _estimateComputationService.RecomputeEstimateAsync(CurrentEstimate.EstimateType, signalRecomputedMessage: false);
			return new MotorModifyLineResult(estimateLine);
		});
	}

	public Task<bool> DeleteLineAllowedAsync(IEstimateLine estimateLine)
	{
		return Task.Run(async () =>
		{
			short estimateId = CurrentEstimate.EstimateId;
			Estimate estimate = _estimates[estimateId];
			EstimateLogicWrapper estimateLogic = getEstimateLogic(estimateId);
			IEstimate estimateLogic2 = estimateLogic.Estimate;
			MotorLogic motorLogic = estimateLogic.MotorLogic;
			bool flag;
			LineStatus reason;
			using (await _asyncLock.LockAsync("DeleteLineAllowedAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\EstimatingService\\WorkfileEstimatingService.cs", 808))
			{
				estimateLogic2.ClearAddsDeletesList();
				int key = motorLogic.DBMotorLogicAdvise(new NoPromptsMotorEvents(Container, estimateLine.LineOperation, estimate));
				flag = estimateLogic2.CanDeleteLine(estimateLine, out reason);
				motorLogic.DBMotorLogicUnadvise(key);
			}
			bool flag2 = false;
			EstimateLineSourceType? estimateLineSourceType = null;
			if (estimateLine.MotorData != null)
			{
				estimateLineSourceType = estimateLine.MotorData.LineSource;
				flag2 = estimateLine.MotorData.IsTypeClearCoatCap;
			}
			if (flag)
			{
				if ((estimateLineSourceType == EstimateLineSourceType.Automated) & flag2)
				{
					return false;
				}
				return true;
			}
			if (reason == LineStatus.WouldBeHandledByLogic)
			{
				IEstimateLineProperty estimateLineProperty = CreateLineProperties(estimateLine, estimateId);
				if (estimateLineSourceType == EstimateLineSourceType.Automated && estimateLineProperty.CanModifyRestoreOrgValue)
				{
					return estimateLine.PaintHours == estimateLine.OriginalPaintHours && estimateLine.LaborHours == estimateLine.OriginalLaborHours;
				}
				return true;
			}
			return false;
		});
	}

	public Task DeleteLineAsync(int entryNumber)
	{
		return Task.Run(async () =>
		{
			short estimateId = CurrentEstimate.EstimateId;
			EstimateLogicWrapper estimateLogic = getEstimateLogic(estimateId);
			IEstimate estimateLogic2 = estimateLogic.Estimate;
			MotorLogic motorLogic = estimateLogic.MotorLogic;
			using (await _asyncLock.LockAsync("DeleteLineAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\EstimatingService\\WorkfileEstimatingService.cs", 859))
			{
				estimateLogic2.ClearAddsDeletesList();
				int key = motorLogic.DBMotorLogicAdvise(new DeleteLineMotorEvents(Container, CurrentEstimate));
				estimateLogic2.DeleteLine(entryNumber);
				motorLogic.DBMotorLogicUnadvise(key);
			}
			CurrentEstimate.TrackingFlag = ((CurrentEstimate.TrackingFlag != TrackableFlag.New) ? TrackableFlag.Updated : CurrentEstimate.TrackingFlag);
			postModifyEstimateProcessing(estimateId);
			await _estimateComputationService.RecomputeEstimateAsync(CurrentEstimate.EstimateType);
		});
	}

	public Task ClearEstimateAsync(Estimate estimate)
	{
		return clearEstimateInternalAsync(estimate, awaitRecompute: false);
	}

	public Task clearEstimateInternalAsync(Estimate estimate, bool awaitRecompute)
	{
		return Task.Run(async () =>
		{
			if (estimate.EstimateState != EstimateState.PRELIMINARY)
			{
				throw new CCCException(string.Format("Cannot remove estimate lines from [{0}] in state [{1}]", new object[2] { estimate.EstimateType, estimate.EstimateState }));
			}
			_estimates[estimate.EstimateId].OtherCharges.Clear();
			getEstimateLogic(estimate.EstimateId).Estimate.DeleteAllLines();
			_estimates[estimate.EstimateId].Lines.Clear();
			if (_cachedEstimateComp.FrameSheet != null && _cachedEstimateComp.FrameSheet.FrameLineEntryNumber.HasValue)
			{
				getEstimateLogic(estimate.EstimateId).Estimate.TryFindLineByEntryNumber(_cachedEstimateComp.FrameSheet.FrameLineEntryNumber.Value, out var estimateLine);
				if (estimateLine != null && estimateLine.OriginalEstID == estimate.EstimateId)
				{
					_cachedEstimateComp.FrameSheet.FrameLineEntryNumber = -1;
				}
			}
			estimate.ClearCoatTotal = 0m;
			estimate.NoOfAftermarketPart = 0;
			estimate.NoOfOptionalOEMPart = 0;
			estimate.NoOfReconditionedPart = 0;
			estimate.NoOfRecycledPart = 0;
			estimate.SoftwareSerialNumber = string.Empty;
			estimate.UnitType = UnitType.None;
			estimate.NewCopyOfEstimate = true;
			estimate.DisclaimerCollection = null;
			CurrentEstimate.TrackingFlag = ((CurrentEstimate.TrackingFlag != TrackableFlag.New) ? TrackableFlag.Updated : CurrentEstimate.TrackingFlag);
			await signalEstimateChangedAsync(estimate.EstimateId);
			if (awaitRecompute)
			{
				await recomputeEstimateInternalAsync(estimate);
			}
			else
			{
				SafeAsync.Run(() => recomputeEstimateInternalAsync(estimate));
			}
			await logEstimateEventsAsync((estimate.EstimateType > EstimateType.Supplement) ? "PSDL" : "PEDL", estimate.EstimateId);
		});
	}

	public async void RecomputeEstimate()
	{
		try
		{
			await recomputeEstimateInternalAsync(CurrentEstimate);
		}
		catch (Exception ex)
		{
			Tracer.Error(ex);
		}
	}

	public Task ResetLineLevelDiscountAsync()
	{
		if (CurrentEstimate == null)
		{
			return Task.FromResult(result: true);
		}
		bool flag = false;
		foreach (IEstimateLine line in CurrentEstimate.Lines)
		{
			EstimateLineData lineData = line.LineData;
			if (lineData.PriceAdjustment.AdjustmentType == PriceAdjustmentType.Markup && !(lineData.PriceAdjustment.Percentage != 0m))
			{
				lineData.PriceAdjustment = new PriceAdjustment();
				flag = true;
			}
		}
		if (flag)
		{
			RecomputeEstimate();
		}
		return Task.FromResult(result: true);
	}

	public Task ClearAllEstimateDataAsync()
	{
		return Task.Run(async () =>
		{
			await clearAdvisorData();
			Estimate estimate = GetEstimate(30);
			await clearEstimateInternalAsync(estimate, awaitRecompute: true);
			estimate = GetEstimate(10);
			await clearEstimateInternalAsync(estimate, awaitRecompute: true);
			estimate = GetEstimate(51);
			await clearEstimateInternalAsync(estimate, awaitRecompute: true);
			_cachedEstimateComp.FrameSheet = null;
		});
	}

	private async Task recomputeEstimateInternalAsync(Estimate estimate)
	{
		await _estimateComputationService.RecomputeEstimateAsync(estimate.EstimateType);
	}

	private async Task clearAdvisorData()
	{
		_cachedEstimateComp.IsAdvisorRequestedOnceOnLock = false;
		_cachedEstimateComp.AdvisorSequenceNumber = string.Empty;
		_cachedEstimateComp.AdvisorSettings = null;
		_cachedEstimateComp.AdvisorXml = null;
		_cachedEstimateComp.AdvisorReport = null;
		await _messengerHub.PublishAsync(new ClearAdvisorDataMessage(this));
	}

	public Task DeleteEstimateAsync(Estimate estimate)
	{
		return Task.Run(() =>
		{
			if (estimate.EstimateState == EstimateState.COMPLETED || estimate.EstimateState == EstimateState.SUPPLEMENTED)
			{
				throw new CCCException(string.Format("Cannot delete estimate [{0}] in state [{1}]", new object[2] { estimate.EstimateType, estimate.EstimateState }));
			}
			if (estimate.EstimateType != EstimateType.RelatedPriorDamage && estimate.EstimateType != EstimateType.UnrelatedPriorDamage && estimate.EstimateState != EstimateState.PRELIMINARY)
			{
				throw new CCCException(string.Format("Cannot delete estimate [{0}] in state [{1}]", new object[2] { estimate.EstimateType, estimate.EstimateState }));
			}
			if (estimate.EstimateType == EstimateType.E01)
			{
				throw new CCCException($"Cannot delete estimate [{estimate.EstimateType}]");
			}
			if (_estimateLogicCollection.Keys.Where((short key) => key < 200).Max() > estimate.EstimateId)
			{
				throw new CCCException($"Cannot delete estimate [{estimate.EstimateType}] because a greater estimate version exists");
			}
			if (_cachedEstimateComp.FrameSheet != null && _cachedEstimateComp.FrameSheet.FrameLineEntryNumber.HasValue)
			{
				getEstimateLogic(estimate.EstimateId).Estimate.TryFindLineByEntryNumber(_cachedEstimateComp.FrameSheet.FrameLineEntryNumber.Value, out var estimateLine);
				if (estimateLine != null && estimateLine.OriginalEstID == estimate.EstimateId)
				{
					_cachedEstimateComp.FrameSheet.FrameLineEntryNumber = -1;
				}
			}
			estimate.TrackingFlag = TrackableFlag.Deleted;
			_estimateLogicCollection.Remove(estimate.EstimateId);
			_estimates.Remove(estimate.EstimateId);
			_cachedEstimateComp.Estimates.RemoveAll((Estimate x) => x.EstimateId == estimate.EstimateId);
			_estimates[_estimates.Keys.Where((short key) => key < 200).Max()].EstimateState = EstimateState.COMPLETED;
			_cachedEstimateComp.LastEstimateId = AllEstimates.Max((Estimate e) => e.EstimateId);
			_cachedEstimateComp.LastEstimateState = _estimates[_cachedEstimateComp.LastEstimateId].EstimateState;
			short currentEstimate = Estimates.Max((Estimate e) => e.EstimateId);
			SetCurrentEstimate(currentEstimate);
			logEstimateEventsAsync((estimate.EstimateType > EstimateType.Supplement) ? "PSDL" : "PEDL", estimate.EstimateId);
		});
	}

	public bool IsFrameSheetLine(IEstimateLineProperty property)
	{
		FrameSheet frameSheet = _cachedEstimateComp.FrameSheet;
		if (frameSheet != null && frameSheet.FrameLineEntryNumber.HasValue)
		{
			return property.OriginalEntryNumber == frameSheet.FrameLineEntryNumber.Value;
		}
		return false;
	}

	public Task DeleteFrameSheetAsync()
	{
		return Task.Run(async () =>
		{
			Guard.RequireIsNotNull(_cachedEstimateComp.FrameSheet, "frameSheet");
			Guard.RequireIsNotNull(_cachedEstimateComp.FrameSheet.FrameLineEntryNumber, "FrameLineEntryNumber");
			CurrentEstimate.TrackingFlag = ((CurrentEstimate.TrackingFlag != TrackableFlag.New) ? TrackableFlag.Updated : CurrentEstimate.TrackingFlag);
			await DeleteLineAsync(_cachedEstimateComp.FrameSheet.FrameLineEntryNumber.Value);
			_cachedEstimateComp.FrameSheet.FrameLineEntryNumber = -1;
		});
	}

	public Task UpsertFrameSheetAsync(FrameSheet frameSheet, bool applyToEndEstimate = true)
	{
		return Task.Run(async () =>
		{
			Guard.RequireIsNotNull(frameSheet, "frameSheet");
			Guard.Require(CurrentEstimate.EstimateType >= EstimateType.E01, $"Cannot apply frame sheet to estimate [{CurrentEstimate.EstimateType}]");
			CurrentEstimate.TrackingFlag = ((CurrentEstimate.TrackingFlag != TrackableFlag.New) ? TrackableFlag.Updated : CurrentEstimate.TrackingFlag);
			IEstimateLine estimateLine = null;
			if (frameSheet.FrameLineEntryNumber.HasValue)
			{
				getEstimateLogic(CurrentEstimate.EstimateId).Estimate.TryFindLineByEntryNumber(frameSheet.FrameLineEntryNumber.Value, out estimateLine);
			}
			if (estimateLine == null)
			{
				estimateLine = getEstimateLogic(CurrentEstimate.EstimateId).Estimate.CreateLine();
				estimateLine.SetIDBData(new EstimateLineData());
				estimateLine.Apply(frameSheet);
				if (!applyToEndEstimate)
				{
					await InsertLineAsync(estimateLine);
				}
				else
				{
					await AppendLineAsync(estimateLine);
				}
				frameSheet.FrameLineEntryNumber = estimateLine.EntryNumber;
			}
			estimateLine.Apply(frameSheet);
			IEstimateLineProperty estimateLineProperty = CreateLineProperties(estimateLine, CurrentEstimate.EstimateId);
			await ModifyLineAsync(estimateLineProperty);
			_cachedEstimateComp.FrameSheet = frameSheet;
		});
	}

	public Task InsertLineAsync(IEstimateLine estimateLine)
	{
		return Task.Run(async () =>
		{
			int lineIndex = 0;
			short estimateId = CurrentEstimate.EstimateId;
			EstimateLogicWrapper estimateLogic = getEstimateLogic(estimateId);
			IEstimate estimateLogic2 = estimateLogic.Estimate;
			MotorLogic motorLogic = estimateLogic.MotorLogic;
			EstimateRestorePoint restorePoint = await CreateEstimateRestorePointAsync(estimateId);
			using (await _asyncLock.LockAsync("InsertLineAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\EstimatingService\\WorkfileEstimatingService.cs", 1140))
			{
				try
				{
					estimateLogic2.ClearAddsDeletesList();
					int key = motorLogic.DBMotorLogicAdvise(new NoPromptsMotorEvents(Container, EstimateOperationType.None, CurrentEstimate));
					estimateLogic2.InsertLine(estimateLine, 0, string.Empty, ref lineIndex);
					motorLogic.DBMotorLogicUnadvise(key);
				}
				catch (Exception)
				{
					RestoreEstimateAsync(restorePoint).Wait();
					throw;
				}
			}
			await logNewLineEstimateEventAsync();
			CurrentEstimate.TrackingFlag = ((CurrentEstimate.TrackingFlag != TrackableFlag.New) ? TrackableFlag.Updated : CurrentEstimate.TrackingFlag);
			CurrentEstimate.EstimateWritten = true;
			postModifyEstimateProcessing(estimateId);
			await _estimateComputationService.RecomputeEstimateAsync(CurrentEstimate.EstimateType);
		});
	}

	public Task<bool> UpdateInsertOrderAsync(EstimateSequenceType orderType, short estimateId)
	{
		return Task.Run(() =>
		{
			bool flag = getEstimateLogic(estimateId).Estimate.SetInsertOrder(orderType);
			if (flag)
			{
				_cachedEstimateComp.EstimateSequenceType = orderType;
			}
			return flag;
		});
	}

	public Task AppendLineAsync(IEstimateLine estimateLine)
	{
		return Task.Run(async () =>
		{
			short estimateId = CurrentEstimate.EstimateId;
			EstimateLogicWrapper estimateLogic = getEstimateLogic(estimateId);
			IEstimate estimateLogic2 = estimateLogic.Estimate;
			MotorLogic motorLogic = estimateLogic.MotorLogic;
			EstimateRestorePoint restorePoint = await CreateEstimateRestorePointAsync(estimateId);
			using (await _asyncLock.LockAsync("AppendLineAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\EstimatingService\\WorkfileEstimatingService.cs", 1191))
			{
				try
				{
					estimateLogic2.ClearAddsDeletesList();
					int key = motorLogic.DBMotorLogicAdvise(new NoPromptsMotorEvents(Container, EstimateOperationType.None, CurrentEstimate));
					estimateLogic2.AppendLine(estimateLine, 0, string.Empty, out var _);
					motorLogic.DBMotorLogicUnadvise(key);
				}
				catch (Exception)
				{
					RestoreEstimateAsync(restorePoint).Wait();
					throw;
				}
			}
			await logNewLineEstimateEventAsync();
			CurrentEstimate.TrackingFlag = ((CurrentEstimate.TrackingFlag != TrackableFlag.New) ? TrackableFlag.Updated : CurrentEstimate.TrackingFlag);
			CurrentEstimate.EstimateWritten = true;
			postModifyEstimateProcessing(estimateId);
			await _estimateComputationService.RecomputeEstimateAsync(CurrentEstimate.EstimateType);
		});
	}

	public async Task UpdateEstimateForRuleSourceTypeAsync(EstimateRuleSourceType estimateRuleSourceType)
	{
		EstimateRulesProfileComponent estimateRulesProfileComponent = null;
		ProfileType? profileType = estimateRuleSourceType.AsNullableProfileType();
		IProfileComponentFactory<EstimateRulesProfileComponent> profileFactory = Container.Resolve<IProfileComponentFactory<EstimateRulesProfileComponent>>();
		if (profileType.HasValue)
		{
			estimateRulesProfileComponent = await profileFactory.CreateAsync(null, profileType.Value);
		}
		if (estimateRulesProfileComponent == null && profileType != ProfileType.ClaimOffice)
		{
			EstimateRulesProfileComponent estimateRulesProfileComponent2 = await profileFactory.CreateAsync(null, ProfileType.ClaimOffice);
			if (estimateRulesProfileComponent2 == null)
			{
				estimateRulesProfileComponent2 = await profileFactory.CreateAsync(null, ProfileType.RepairFacility);
			}
			estimateRulesProfileComponent = estimateRulesProfileComponent2;
		}
		else if (estimateRulesProfileComponent == null)
		{
			estimateRulesProfileComponent = await profileFactory.CreateAsync(null, ProfileType.RepairFacility);
		}
		Estimate estimate = GetEstimate(LastEstimate.EstimateId);
		Guard.Require(estimate.EstimateState == EstimateState.PRELIMINARY && estimate.EstimateType == EstimateType.E01, "Cannot update rules on supplements or locked estimates.");
		Guard.RequireIsNotNull(estimateRulesProfileComponent, "estimateRulesProfileComponent");
		EstimateComp cachedEstimateComp = _cachedEstimateComp;
		cachedEstimateComp.EstimateRules = await estimateRulesProfileComponent.AsEstimateRules();
		if (!EstimateRules.TotalsRules.AddTowingCharges)
		{
			_cachedEstimateComp.TowingWorksheet = null;
		}
		await updateRulesOnEstimate(estimate);
		estimate = GetEstimate(10);
		await updateRulesOnEstimate(estimate);
		estimate = GetEstimate(30);
		await updateRulesOnEstimate(estimate);
		await signalEstimateRulesChangedAsync(CurrentEstimate.EstimateId);
		await _estimateComputationService.RecomputeEstimateAsync(LastEstimate.EstimateType, LastEstimate.EstimateId == CurrentEstimate.EstimateId);
		await _estimateComputationService.RecomputeEstimateAsync(EstimateType.UnrelatedPriorDamage, 10 == CurrentEstimate.EstimateId);
		await _estimateComputationService.RecomputeEstimateAsync(EstimateType.RelatedPriorDamage, 30 == CurrentEstimate.EstimateId);
	}

	private async Task updateRulesOnEstimate(Estimate estimate)
	{
		IWorkfileVehicleOptionService vehicleOptionsService = Container.Resolve<IWorkfileVehicleOptionService>();
		List<AftermarketPartStatus> partStatusList = await Container.Resolve<IPartService>().GetPartStatusAsync();
		EstimateLogicWrapper estimateLogic = getEstimateLogic(estimate.EstimateId);
		IEstimate estimateLogic2 = estimateLogic.Estimate;
		MotorLogic motorLogic = estimateLogic.MotorLogic;
		estimate.RulesUpdated(EstimateRules);
		using (await _asyncLock.LockAsync("updateRulesOnEstimate", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\EstimatingService\\WorkfileEstimatingService.cs", 1274))
		{
			estimate.VehicleOptions = vehicleOptionsService.SelectedVehicleOptions;
			estimateLogic2.ClearAddsDeletesList();
			int key = motorLogic.DBMotorLogicAdvise(new NoPromptsMotorEvents(Container, EstimateOperationType.None, estimate));
			estimateLogic2.RecalcOnOptionChange();
			foreach (IEstimateLine item in estimate.Lines.ToList())
			{
				if (item.GenericLineSource != GenericLineSourceType.Header && estimate.Lines.Contains(item))
				{
					IEstimateLineProperty estimateLineProperty = CreateLineProperties(item, estimate.EstimateId);
					estimateLineProperty.RulesUpdated(EstimateRules);
					estimateLineProperty.LineData.PrefixDescription = estimateLineProperty.BuildPrefixDescription(EstimateRules, partStatusList);
					estimateLineProperty.LineData.SuffixDescription = estimateLineProperty.BuildSuffixDescription();
					estimateLogic2.ClearAddsDeletesList();
					estimateLogic2.ModifyLine(estimateLineProperty);
				}
			}
			motorLogic.DBMotorLogicUnadvise(key);
		}
	}

	public async Task RefreshEstimateForVehicleOptionChangeAsync(short estimateId)
	{
		EstimateLogicWrapper estimateLogic = getEstimateLogic(estimateId);
		IEstimate estimateLogic2 = estimateLogic.Estimate;
		MotorLogic motorLogic = estimateLogic.MotorLogic;
		using (await _asyncLock.LockAsync("RefreshEstimateForVehicleOptionChangeAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\EstimatingService\\WorkfileEstimatingService.cs", 1312))
		{
			Estimate estimate = GetEstimate(estimateId);
			estimate.VehicleOptions = _vehicleOptionsService.SelectedVehicleOptions;
			estimateLogic2.ClearAddsDeletesList();
			int key = motorLogic.DBMotorLogicAdvise(new NoPromptsMotorEvents(Container, EstimateOperationType.None, estimate));
			estimateLogic2.RecalcOnOptionChange();
			motorLogic.DBMotorLogicUnadvise(key);
		}
		CurrentEstimate.TrackingFlag = ((CurrentEstimate.TrackingFlag != TrackableFlag.New) ? TrackableFlag.Updated : CurrentEstimate.TrackingFlag);
		postModifyEstimateProcessing(estimateId);
		await _estimateComputationService.RecomputeEstimateAsync((EstimateType)estimateId, estimateId == CurrentEstimate.EstimateId);
	}

	public async Task<Dictionary<EstimateLockLockErrors, string>> DoLockAsync()
	{
		Dictionary<EstimateLockLockErrors, string> errors = new Dictionary<EstimateLockLockErrors, string>();
		Dictionary<string, RestoreDataContext> dataContexts = new Dictionary<string, RestoreDataContext>();
		short previousLastLockedEstimateId = _cachedEstimateComp.LastLockedEstId;
		try
		{
			await _messengerHub.PublishAsync(new PerformEstimateLockMessage(this, CurrentEstimate, dataContexts));
			if (_cachedEstimateComp.FirstRpdEstimateId == 0)
			{
				Estimate estimate = GetEstimate(30);
				if (estimate != null && estimate.EstimateWritten)
				{
					_cachedEstimateComp.FirstRpdEstimateId = CurrentEstimate.EstimateId;
				}
			}
			if (!CurrentEstimate.Properties.AgreedConfirmed)
			{
				CurrentEstimate.Properties.AgreedPrice = CurrentEstimate.Totals.NetCost;
				CurrentEstimate.Properties.AgreedDate = DateTime.Now;
			}
			CurrentEstimate.UseLockEstimator = true;
			CurrentEstimate.EstimateChanged = true;
			CurrentEstimate.NewCopyOfEstimate = true;
			IIdentityService identityService = Container.Resolve<IIdentityService>();
			Location location = identityService.PermittedLocations.Single((Location l) => l.Id == identityService.CurrentLocationId);
			CurrentEstimate.SoftwareSerialNumber = location.LicenseNumber;
			CurrentEstimate.UnitType = UnitType.RF;
			CurrentEstimate.EstimateState = EstimateState.COMPLETED;
			CurrentEstimate.CreateDateTime = DateTime.Now;
			_cachedEstimateComp.LastLockedEstId = CurrentEstimate.EstimateId;
			bool isTotalLossThreshold = ComputeTotallossThresholdPercent() >= 1.0;
			if (CurrentEstimate.EstimateId > 100)
			{
				await logEstimateEventsAsync("SORC", CurrentEstimate.EstimateId, isTotalLossThreshold);
			}
			else if (CurrentEstimate.EstimateId == 51)
			{
				await logEstimateEventsAsync("EORC", CurrentEstimate.EstimateId, isTotalLossThreshold);
			}
			IMessengerHub messenger = Container.Resolve<IMessengerHub>();
			IPathwaysXmlManager pathwaysXmlManager = Container.Resolve<IPathwaysXmlManager>();
			using (await Container.Resolve<IWorkfileAutoSaveService>().SuspendAsync())
			{
				await messenger.PublishParallelAsync(new SerializeWorkfileStateMessage(this));
				await pathwaysXmlManager.PersistAsync();
			}
			await _messengerHub.PublishAsync(new EstimateLockCompletedMessage(this, CurrentEstimate));
			await signalEstimateChangedAsync(CurrentEstimate.EstimateId);
		}
		catch (Exception ex)
		{
			publishRollbackEstimateLockMessage(dataContexts);
			CurrentEstimate.Properties.AgreedConfirmed = false;
			CurrentEstimate.Properties.AgreedPrice = 0m;
			CurrentEstimate.Properties.AgreedDate = DateTime.MinValue;
			CurrentEstimate.EstimateState = EstimateState.PRELIMINARY;
			CurrentEstimate.SoftwareSerialNumber = null;
			CurrentEstimate.UnitType = UnitType.None;
			CurrentEstimate.CreateDateTime = null;
			_cachedEstimateComp.LastLockedEstId = previousLastLockedEstimateId;
			Tracer.Error(ex);
			errors.Add(EstimateLockLockErrors.Error, ex.Message);
		}
		return errors;
	}

	private async Task logNewLineEstimateEventAsync()
	{
		if (!CurrentEstimate.EstimateWritten)
		{
			string text = null;
			switch (CurrentEstimate.EstimateType)
			{
			case EstimateType.E01:
				text = "ESLI";
				break;
			case EstimateType.RelatedPriorDamage:
				text = "FRPD";
				break;
			case EstimateType.UnrelatedPriorDamage:
				text = "FUPD";
				break;
			}
			if (!string.IsNullOrWhiteSpace(text))
			{
				await logEstimateEventsAsync(text, CurrentEstimate.EstimateId);
			}
		}
	}

	private async Task logEstimateEventsAsync(string code, short estimateId, bool isTotalLossThreshold = false)
	{
		try
		{
			IIdentityService identityService = Container.Resolve<IIdentityService>();
			IWorkfileEventHistoryService eventHistoryService = Container.Resolve<IWorkfileEventHistoryService>();
			ClaimEvent claimEvent = null;
			bool flag = true;
			switch (code)
			{
			case "SORC":
				claimEvent = WorkfileEventFactory.SupplementOfRecordCreated(identityService.Principal, EstimatingUtility.GetEstimateNumberFromEstimateId(estimateId), isTotalLossThreshold);
				break;
			case "EORC":
				claimEvent = WorkfileEventFactory.EorCreated(identityService.Principal, isTotalLossThreshold);
				break;
			case "PSCR":
				claimEvent = WorkfileEventFactory.PrelimSupplementCreated(identityService.Principal, EstimatingUtility.GetEstimateNumberFromEstimateId(estimateId));
				break;
			case "PEDL":
				claimEvent = WorkfileEventFactory.EstimateDeleted(identityService.Principal);
				break;
			case "PSDL":
				claimEvent = WorkfileEventFactory.SupplementDeleted(identityService.Principal, EstimatingUtility.GetEstimateNumberFromEstimateId(estimateId));
				break;
			case "ESLI":
				flag = !(await eventHistoryService.IsEventLoggedAsync<ClaimEvent>(code));
				claimEvent = WorkfileEventFactory.PrelimFirstLine(identityService.Principal);
				break;
			case "FRPD":
				flag = !(await eventHistoryService.IsEventLoggedAsync<ClaimEvent>(code));
				claimEvent = WorkfileEventFactory.RpdFirstLine(identityService.Principal);
				break;
			case "FUPD":
				flag = !(await eventHistoryService.IsEventLoggedAsync<ClaimEvent>(code));
				claimEvent = WorkfileEventFactory.UpdFirstLine(identityService.Principal);
				break;
			}
			if ((claimEvent != null) & flag)
			{
				await eventHistoryService.LogAsync(claimEvent);
			}
		}
		catch (Exception ex)
		{
			Tracer.Error(ex);
		}
	}

	private async void publishRollbackEstimateLockMessage(Dictionary<string, RestoreDataContext> dataContexts)
	{
		try
		{
			await _messengerHub.PublishAsync(new RollbackEstimateLockMessage(this, CurrentEstimate, dataContexts));
		}
		catch (Exception ex)
		{
			Tracer.Error(ex);
		}
	}

	public Task<Estimate> CreateSupplementAsync()
	{
		return Task.Run(async () =>
		{
			IWorkfileVehicleOptionService workfileVehicleOptionService = Container.Resolve<IWorkfileVehicleOptionService>();
			Estimate lastEstimate = LastEstimate;
			IEstimate estimate = getEstimateLogic(lastEstimate.EstimateId).Estimate;
			short supplementId = (short)((lastEstimate.EstimateType == EstimateType.E01) ? 101 : (lastEstimate.EstimateId + 1));
			Estimate newSupplement = lastEstimate.ShallowClone();
			newSupplement.TrackingFlag = TrackableFlag.New;
			newSupplement.EstimateId = supplementId;
			newSupplement.EstimateState = EstimateState.PRELIMINARY;
			newSupplement.NewCopyOfEstimate = false;
			newSupplement.Lines = estimate.Clone().EstimateLines.ToList();
			newSupplement.VehicleOptions = workfileVehicleOptionService.SelectedVehicleOptions;
			_cachedEstimateComp.Estimates.Add(newSupplement);
			_estimates.Add(newSupplement.EstimateId, newSupplement);
			initializeEstimateLogic(newSupplement);
			lastEstimate.EstimateState = EstimateState.SUPPLEMENTED;
			if (string.Compare(newSupplement.VehicleOptions, lastEstimate.VehicleOptions, StringComparison.OrdinalIgnoreCase) != 0)
			{
				_cachedEstimateComp.OptionChangedAfterEstimateLocked = true;
			}
			_cachedEstimateComp.IsAdvisorRequestedOnceOnLock = false;
			_cachedEstimateComp.AdvisorSequenceNumber = string.Empty;
			_cachedEstimateComp.LastEstimateId = supplementId;
			_cachedEstimateComp.LastEstimateState = _estimates[supplementId].EstimateState;
			await _estimateComputationService.RecomputeEstimateAsync(newSupplement.EstimateType, signalRecomputedMessage: false);
			await logEstimateEventsAsync("PSCR", supplementId);
			return newSupplement;
		});
	}

	public Task<EstimateRestorePoint> CreateEstimateRestorePointAsync(short estimateId)
	{
		return Task.Run(() =>
		{
			IEstimate estimate = getEstimateLogic(estimateId).Estimate.Clone();
			estimate.ClearLogicComponents();
			return new EstimateRestorePoint(estimateId, estimate);
		});
	}

	public Task RestoreEstimateAsync(EstimateRestorePoint restorePoint)
	{
		return Task.Run(async () =>
		{
			IEstimate estimate = restorePoint.Estimate;
			short estimateId = restorePoint.EstimateId;
			estimate.ClearLogicComponents();
			_estimates[estimateId].Lines.Clear();
			_estimateLogicCollection.Remove(estimateId);
			_estimates[estimateId].Lines.AddRange(estimate.EstimateLines);
			EstimateLogicWrapper estimateLogic = getEstimateLogic(estimateId);
			estimateLogic.Estimate.SetGlobalEntryNumber(estimate.GetGlobalEntryNumber());
			estimateLogic.Estimate.SetGlobalLineBlockID(estimate.GetGlobalLineBlockID());
			await _estimateComputationService.RecomputeEstimateAsync((EstimateType)estimateId);
		});
	}

	public Task<decimal> ComputeDeductibleAsync(InsuranceDeductibleType deductibleType, decimal deductibleAmount)
	{
		short lastEstimateId = Estimates.Max((Estimate x) => x.EstimateId);
		Estimate estimate = Estimates.First((Estimate x) => x.EstimateId == lastEstimateId);
		return Task.FromResult(SFixedDecimal.ToDecimal(EstimateUtility.CalculateDeductible(deductibleType, deductibleAmount, estimate.Totals.NetCost)));
	}

	public double ComputeTotallossThresholdPercent()
	{
		IWorkfileStandardVehicleService workfileStandardVehicleService = Container.Resolve<IWorkfileStandardVehicleService>();
		double result = 0.0;
		if (workfileStandardVehicleService.RegionalValue.HasValue && workfileStandardVehicleService.TotalLossThresholdPercent.HasValue)
		{
			decimal num = workfileStandardVehicleService.RegionalValue.Value * workfileStandardVehicleService.TotalLossThresholdPercent.Value;
			if (num > 0m && LastEstimate != null)
			{
				result = (double)((LastEstimate.Totals.RepairCostTotal + Estimates.Single((Estimate x) => x.EstimateType == EstimateType.UnrelatedPriorDamage).Totals.RepairCostTotal) / num);
			}
			else
			{
				result = 0.0;
				if (LastEstimate != null)
				{
					result = ((LastEstimate.Totals.RepairCostTotal > 0m) ? 1.01 : 0.0);
				}
			}
		}
		return result;
	}

	public Task UpdateManagementReportAsync(IEnumerable<Tuple<EstimatePartType, int>> partCounts)
	{
		partCounts.ForEach((Tuple<EstimatePartType, int> x) =>
		{
			EstimatePartType item = x.Item1;
			if (x.Item2 > 0 && (item == EstimatePartType.Recycled || item == EstimatePartType.OptionalOem || item == EstimatePartType.Reconditioned || item == EstimatePartType.Aftermarket))
			{
				CurrentEstimate.ManagementReportInfoCollection.Increment(item);
			}
		});
		return Task.FromResult(result: true);
	}

	public Task AddBookmarkAsync(long bookmark, MotorGroup group, MotorSubGroup subGroup, RepairMethodData data, string content)
	{
		if (_cachedEstimateComp.RepairMethodBookmarkCollection == null)
		{
			_cachedEstimateComp.RepairMethodBookmarkCollection = new RepairMethodBookmarkCollection();
		}
		if (_cachedEstimateComp.RepairMethodBookmarkCollection.All((RepairMethodBookmark b) => b.BookmarkId != bookmark))
		{
			_cachedEstimateComp.RepairMethodBookmarkCollection.Add(new RepairMethodBookmark
			{
				BookmarkId = bookmark,
				GroupId = group?.ID,
				SubGroupId = subGroup?.SubGroupID,
				RepairContent = content,
				RepairMethodUID = data.Uid
			});
		}
		return TaskResult.Complete;
	}

	public bool GetOptionChangedAfterEstimateLocked()
	{
		return _cachedEstimateComp.OptionChangedAfterEstimateLocked;
	}

	public void SetOptionChangedAfterEstimateLocked(bool value)
	{
		_cachedEstimateComp.OptionChangedAfterEstimateLocked = value;
	}

	private EstimateLogicWrapper getEstimateLogic(short estimateId)
	{
		Estimate estimate = _estimates[estimateId];
		initializeEstimateLogic(estimate);
		return _estimateLogicCollection[estimateId];
	}

	private void initializeEstimateLogic(Estimate estimate)
	{
		Guard.RequireIsNotNull(estimate, "estimate");
		if (!_estimateLogicCollection.ContainsKey(estimate.EstimateId))
		{
			IWorkfileMotorChapterService workfileMotorChapterService = Container.Resolve<IWorkfileMotorChapterService>();
			MotorLogic motorLogic = new MotorLogic((IMotorDataStorageProxy)workfileMotorChapterService);
			PartCodeLogic partCodeLogic = new PartCodeLogic((IMotorDataStorageProxy)workfileMotorChapterService);
			IEstimate estimate2 = EstimatingModule.CreateEstimate(estimate.Lines);
			estimate2.LogicComponentAdvise(motorLogic);
			estimate2.LogicComponentAdvise(partCodeLogic);
			if (estimate.EstimateId > 50)
			{
				estimate2.SetInsertOrder(_cachedEstimateComp.EstimateSequenceType);
			}
			_estimateLogicCollection.Add(estimate.EstimateId, new EstimateLogicWrapper
			{
				Estimate = estimate2,
				MotorLogic = motorLogic,
				PartCodeLogic = partCodeLogic
			});
		}
	}

	private void postModifyEstimateProcessing(short estimateId)
	{
		EstimateLogicWrapper estimateLogic = getEstimateLogic(estimateId);
		Estimate estimate = _estimates[estimateId];
		int aftermarketParts = 0;
		int optionalOemParts = 0;
		int reconditionedParts = 0;
		int recycledParts = 0;
		estimateLogic.Estimate.EstimateLines.ForEach((IEstimateLine x) =>
		{
			x.DoAsterisking(estimate);
			x.DoUnderlining();
			switch (x.PartType)
			{
			case EstimatePartType.Aftermarket:
				aftermarketParts++;
				break;
			case EstimatePartType.OptionalOem:
				optionalOemParts++;
				break;
			case EstimatePartType.Reconditioned:
				reconditionedParts++;
				break;
			case EstimatePartType.Recycled:
				recycledParts++;
				break;
			}
		});
		estimate.NoOfAftermarketPart = aftermarketParts;
		estimate.NoOfOptionalOEMPart = optionalOemParts;
		estimate.NoOfReconditionedPart = reconditionedParts;
		estimate.NoOfRecycledPart = recycledParts;
	}

	private Task onRatesUpdatedMessageReceivedAsync(RatesUpdatedMessage ratesUpdatedMessage)
	{
		Guard.RequireIsNotNull(ratesUpdatedMessage, "ratesUpdatedMessage");
		return Task.Run(() =>
		{
			List<short> list = new List<short>();
			for (EstimateType estimateType = ratesUpdatedMessage.CurrentEstimateStage; estimateType <= ratesUpdatedMessage.EffectiveEstimateStage; estimateType++)
			{
				if (new EstimateVersion(estimateType).IsValidId && estimateType != EstimateType.TotalLoss)
				{
					short num = (short)estimateType;
					Estimate estimate = _estimates[num];
					if (ratesUpdatedMessage.RatesUpdateType == RatesUpdateType.PdrMatrix)
					{
						MatrixStruct matrixStruct = Container.Resolve<IWorkfileRatesService>().CurrentRates.MatrixStruct;
						for (int i = 0; i < estimate.Lines.Count; i++)
						{
							IEstimateLine estimateLine = estimate.Lines[i];
							if (estimateLine.LineOperation == EstimateOperationType.Pdr)
							{
								list.Add(num);
								IEstimateLineProperty estimateLineProperty = CreateLineProperties(estimateLine, estimate.EstimateId);
								estimateLineProperty.ComputePdrTotal(estimate, matrixStruct);
								if (ratesUpdatedMessage.PdrMatrixChargeTypeChanged.HasValue && ratesUpdatedMessage.PdrMatrixChargeTypeChanged.Value)
								{
									estimateLineProperty.LineData.PriceAdjustment = new PriceAdjustment();
									estimateLineProperty.LineData.Betterment = new PriceAdjustment();
								}
								estimateLineProperty.LineData.SuffixDescription = estimateLineProperty.BuildSuffixDescription();
								EstimateLogicWrapper estimateLogic = getEstimateLogic(num);
								IEstimate estimate2 = estimateLogic.Estimate;
								MotorLogic motorLogic = estimateLogic.MotorLogic;
								estimate2.ClearAddsDeletesList();
								int key = motorLogic.DBMotorLogicAdvise(new NoPromptsMotorEvents(Container, EstimateOperationType.None, estimate));
								getEstimateLogic(num).Estimate.ModifyLine(estimateLineProperty);
								motorLogic.DBMotorLogicUnadvise(key);
							}
						}
					}
					else
					{
						list.Add(num);
					}
				}
			}
			foreach (short item in list.Distinct())
			{
				_estimates[item].TrackingFlag = ((_estimates[item].TrackingFlag != TrackableFlag.New) ? TrackableFlag.Updated : _estimates[item].TrackingFlag);
				_estimateComputationService.RecomputeEstimateAsync((EstimateType)item, signalRecomputedMessage: false);
			}
			_estimateComputationService.RecomputeEstimateAsync(EstimateType.RelatedPriorDamage, signalRecomputedMessage: false);
			_estimateComputationService.RecomputeEstimateAsync(EstimateType.UnrelatedPriorDamage, signalRecomputedMessage: false);
			if (list.Exists((short x) => x == CurrentEstimate.EstimateId))
			{
				signalEstimateChangedAsync(CurrentEstimate.EstimateId);
			}
		});
	}

	private async Task onWorkfileLoadCompletedMessageReceivedAsync(WorkfileLoadCompletedMessage workfileLoadCompletedMessage)
	{
		if (_computeInitialEstimates)
		{
			_computeInitialEstimates = false;
			short num = 10;
			Estimate estimate = _estimates[num];
			EstimateDecorator estimateDecorator = new EstimateDecorator(getEstimateLogic(num).Estimate);
			await _estimateComputationService.RecomputeEstimateAsync(estimate, estimateDecorator, signalRecomputedMessage: false);
			short num2 = 30;
			Estimate estimate2 = _estimates[num2];
			EstimateDecorator estimateDecorator2 = new EstimateDecorator(getEstimateLogic(num2).Estimate);
			await _estimateComputationService.RecomputeEstimateAsync(estimate2, estimateDecorator2, signalRecomputedMessage: false);
		}
	}

	private Task onMotorChapterChangedMessageReceivedAsync(MotorChapterChangedMessage motorChapterChangedMessage)
	{
		Guard.RequireIsNotNull(motorChapterChangedMessage, "motorChapterChangedMessage");
		return Task.Run(async () =>
		{
			IMotorChapterContext motorChapterContext = await Container.Resolve<IWorkfileMotorChapterService>().GetMotorChapterContextAsync();
			DateTime? dateTime = null;
			if (motorChapterContext != null)
			{
				dateTime = motorChapterContext.MotorDataDate;
			}
			Estimate estimate = _estimates[_cachedEstimateComp.LastEstimateId];
			if (estimate.EstimateState == EstimateState.PRELIMINARY)
			{
				estimate.DatabaseInfo.DBDate = dateTime;
				estimate.DatabaseInfo.CDDate = dateTime;
			}
			estimate = _estimates[30];
			if (estimate.EstimateState == EstimateState.PRELIMINARY)
			{
				estimate.DatabaseInfo.DBDate = dateTime;
				estimate.DatabaseInfo.CDDate = dateTime;
			}
			estimate = _estimates[10];
			estimate.DatabaseInfo.DBDate = dateTime;
			estimate.DatabaseInfo.CDDate = dateTime;
		});
	}

	private Task onVehicleOptionsChangedMessageReceivedAsync(VehicleOptionsChangedMessage vehicleOptionsChangedMessage)
	{
		return Task.Run(async () =>
		{
			Guard.RequireIsNotNull(vehicleOptionsChangedMessage, "vehicleOptionsChangedMessage");
			if (await Container.Resolve<IWorkfileMotorChapterService>().GetMotorChapterContextAsync() != null)
			{
				await RefreshEstimateForVehicleOptionChangeAsync(10);
				if (LastEstimate.EstimateState == EstimateState.PRELIMINARY)
				{
					await RefreshEstimateForVehicleOptionChangeAsync(30);
					await RefreshEstimateForVehicleOptionChangeAsync(LastEstimate.EstimateId);
				}
			}
		});
	}

	private Task onStandardVehicleChangedReceivedAsync(StandardVehicleChangeCompleteMessage message)
	{
		return Task.Run(async () =>
		{
			Guard.RequireIsNotNull(message, "StandardVehicleChangeCompleteMessage");
			if (LastEstimate.EstimateState == EstimateState.PRELIMINARY)
			{
				await _estimateComputationService.RecomputeEstimateAsync(EstimateType.UnrelatedPriorDamage, signalRecomputedMessage: false);
				await _estimateComputationService.RecomputeEstimateAsync(EstimateType.RelatedPriorDamage, signalRecomputedMessage: false);
				await _estimateComputationService.RecomputeEstimateAsync(LastEstimate.EstimateType, signalRecomputedMessage: false);
			}
		});
	}

	private Task onInsuranceDataChangedAsync(InsuranceDataChangedMessage message)
	{
		if (_isWorkfileLoaded)
		{
			return _estimateComputationService.RecomputeEstimateAsync(CurrentEstimate.EstimateType, signalRecomputedMessage: false);
		}
		return Task.FromResult(result: true);
	}

	private Task onWorkfileLoadCompleteAsync(WorkfileLoadCompletedMessage message)
	{
		_isWorkfileLoaded = true;
		return Task.FromResult(result: true);
	}

	private Task onEstimateRecomputMessageReceivedAsync(EstimateRecomputedMessage estimateRecomputedMessage)
	{
		Guard.RequireIsNotNull(estimateRecomputedMessage, "estimateRecomputedMessage");
		return signalEstimateChangedAsync((short)estimateRecomputedMessage.EstimateType);
	}

	private Task signalEstimateChangedAsync(short estimateId)
	{
		IEnumerable<IEstimateLine> estimateLines = getEstimateLogic(estimateId).Estimate.EstimateLines;
		EstimateTotals totals = _estimates[estimateId].Totals;
		List<EstimateOtherCharge> otherCharges = _estimates[estimateId].OtherCharges;
		return _messengerHub.PublishAsync(new EstimateUpdatedMessage(this, totals, estimateLines, otherCharges, CurrentEstimate.EstimateState, estimateId));
	}

	private Task signalEstimateRulesChangedAsync(short estimateId)
	{
		return _messengerHub.PublishAsync(new EstimateRulesChangedMessage(this, estimateId));
	}
}
