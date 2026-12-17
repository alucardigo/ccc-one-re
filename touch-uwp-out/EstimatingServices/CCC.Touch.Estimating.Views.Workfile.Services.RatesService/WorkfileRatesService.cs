using System;
using System.Collections.Generic;
using System.Globalization;
using System.Linq;
using System.Threading.Tasks;
using CCC.Touch.DomainObjects;
using CCC.Touch.DomainObjects.Authentication;
using CCC.Touch.DomainObjects.Contacts;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Insurance;
using CCC.Touch.DomainObjects.Profiles;
using CCC.Touch.DomainObjects.Profiles.PdrMatrix;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.DomainObjects.Rates.Extensions;
using CCC.Touch.DomainObjects.Workfile;
using CCC.Touch.Estimating.Messages;
using CCC.Touch.Estimating.Services;
using CCC.Touch.Estimating.Services.Messages;
using CCC.Touch.Estimating.Services.Messages.EstimateLock;
using CCC.Touch.Estimating.Services.RatesService;
using CCC.Touch.Estimating.Views.Workfile.Sections.Contacts;
using CCC.Touch.Estimating.Views.Workfile.Services.ProfileService;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;
using CCC.Touch.Framework.Patterns.IoC;
using CCC.Touch.Framework.Serialization;
using CCC.Touch.Framework.Threading;

namespace CCC.Touch.Estimating.Views.Workfile.Services.RatesService;

public class WorkfileRatesService : WorkfileServiceBase, IWorkfileRatesService
{
	private readonly AsyncLock _asyncLock = new AsyncLock();

	private RatesComp _cachedRatesComp;

	private readonly PDRMatrixRatePreserver _matrixPreserver = new PDRMatrixRatePreserver();

	private IWorkfileEstimatingService WorkfileEstimatingService { get; set; }

	private IWorkfileInsuranceService WorkfileInsuranceService { get; set; }

	public RatesComp CurrentRates => _cachedRatesComp;

	public WorkfileRatesService(IContainer container)
		: base(container)
	{
		Messenger.Subscribe(this, (WorkfileRatesService target, InsuranceDataLoadedMessage message) => target.onInsuranceDataLoadedMessage(message)).RegisterWith(this);
		Messenger.Subscribe(this, (WorkfileRatesService target, ContactUpdatedMessage message) => target.onContactUpdatedMessageReceivedAsync(message)).RegisterWith(this);
		Messenger.Subscribe(this, (WorkfileRatesService target, PerformEstimateLockMessage message) => target.onPerformEstimateLockAsync(message)).RegisterWith(this);
		Messenger.Subscribe(this, (WorkfileRatesService target, RollbackEstimateLockMessage message) => target.onRollbackEstimateLockAsync(message)).RegisterWith(this);
		Messenger.Subscribe(this, (WorkfileRatesService target, EstimateDeletedMessage message) => target.onDeleteEstimateAsync(message)).RegisterWith(this);
	}

	private void initializeServices()
	{
		if (WorkfileEstimatingService == null)
		{
			WorkfileEstimatingService = Container.Resolve<IWorkfileEstimatingService>();
			WorkfileInsuranceService = Container.Resolve<IWorkfileInsuranceService>();
		}
	}

	private async Task onInsuranceDataLoadedMessage(InsuranceDataLoadedMessage message)
	{
		IInsuranceDataProvider insuranceData = message.InsuranceData;
		InsuranceDeductibleType deductibleType = (insuranceData.DeductibleType.HasValue ? insuranceData.DeductibleType.Value : ((InsuranceDeductibleType)0));
		decimal prepaidAmount = (insuranceData.InsurerPrepaidAmount.HasValue ? insuranceData.InsurerPrepaidAmount.Value : 0m);
		initializeServices();
		using (await _asyncLock.LockAsync("onInsuranceDataLoadedMessage", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\Rates\\WorkfileRatesService.cs", 70))
		{
			await updateDeductibleAsync(deductibleType, insuranceData.DeductibleAmount, insuranceData.DeductibleCreditAmount);
			await updateInsurerPrepaidAmount(prepaidAmount);
		}
	}

	private async Task onContactUpdatedMessageReceivedAsync(ContactUpdatedMessage contactUpdatedMessage)
	{
		Guard.RequireIsNotNull(contactUpdatedMessage, "contactUpdatedMessage");
		if (contactUpdatedMessage.PropertyName == "DeductibleAmount")
		{
			Guard.RequireIsNotNull(contactUpdatedMessage.Contact, "contact");
			Guard.RequireIsNotNull(contactUpdatedMessage.Contact.InsurancePolicy, "InsurancePolicy");
			initializeServices();
			IInsuranceDataProvider insuranceDataProvider = Container.Resolve<IInsuranceDataProvider>();
			InsuranceDeductibleType deductibleType = (insuranceDataProvider.DeductibleType.HasValue ? insuranceDataProvider.DeductibleType.Value : ((InsuranceDeductibleType)0));
			await updateDeductibleAsync(deductibleType, insuranceDataProvider.DeductibleAmount, insuranceDataProvider.DeductibleCreditAmount);
		}
		if (contactUpdatedMessage.PropertyName == "InsurerPrePaidAmount")
		{
			Guard.RequireIsNotNull(contactUpdatedMessage.InsuranceContact, "InsuranceContact");
			Guard.RequireIsNotNull(contactUpdatedMessage.InsuranceContact.InsuranceData, "InsuranceData");
			initializeServices();
			IInsuranceDataProvider insuranceDataProvider2 = Container.Resolve<IInsuranceDataProvider>();
			decimal insurerPrepaidAmount = (insuranceDataProvider2.InsurerPrepaidAmount.HasValue ? insuranceDataProvider2.InsurerPrepaidAmount.Value : 0m);
			await updateInsurerPrepaidAmount(insurerPrepaidAmount);
		}
	}

	public async Task<RatesComp> GetRatesCompAsync()
	{
		using (await _asyncLock.LockAsync("GetRatesCompAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\Rates\\WorkfileRatesService.cs", 128))
		{
			if (_cachedRatesComp == null)
			{
				initializeServices();
				WorkfileRatesService workfileRatesService = this;
				_ = workfileRatesService._cachedRatesComp;
				workfileRatesService._cachedRatesComp = await PathwaysXmlManager.ConstructAsync<RatesComp>();
				InsuranceContact insuranceContact = await WorkfileInsuranceService.GetInsuranceContactDataAsync();
				if (_cachedRatesComp.RateStruct == null)
				{
					RateSourceType sourceType = RateSourceType.ClaimOffice;
					IProfileComponentFactory<RatesProfileComponent> profileFactory = Container.Resolve<IProfileComponentFactory<RatesProfileComponent>>();
					RatesProfileComponent ratesProfileComponent = await profileFactory.CreateAsync(null, ProfileType.ClaimOffice);
					if (ratesProfileComponent == null)
					{
						ratesProfileComponent = await profileFactory.CreateAsync(null, ProfileType.RepairFacility);
						sourceType = RateSourceType.RepairFacility;
					}
					Guard.RequireIsNotNull(ratesProfileComponent, "ratesProfileComponent");
					_cachedRatesComp.SourceType = sourceType;
					RatesComp cachedRatesComp = _cachedRatesComp;
					cachedRatesComp.RateStruct = await getInitializedRateStructFromProfileAsync(ratesProfileComponent, insuranceContact.ClaimType);
				}
				if (_cachedRatesComp.MatrixStruct == null)
				{
					IProfileComponentFactory<PdrMatrixProfileComponent> pdrMatrixProfileFactory = Container.Resolve<IProfileComponentFactory<PdrMatrixProfileComponent>>();
					PdrMatrixProfileComponent pdrMatrixProfileComponent = await pdrMatrixProfileFactory.CreateAsync(null, ProfileType.ClaimOffice);
					if (pdrMatrixProfileComponent == null)
					{
						pdrMatrixProfileComponent = await pdrMatrixProfileFactory.CreateAsync(null, ProfileType.RepairFacility);
					}
					PdrMatrixProfileComponent pdrMatrixProfileComponent2 = pdrMatrixProfileComponent;
					_cachedRatesComp.MatrixStruct = getInitializedMatrixStructFromProfile(pdrMatrixProfileComponent2);
				}
			}
		}
		return _cachedRatesComp;
	}

	public async Task<bool> UpdateRatesForClaimOfficeChangeAsync(ClaimType claimType, EstimateType effectiveStage, EstimateType currentEstimateStage)
	{
		IWorkfileProfileDataService workfileProfileDataService = Container.Resolve<IWorkfileProfileDataService>();
		RatesProfileComponent ratesProfileComponent = await workfileProfileDataService.GetComponentOrDefaultAsync<RatesProfileComponent>(ProfileType.ClaimOffice);
		if (ratesProfileComponent != null)
		{
			_cachedRatesComp.SourceType = RateSourceType.ClaimOffice;
			RatesComp cachedRatesComp = _cachedRatesComp;
			cachedRatesComp.RateStruct = await getInitializedRateStructFromProfileAsync(ratesProfileComponent, claimType);
		}
		bool? matrixStructChargeTypeChanged = null;
		PdrMatrixProfileComponent pdrMatrixProfileComponent = await workfileProfileDataService.GetComponentOrDefaultAsync<PdrMatrixProfileComponent>(ProfileType.ClaimOffice);
		if (pdrMatrixProfileComponent != null)
		{
			MatrixStruct initializedMatrixStructFromProfile = getInitializedMatrixStructFromProfile(pdrMatrixProfileComponent);
			matrixStructChargeTypeChanged = _cachedRatesComp.MatrixStruct.GetPdrChargeType(effectiveStage, effectiveStage) != initializedMatrixStructFromProfile.GetPdrChargeType(effectiveStage, effectiveStage);
			_cachedRatesComp.MatrixStruct = initializedMatrixStructFromProfile;
		}
		await signalRatesUpdatedAsync(effectiveStage, effectiveStage);
		await signalPdrMatrixUpdatedAsync(effectiveStage, effectiveStage, matrixStructChargeTypeChanged);
		return true;
	}

	public async Task<List<RateTableInfo>> ReadAllRatesFromProfilesAsync()
	{
		List<RateTableInfo> rateTableInfos = new List<RateTableInfo>();
		PwayWorkfile pwayWorkfile = await Container.Resolve<IWorkfileRootService>().GetPwayWorkfileAsync();
		string claimTypeShortName = ((ClaimType)Enum.Parse(typeof(ClaimType), pwayWorkfile.ClaimTypeID.ToString())).GetShortName();
		RatesProfileComponent ratesProfileComponent = await addRateComponentAsync(ProfileType.ClaimOffice);
		if (ratesProfileComponent != null)
		{
			RateStructCollection rateStructCollection = new RateStructCollection();
			rateStructCollection.AddRange(ratesProfileComponent.RateStructs.Where((RateStruct x) => x.Type == claimTypeShortName));
			RateTableInfo coRateTableInfo = new RateTableInfo(ProfileType.ClaimOffice.GetDisplayName(), rateStructCollection)
			{
				RateSourceType = RateSourceType.ClaimOffice,
				CurrentRateTableCode = ratesProfileComponent.CurrentRateTableCode,
				DefaultRateTableCode = ((claimTypeShortName == "MC") ? ratesProfileComponent.DefaultMotorCycleCode : ratesProfileComponent.DefaultVehicleCode)
			};
			RateTableInfo rateTableInfo = coRateTableInfo;
			rateTableInfo.DisplayName = await getClaimOfficeNameAsync();
			rateTableInfos.Add(coRateTableInfo);
		}
		RatesProfileComponent ratesProfileComponent2 = await addRateComponentAsync(ProfileType.RepairFacility);
		if (ratesProfileComponent2 != null)
		{
			RateStructCollection rateStructCollection2 = new RateStructCollection();
			rateStructCollection2.AddRange(ratesProfileComponent2.RateStructs.Where((RateStruct x) => x.Type == claimTypeShortName));
			RateTableInfo rateTableInfo2 = new RateTableInfo(ProfileType.RepairFacility.GetDisplayName(), rateStructCollection2)
			{
				RateSourceType = RateSourceType.RepairFacility,
				CurrentRateTableCode = ratesProfileComponent2.CurrentRateTableCode,
				DefaultRateTableCode = ((claimTypeShortName == "MC") ? ratesProfileComponent2.DefaultMotorCycleCode : ratesProfileComponent2.DefaultVehicleCode)
			};
			IIdentityService identityService = Container.Resolve<IIdentityService>();
			rateTableInfo2.DisplayName = identityService.AllLocations.Single((Location x) => x.Id == identityService.CurrentLocationId).Name;
			rateTableInfos.Add(rateTableInfo2);
		}
		return rateTableInfos;
	}

	public async Task<List<PdrMatrixInfo>> ReadAllMatricesFromProfilesAsync()
	{
		List<PdrMatrixInfo> pdrMatrixInfos = new List<PdrMatrixInfo>();
		PdrMatrixProfileComponent pdrMatrixProfileComponent = await addMatrixComponentAsync(ProfileType.ClaimOffice);
		if (pdrMatrixProfileComponent != null)
		{
			PdrMatrixInfo coPdrMatrixInfo = new PdrMatrixInfo(ProfileType.ClaimOffice.GetDisplayName(), pdrMatrixProfileComponent.Matrixes)
			{
				MatrixSourceType = RateSourceType.ClaimOffice,
				CurrentMatrixCode = pdrMatrixProfileComponent.CurrentVehicleCode,
				DefaultMatrixCode = pdrMatrixProfileComponent.DefaultVehicleCode
			};
			PdrMatrixInfo pdrMatrixInfo = coPdrMatrixInfo;
			pdrMatrixInfo.DisplayName = await getClaimOfficeNameAsync();
			pdrMatrixInfos.Add(coPdrMatrixInfo);
		}
		PdrMatrixProfileComponent pdrMatrixProfileComponent2 = await addMatrixComponentAsync(ProfileType.RepairFacility);
		if (pdrMatrixProfileComponent2 != null)
		{
			PdrMatrixInfo rfPdrMatrixInfo = new PdrMatrixInfo(ProfileType.RepairFacility.GetDisplayName(), pdrMatrixProfileComponent2.Matrixes)
			{
				MatrixSourceType = RateSourceType.RepairFacility,
				CurrentMatrixCode = pdrMatrixProfileComponent2.CurrentVehicleCode,
				DefaultMatrixCode = pdrMatrixProfileComponent2.DefaultVehicleCode
			};
			PdrMatrixInfo pdrMatrixInfo = rfPdrMatrixInfo;
			pdrMatrixInfo.DisplayName = await getRepairFacilityOfficeNameAsync();
			pdrMatrixInfos.Add(rfPdrMatrixInfo);
		}
		return pdrMatrixInfos;
	}

	private async Task<RatesProfileComponent> addRateComponentAsync(ProfileType profileType)
	{
		return await Container.Resolve<IProfileComponentFactory<RatesProfileComponent>>().CreateAsync(null, profileType);
	}

	private async Task<PdrMatrixProfileComponent> addMatrixComponentAsync(ProfileType profileType)
	{
		return await Container.Resolve<IProfileComponentFactory<PdrMatrixProfileComponent>>().CreateAsync(null, profileType);
	}

	public async Task<bool> SaveUpperRangeDataAsync(EstimateType estimateStage, EstimateType currentEstimateStage, PanelType panelType, int rowNumber, int changedValue)
	{
		bool saved = false;
		if (_cachedRatesComp != null && _cachedRatesComp.MatrixStruct != null)
		{
			if (!(await SetupMatrixForUpdateAsync(estimateStage, currentEstimateStage, panelType)))
			{
				return saved;
			}
			MatrixItem matrixOfHistory = _cachedRatesComp.MatrixStruct.GetMatrixOfHistory(panelType, estimateStage, currentEstimateStage);
			if (matrixOfHistory != null)
			{
				int count = matrixOfHistory.RowCollection.Count;
				if (changedValue == 999)
				{
					matrixOfHistory.SetRangeUpperLimit(getGridToMatrixRowNumber(rowNumber), 999);
				}
				else if (rowNumber == count)
				{
					matrixOfHistory.SetRangeUpperLimit(getGridToMatrixRowNumber(rowNumber), changedValue);
				}
				else if (rowNumber == count + 1)
				{
					matrixOfHistory.SetRangeUpperLimit(getGridToMatrixRowNumber(rowNumber), changedValue);
				}
				else
				{
					matrixOfHistory.SetRangeUpperLimit(getGridToMatrixRowNumber(rowNumber), changedValue);
					int i = rowNumber + 1;
					int num = changedValue + 1;
					for (; i <= count && i <= 15; i++)
					{
						int rangeUpperLimit = matrixOfHistory.GetRangeUpperLimit(getGridToMatrixRowNumber(i));
						if (num <= rangeUpperLimit)
						{
							break;
						}
						matrixOfHistory.SetRangeUpperLimit(getGridToMatrixRowNumber(i), num);
						if (num == 999)
						{
							break;
						}
						num++;
					}
				}
				await signalPdrMatrixUpdatedAsync(estimateStage, currentEstimateStage);
			}
		}
		return saved;
	}

	public async Task<bool> SaveMatrixDataAsync(EstimateType estimateStage, EstimateType currentEstimateStage, PanelType panelType, int rowNumber, int columnNumber, string changedValue)
	{
		_ = 1;
		try
		{
			if (_cachedRatesComp != null && _cachedRatesComp.MatrixStruct != null && await SetupMatrixForUpdateAsync(estimateStage, currentEstimateStage, panelType))
			{
				MatrixItem matrixOfHistory = _cachedRatesComp.MatrixStruct.GetMatrixOfHistory(panelType, estimateStage, currentEstimateStage);
				if (matrixOfHistory != null)
				{
					matrixOfHistory.SetMatrixValue(getGridToMatrixRowNumber(rowNumber), columnNumber, Convert.ToDecimal(changedValue, CultureInfo.CurrentCulture));
					await signalPdrMatrixUpdatedAsync(estimateStage, currentEstimateStage);
					return true;
				}
			}
			return false;
		}
		catch (Exception)
		{
			return false;
		}
	}

	public Task<bool> SetupMatrixForUpdateAsync(EstimateType estimateStage, EstimateType currentEstimateStage, PanelType panelType)
	{
		if (_cachedRatesComp != null && _cachedRatesComp.MatrixStruct != null)
		{
			MatrixItem matrixItem = _cachedRatesComp.MatrixStruct.UpsertMatrixOfHistory(panelType, estimateStage, currentEstimateStage);
			if (matrixItem != null)
			{
				if (matrixItem.EffectiveStage == (int)currentEstimateStage)
				{
					return Task.FromResult(result: true);
				}
				if (currentEstimateStage != EstimateType.UnrelatedPriorDamage)
				{
					EstimateType lastMatrixEffectiveStage = _cachedRatesComp.MatrixStruct.GetLastMatrixEffectiveStage();
					_cachedRatesComp.MatrixStruct.CreateEntry(currentEstimateStage, currentEstimateStage, lastMatrixEffectiveStage);
				}
				return Task.FromResult(result: true);
			}
		}
		return Task.FromResult(result: false);
	}

	public async Task<bool> SaveChargeTypeAsync(EstimateType estimateStage, EstimateType currentEstimateStage, PanelType panelType, bool resetTaxable, bool taxable, bool clearMatrixValues, PdrChargeType chargeType)
	{
		bool flag = false;
		if (_cachedRatesComp != null && _cachedRatesComp.MatrixStruct != null)
		{
			_matrixPreserver.StoreMatrix((chargeType == PdrChargeType.Dollar) ? PdrChargeType.Hour : PdrChargeType.Dollar, _cachedRatesComp.MatrixStruct, estimateStage, currentEstimateStage, panelType);
			bool resetChargeType = clearMatrixValues;
			_cachedRatesComp.MatrixStruct.ResetMatrixData(estimateStage, currentEstimateStage, resetChargeType, chargeType, resetTaxable, taxable, clearMatrixValues);
			_matrixPreserver.RestoreMatrix(chargeType, _cachedRatesComp.MatrixStruct, estimateStage, currentEstimateStage, panelType);
			flag = true;
			await signalPdrMatrixUpdatedAsync(estimateStage, currentEstimateStage);
		}
		return flag;
	}

	public async Task<bool> UpdatePdrMatrixAsync(MatrixStruct matrixStruct, EstimateType estimateStage, EstimateType currentEstimateStage)
	{
		Guard.RequireIsNotNull(matrixStruct, "matrixStruct");
		PdrChargeType? pdrChargeType = _cachedRatesComp.MatrixStruct.GetPdrChargeType(estimateStage, currentEstimateStage);
		PdrChargeType? pdrChargeType2 = matrixStruct.GetPdrChargeType(estimateStage, currentEstimateStage);
		_cachedRatesComp.MatrixStruct = matrixStruct;
		initMatrixStruct(_cachedRatesComp.MatrixStruct);
		await signalPdrMatrixUpdatedAsync(estimateStage, currentEstimateStage, pdrChargeType != pdrChargeType2);
		return true;
	}

	private Task<bool> updateInsurerPrepaidAmount(decimal insurerPrepaidAmount)
	{
		List<Estimate> source = WorkfileEstimatingService.Estimates.ToList();
		short lastEstimateId = source.Max((Estimate x) => x.EstimateId);
		if (source.First((Estimate x) => x.EstimateId == lastEstimateId).EstimateState != EstimateState.PRELIMINARY)
		{
			return Task.FromResult(result: false);
		}
		CurrentRates.RateStruct.UpdateRateOfHistory(RateHistoryType.InsuredPrepaid, (EstimateType)lastEstimateId, (EstimateType)lastEstimateId, isByPercent: false, insurerPrepaidAmount);
		return Task.FromResult(result: true);
	}

	private async Task<bool> updateDeductibleAsync(InsuranceDeductibleType deductibleType, decimal? deductibleAmount, decimal? deductibleCreditAmount)
	{
		await WorkfileEstimatingService.GetEstimateCompAsync();
		List<Estimate> source = WorkfileEstimatingService.Estimates.ToList();
		short lastEstimateId = source.Max((Estimate x) => x.EstimateId);
		if (source.First((Estimate x) => x.EstimateId == lastEstimateId).EstimateState != EstimateState.PRELIMINARY)
		{
			return false;
		}
		decimal deductibleAmount2 = (deductibleAmount.HasValue ? deductibleAmount.Value : 0m);
		decimal num = await WorkfileEstimatingService.ComputeDeductibleAsync(deductibleType, deductibleAmount2);
		CurrentRates.RateStruct.UpdateRateOfHistory(RateHistoryType.Deductible, (EstimateType)lastEstimateId, (EstimateType)lastEstimateId, isByPercent: false, num);
		if (deductibleCreditAmount.HasValue)
		{
			decimal newValue = ((deductibleCreditAmount.Value > num) ? num : deductibleCreditAmount.Value);
			CurrentRates.RateStruct.UpdateRateOfHistory(RateHistoryType.AppliedDeductibleCredit, (EstimateType)lastEstimateId, (EstimateType)lastEstimateId, isByPercent: false, newValue);
		}
		else
		{
			CurrentRates.RateStruct.FindRateHistoryByType(RateHistoryType.AppliedDeductibleCredit)?.Remove((EstimateType)lastEstimateId);
		}
		return true;
	}

	public ChargeCategory GetChargeCategory(ChargeCategorySubType type)
	{
		return _cachedRatesComp.RateStruct.FindChargeCategoryBySubType(type);
	}

	public async Task<bool> CreateChargeCategoryAsync(ChargeCategoryType chargeType, ApplicableTax applicableTax, EstimateType estimateStage, EstimateType currentEstimateStage, string chargeCategoryLabel, decimal chargeRate)
	{
		RateStruct rateStruct = _cachedRatesComp.RateStruct;
		if (rateStruct == null)
		{
			return false;
		}
		Guard.Require(Enumerable.Count(rateStruct.ChargeCategories, (ChargeCategory x) => x.Type.GetGroupName() == chargeType.GetGroupName() && !x.IsPermanent) < 4, $"Max number of [{chargeType}]charge categories reached.");
		ChargeCategorySubType chargeCategorySubType;
		ChargeCategorySubType chargeCategorySubType2;
		if (chargeType == ChargeCategoryType.Labor)
		{
			chargeCategorySubType = ChargeCategorySubType.LbrUser1;
			chargeCategorySubType2 = ChargeCategorySubType.MatBodySupplies;
		}
		else
		{
			chargeCategorySubType = ChargeCategorySubType.MiscUser1;
			chargeCategorySubType2 = ChargeCategorySubType.Max;
		}
		ChargeCategory chargeCategory = new ChargeCategory();
		ChargeCategorySubType chargeCategorySubType3 = ChargeCategorySubType.NoChrg;
		for (int num = (int)chargeCategorySubType; num < (int)chargeCategorySubType2; num++)
		{
			if (rateStruct.FindChargeCategoryBySubType((ChargeCategorySubType)num) == null && chargeCategorySubType3 == ChargeCategorySubType.NoChrg)
			{
				chargeCategorySubType3 = (ChargeCategorySubType)num;
			}
		}
		chargeCategory.SubType = chargeCategorySubType3;
		chargeCategory.Type = chargeType;
		chargeCategory.Label = chargeCategoryLabel;
		chargeCategory.IsPermanent = false;
		if (chargeType == ChargeCategoryType.Labor)
		{
			chargeCategory.Abbreviation = ((int)(chargeCategorySubType3 - 10 + 1)).ToString(CultureInfo.CurrentCulture);
		}
		else if (chargeType == ChargeCategoryType.Misc)
		{
			chargeCategory.Abbreviation = ((int)(chargeCategorySubType3 - 24 + 1)).ToString(CultureInfo.CurrentCulture);
		}
		rateStruct.AddChargeCategory(chargeCategory);
		chargeCategory.AssignTax(applicableTax);
		chargeCategory.SetRate(EstimateType.NoEstimate, EstimateType.NoEstimate, 0m);
		chargeCategory.SetRate(estimateStage, estimateStage, chargeRate);
		chargeCategory.SetRate(EstimateType.UnrelatedPriorDamage, EstimateType.UnrelatedPriorDamage, chargeRate);
		chargeCategory.SetRate(EstimateType.RelatedPriorDamage, EstimateType.RelatedPriorDamage, chargeRate);
		chargeCategory.MarkupHistory.SetRate(EstimateType.NoEstimate, EstimateType.NoEstimate, 0m);
		chargeCategory.MarkupHistory.SetRate(EstimateType.UnrelatedPriorDamage, EstimateType.UnrelatedPriorDamage, 0m);
		chargeCategory.MarkupHistory.SetRate(EstimateType.RelatedPriorDamage, EstimateType.RelatedPriorDamage, 0m);
		chargeCategory.DiscountHistory.SetRate(EstimateType.NoEstimate, EstimateType.NoEstimate, 0m);
		chargeCategory.DiscountHistory.SetRate(EstimateType.UnrelatedPriorDamage, EstimateType.UnrelatedPriorDamage, 0m);
		chargeCategory.DiscountHistory.SetRate(EstimateType.RelatedPriorDamage, EstimateType.RelatedPriorDamage, 0m);
		await signalRatesUpdatedAsync(estimateStage, currentEstimateStage);
		return true;
	}

	public async Task<bool> SaveChargeCategoryAsync(ChargeCategoryType chargeType, ChargeCategorySubType chargeSubType, ApplicableTax applicableTax, EstimateType estimateStage, EstimateType currentEstimateStage, string chargeCategoryLabel, decimal chargeRate)
	{
		bool saved = false;
		if (_cachedRatesComp != null && _cachedRatesComp.RateStruct != null)
		{
			ChargeCategory chargeCategory = _cachedRatesComp.RateStruct.ChargeCategories.FirstOrDefault((ChargeCategory x) => x.Type == chargeType && x.SubType == chargeSubType);
			Guard.RequireIsNotNull(chargeCategory, "unknown charge category code: " + chargeSubType);
			chargeCategory.Label = chargeCategoryLabel;
			chargeCategory.SetRate(estimateStage, currentEstimateStage, chargeRate);
			chargeCategory.AssignTax(applicableTax);
			saved = true;
			await signalRatesUpdatedAsync(estimateStage, currentEstimateStage);
		}
		return saved;
	}

	public async Task<bool> SavePartsMarkupAsync(decimal markup, EstimateType estimateStage, EstimateType currentEstimateStage)
	{
		bool saved = false;
		if (_cachedRatesComp != null && _cachedRatesComp.RateStruct != null)
		{
			_cachedRatesComp.RateStruct.UpdateRateOfHistory(RateHistoryType.PartsMarkup, estimateStage, currentEstimateStage, isByPercent: true, markup);
			saved = true;
			await signalRatesUpdatedAsync(estimateStage, currentEstimateStage);
		}
		return saved;
	}

	public async Task<bool> SaveDiscountRateAsync(decimal discountRate, EstimateType estimateStage, EstimateType currentEstimateStage, bool isByPercent)
	{
		bool saved = false;
		if (_cachedRatesComp != null && _cachedRatesComp.RateStruct != null)
		{
			_cachedRatesComp.RateStruct.UpdateRateOfHistory(RateHistoryType.BottomLineDiscount, estimateStage, currentEstimateStage, isByPercent, discountRate);
			saved = true;
			await signalRatesUpdatedAsync(estimateStage, currentEstimateStage);
		}
		return saved;
	}

	public async Task<bool> UpdateRateOfHistoryAsync(RateHistoryType rateHistoryType, EstimateType estimateStage, EstimateType currentEstimateStage, bool isByPercent, decimal rate)
	{
		bool saved = false;
		if (_cachedRatesComp != null && _cachedRatesComp.RateStruct != null)
		{
			_cachedRatesComp.RateStruct.UpdateRateOfHistory(rateHistoryType, estimateStage, currentEstimateStage, isByPercent, rate);
			saved = true;
			await signalRatesUpdatedAsync(estimateStage, currentEstimateStage);
		}
		return saved;
	}

	public async Task<bool> SaveChargeCategoryDiscountAsync(ChargeCategorySubType chargeSubType, EstimateType estimateStage, EstimateType currentEstimateStage, decimal rate)
	{
		bool saved = false;
		if (_cachedRatesComp != null && _cachedRatesComp.RateStruct != null)
		{
			ChargeCategory chargeCategory = _cachedRatesComp.RateStruct.ChargeCategories.FirstOrDefault((ChargeCategory x) => chargeSubType == x.SubType);
			Guard.RequireIsNotNull(chargeCategory, "Invalid Charge Category");
			chargeCategory.SetDiscount(estimateStage, currentEstimateStage, rate);
			saved = true;
			await signalRatesUpdatedAsync(estimateStage, currentEstimateStage);
		}
		return saved;
	}

	public async Task<bool> SaveTaxRateAsync(TaxType taxType, EstimateType estimateStage, EstimateType currentEstimateStage, decimal rate, bool applicable)
	{
		bool saved = false;
		if (_cachedRatesComp != null && _cachedRatesComp.RateStruct != null)
		{
			Tax tax = _cachedRatesComp.RateStruct.FindTaxByType(taxType);
			if (tax != null)
			{
				tax.CanBeApplied = applicable;
				if (!tax.CanBeApplied)
				{
					IEnumerableExtensions.ForEach(_cachedRatesComp.RateStruct.ChargeCategories, (ChargeCategory x) =>
					{
						x.AssignTax(taxType, isTaxable: false);
					});
				}
				tax.SetRate(estimateStage, currentEstimateStage, rate);
				saved = true;
				await signalRatesUpdatedAsync(estimateStage, currentEstimateStage);
			}
		}
		return saved;
	}

	public async Task<bool> AddTaxTierAsync(TaxType taxType, EstimateType estimateStage, EstimateType currentEstimateStage, decimal bottom, decimal percent, decimal surcharge)
	{
		bool saved = false;
		if (_cachedRatesComp != null && _cachedRatesComp.RateStruct != null)
		{
			Tax tax = _cachedRatesComp.RateStruct.FindTaxByType(taxType);
			if (tax != null)
			{
				TaxTier taxTier = new TaxTier
				{
					Bottom = bottom,
					Percent = percent,
					Surcharge = surcharge
				};
				tax.UpsertTier(estimateStage, currentEstimateStage, taxTier);
				saved = true;
				await signalRatesUpdatedAsync(estimateStage, currentEstimateStage);
			}
		}
		return saved;
	}

	public async Task<bool> SaveTaxTierAsync(TaxType taxType, EstimateType estimateStage, EstimateType currentEstimateStage, decimal bottom, decimal percent, decimal surcharge, int rowIndex)
	{
		bool saved = false;
		if (_cachedRatesComp != null && _cachedRatesComp.RateStruct != null)
		{
			Tax tax = _cachedRatesComp.RateStruct.FindTaxByType(taxType);
			if (tax != null)
			{
				if (rowIndex == 0)
				{
					tax.SetRate(estimateStage, currentEstimateStage, percent);
					tax.SetSurcharge(estimateStage, currentEstimateStage, surcharge);
				}
				else
				{
					TaxTier taxTier = new TaxTier
					{
						Bottom = bottom,
						Percent = percent,
						Surcharge = surcharge
					};
					tax.EditTier(estimateStage, currentEstimateStage, taxTier, rowIndex - 1);
				}
				saved = true;
				await signalRatesUpdatedAsync(estimateStage, currentEstimateStage);
			}
		}
		return saved;
	}

	public async Task<bool> RemoveTaxTierAsync(TaxType taxType, EstimateType estimateStage, EstimateType currentEstimateStage, decimal bottom)
	{
		bool saved = false;
		if (_cachedRatesComp != null && _cachedRatesComp.RateStruct != null)
		{
			Tax tax = _cachedRatesComp.RateStruct.FindTaxByType(taxType);
			if (tax != null)
			{
				tax.RemoveTier(estimateStage, currentEstimateStage, bottom);
				saved = true;
				await signalRatesUpdatedAsync(estimateStage, currentEstimateStage);
			}
		}
		return saved;
	}

	public async Task<bool> SaveAllowTierTaxAsync(EstimateType estimateStage, EstimateType currentEstimateStage, bool allowTierTax)
	{
		bool saved = false;
		if (_cachedRatesComp != null && _cachedRatesComp.RateStruct != null)
		{
			_cachedRatesComp.RateStruct.IsTaxTiered = allowTierTax;
			if (allowTierTax)
			{
				resetAllRates(estimateStage, currentEstimateStage);
			}
			await signalRatesUpdatedAsync(estimateStage, currentEstimateStage);
		}
		return saved;
	}

	private Task<bool> onDeleteEstimateAsync(EstimateDeletedMessage message)
	{
		Estimate estimateToDelete = message.DeletedEstimate;
		if (estimateToDelete.EstimateType != EstimateType.Estimate && estimateToDelete.EstimateType != EstimateType.E01 && estimateToDelete.EstimateType != EstimateType.RelatedPriorDamage && estimateToDelete.EstimateType != EstimateType.UnrelatedPriorDamage && estimateToDelete.EstimateType != EstimateType.TotalLoss)
		{
			foreach (ChargeCategory chargeCategory in CurrentRates.RateStruct.ChargeCategories)
			{
				chargeCategory.RateHistory.Rates.RemoveAll((RateItem r) => r.EffectiveStage == estimateToDelete.EstimateId);
			}
		}
		return Task.FromResult(result: true);
	}

	private void resetAllRates(EstimateType estimateStage, EstimateType currentEstimateStage)
	{
		foreach (Tax taxis in _cachedRatesComp.RateStruct.Taxes)
		{
			decimal rateAmount = 0.0m;
			taxis.SetRate(estimateStage, currentEstimateStage, rateAmount);
		}
	}

	public async Task<bool> UpdateRatesAsync(RateStruct rateStruct, RateSourceType rateSourceType, EstimateType estimateStage, EstimateType currentEstimateStage)
	{
		Guard.RequireIsNotNull(rateStruct, "rateStruct");
		_cachedRatesComp.RateStruct = rateStruct;
		_cachedRatesComp.SourceType = rateSourceType;
		await initRateStructAsync(_cachedRatesComp.RateStruct);
		await signalRatesUpdatedAsync(estimateStage, currentEstimateStage);
		return true;
	}

	public async Task<bool> ApplyRatesRetroactiveAsync(EstimateType estimateStage, EstimateType currentEstimateStage)
	{
		bool updated = false;
		if (estimateStage < EstimateType.S01)
		{
			return false;
		}
		if (_cachedRatesComp != null && _cachedRatesComp.RateStruct != null)
		{
			foreach (ChargeCategory item in _cachedRatesComp.RateStruct.ChargeCategories.Where((ChargeCategory x) => x.Type == ChargeCategoryType.Labor || x.Type == ChargeCategoryType.Materials))
			{
				RateItem rate = item.RateHistory.GetRate(estimateStage, estimateStage);
				if (rate != null)
				{
					updated = true;
					item.SetRate(estimateStage, EstimateType.E01, rate.ActualRate);
					for (EstimateType estimateType = EstimateType.S01; estimateType < estimateStage; estimateType++)
					{
						item.SetRate(estimateStage, estimateType, rate.ActualRate);
					}
				}
			}
		}
		if (updated)
		{
			await signalRatesUpdatedAsync(estimateStage, currentEstimateStage);
		}
		return updated;
	}

	public async Task<RateItem> GetRateHistoryItemAsync(RateHistoryType rateHistoryType, EstimateType estimateStage, EstimateType currentEstimateStage)
	{
		return await Task.Run(() => (_cachedRatesComp != null && _cachedRatesComp.RateStruct != null) ? _cachedRatesComp.RateStruct.GetRateOfHistory(rateHistoryType, estimateStage, currentEstimateStage) : null);
	}

	public Tax GetTax(TaxType taxType)
	{
		if (_cachedRatesComp != null && _cachedRatesComp.RateStruct != null)
		{
			return _cachedRatesComp.RateStruct.Taxes.SingleOrDefault((Tax t) => t.Type == taxType);
		}
		return null;
	}

	public async Task<decimal?> GetRateOfHistoryAsync(RateHistoryType rateHistoryType, EstimateType estimateStage, EstimateType currentEstimateStage)
	{
		return await Task.Run(() =>
		{
			if (_cachedRatesComp != null && _cachedRatesComp.RateStruct != null)
			{
				RateItem rateOfHistory = _cachedRatesComp.RateStruct.GetRateOfHistory(rateHistoryType, estimateStage, currentEstimateStage);
				if (rateOfHistory != null)
				{
					return rateOfHistory.ActualRate;
				}
			}
			return (decimal?)null;
		});
	}

	private static int getGridToMatrixRowNumber(int rowNumber)
	{
		return rowNumber - 1;
	}

	private Task signalRatesUpdatedAsync(EstimateType effectiveEstimateStage, EstimateType currentEstimateStage)
	{
		return Messenger.PublishAsync(new RatesUpdatedMessage(this, effectiveEstimateStage, currentEstimateStage, RatesUpdateType.Rates));
	}

	private Task signalPdrMatrixUpdatedAsync(EstimateType effectiveEstimateStage, EstimateType currentEstimateStage, bool? pdrMatrixChargeTypeChanged = null)
	{
		return Messenger.PublishAsync(new RatesUpdatedMessage(this, effectiveEstimateStage, currentEstimateStage, RatesUpdateType.PdrMatrix, pdrMatrixChargeTypeChanged));
	}

	private async Task<RateStruct> getInitializedRateStructFromProfileAsync(RatesProfileComponent ratesProfileComponent, ClaimType claimType)
	{
		RateStruct rateStruct = ratesProfileComponent.GetDefaultRateTable(claimType);
		if (rateStruct != null)
		{
			await initRateStructAsync(rateStruct);
		}
		return rateStruct;
	}

	private async Task initRateStructAsync(RateStruct rateStruct)
	{
		if (rateStruct == null)
		{
			return;
		}
		if (_cachedRatesComp.SourceType != RateSourceType.RepairFacility)
		{
			IWorkfileLocationService locationService = Container.Resolve<IWorkfileLocationService>();
			if ((await Container.Resolve<IReferenceDataService>().GetSingleOrDefaultAsync(new RepairFacilityReferenceDataCollection())).Dictionary[locationService.WorkfileLocation.RepairFacilityID].OverrideCOTaxRates)
			{
				await replaceCOTaxRatesWithRFTaxRatesAsync(rateStruct);
			}
		}
		rateStruct.CreateRpd(EstimateType.E01);
		rateStruct.CreateUpd(EstimateType.E01);
	}

	private async Task replaceCOTaxRatesWithRFTaxRatesAsync(RateStruct coRateStruct)
	{
		RateStruct rfDefaultRateStruct = (await Container.Resolve<IProfileComponentFactory<RatesProfileComponent>>().CreateAsync(null, ProfileType.RepairFacility)).GetDefaultRateTable(ClaimType.Vehicle);
		if (rfDefaultRateStruct == null || coRateStruct == null)
		{
			return;
		}
		IXmlSerializer<Tax> taxSerializer = Container.Resolve<IXmlSerializer<Tax>>();
		coRateStruct.IsTaxTiered = rfDefaultRateStruct.IsTaxTiered;
		for (TaxType pwTaxType = TaxType.Sales; pwTaxType <= TaxType.Other2; pwTaxType++)
		{
			Tax tax = rfDefaultRateStruct.FindTaxByType(pwTaxType);
			if (tax != null)
			{
				coRateStruct.ReplaceTaxByType(await taxSerializer.DeserializeAsync(await taxSerializer.SerializeAsync(tax, null)), pwTaxType);
			}
		}
	}

	private void initMatrixStruct(MatrixStruct matrixStruct)
	{
		if (matrixStruct != null)
		{
			matrixStruct.CreateRpd(EstimateType.E01);
			matrixStruct.CreateUpd(EstimateType.E01);
		}
	}

	private MatrixStruct getInitializedMatrixStructFromProfile(PdrMatrixProfileComponent pdrMatrixProfileComponent)
	{
		MatrixStruct defaultPdrMatrix = pdrMatrixProfileComponent.GetDefaultPdrMatrix();
		if (defaultPdrMatrix != null)
		{
			initMatrixStruct(defaultPdrMatrix);
		}
		return defaultPdrMatrix;
	}

	private async Task<string> getRepairFacilityOfficeNameAsync()
	{
		ProfileOfficeInformationComponent profileOfficeInformationComponent = await Container.Resolve<IWorkfileProfileDataService>().GetComponentAsync<ProfileOfficeInformationComponent>(ProfileType.RepairFacility);
		return (profileOfficeInformationComponent != null) ? profileOfficeInformationComponent.Name : "Repair Facility";
	}

	private async Task<string> getClaimOfficeNameAsync()
	{
		IWorkfileProfileDataService workfileProfileDataService = Container.Resolve<IWorkfileProfileDataService>();
		IInsuranceDataProvider insuranceDataProvider = Container.Resolve<IInsuranceDataProvider>();
		ClaimOfficeDisplay claimOfficeDisplay = (await workfileProfileDataService.GetClaimOfficesAsync(insuranceDataProvider.RoutingCompanyCode)).FirstOrDefault((ClaimOfficeDisplay x) => x.Code == insuranceDataProvider.ClaimOfficeCode);
		if (claimOfficeDisplay != null)
		{
			return string.IsNullOrWhiteSpace(claimOfficeDisplay.Name) ? claimOfficeDisplay.Code : claimOfficeDisplay.Name;
		}
		return null;
	}

	private async Task onPerformEstimateLockAsync(PerformEstimateLockMessage message)
	{
		IInsuranceDataProvider insuranceData = Container.Resolve<IInsuranceDataProvider>();
		IContactDataProvider contactData = Container.Resolve<IContactDataProvider>();
		IWorkfileEstimatingService estimateService = Container.Resolve<IWorkfileEstimatingService>();
		SFixedDecimal dec = EstimateUtility.CalculateDeductible(insuranceData.DeductibleType, insuranceData.DeductibleAmount, estimateService.LastEstimate.Totals.NetCost);
		await UpdateRateOfHistoryAsync(RateHistoryType.Deductible, estimateService.LastEstimate.EstimateType, estimateService.LastEstimate.EstimateType, isByPercent: false, SFixedDecimal.ToDecimal(dec));
		decimal rate = (insuranceData.InsurerPrepaidAmount.HasValue ? insuranceData.InsurerPrepaidAmount.Value : 0.00m);
		await UpdateRateOfHistoryAsync(RateHistoryType.InsuredPrepaid, estimateService.LastEstimate.EstimateType, estimateService.LastEstimate.EstimateType, isByPercent: false, rate);
		if (estimateService.LastEstimate.ApplyDeductibleCredit)
		{
			decimal appliedDeductibleCredit = estimateService.LastEstimate.Totals.GetAppliedDeductibleCredit(estimateService.LastEstimate, CurrentRates.RateStruct, contactData.VehicleOwnerContact.ContactType == ContactType.Insured, insuranceData.DeductibleCreditAmount, estimateService.LastEstimate.EstimateId, estimateService.LastEstimate.EstimateState, insuranceData.LossType);
			await UpdateRateOfHistoryAsync(RateHistoryType.AppliedDeductibleCredit, estimateService.LastEstimate.EstimateType, estimateService.LastEstimate.EstimateType, isByPercent: false, appliedDeductibleCredit);
		}
	}

	private Task onRollbackEstimateLockAsync(RollbackEstimateLockMessage message)
	{
		return Task.FromResult(result: true);
	}
}
