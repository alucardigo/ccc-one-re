using System;
using System.Collections.Generic;
using System.Linq;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Motor;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.Estimating.Extensions;
using CCC.Touch.Estimating.Services.EstimatingService;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;
using CCC.Touch.Framework.Patterns.IoC;

namespace CCC.Touch.Estimating.Views.Workfile.Services.EstimatingService;

internal class InsertLineMotorEvents : ApplicationMotorEventsBase
{
	private const string AimHeadlampsDescription = "Aim headlamps";

	private const string EvacuateAndRechargeDescription = "Evacuate & recharge";

	protected bool _noSectionTime;

	private string _userSelectedLocation;

	private string _locationDescription;

	private EstimateLocationIndicator _selectedLocation;

	internal IMotorEventPrompts MotorEventPrompts { get; private set; }

	internal bool RestoreEstimate { get; private set; }

	private bool RestoreLogicInitiated { get; set; }

	private int? LaborHours { get; set; }

	private ChargeCategorySubType? LaborCategory { get; set; }

	protected override bool SectionTimePromptEnabled
	{
		get
		{
			if (OperationType == EstimateOperationType.Section)
			{
				return _noSectionTime;
			}
			return false;
		}
	}

	internal InsertLineMotorEvents(IContainer container, EstimateOperationType operationType, GlassData glassData, ChargeCategorySubType? chargeSubType, IMotorEventPrompts motorEventPrompts, Estimate estimate)
		: base(operationType, glassData, chargeSubType, container, estimate)
	{
		Guard.RequireIsNotNull(motorEventPrompts, "motorEventPrompts");
		MotorEventPrompts = motorEventPrompts;
	}

	public override bool OnNoRITime(int defaultHours, out bool defaultRRTime)
	{
		GenericPromptResult<bool> genericPromptResult = new GenericPromptResult<bool>(defaultValue: false);
		MotorEventPrompts.CheckNoRiTime(genericPromptResult);
		defaultRRTime = genericPromptResult.Value;
		if (genericPromptResult.IsCancelled)
		{
			return genericPromptResult.IsCancelled;
		}
		int defaultValue = 0;
		if (!genericPromptResult.IsCancelled & defaultRRTime)
		{
			defaultValue = defaultHours;
		}
		GenericPromptResult<int, int, ChargeCategorySubType> genericPromptResult2 = new GenericPromptResult<int, int, ChargeCategorySubType>(defaultValue, 0, ChargeCategorySubType.LbrBody);
		MotorEventPrompts.SelectRiTime(isRefinishHidden: true, genericPromptResult2);
		Guard.Require<ArgumentException>(genericPromptResult2.Value3 != ChargeCategorySubType.NoChrg, "Invalid Labor Category Selected.");
		genericPromptResult.IsCancelled = genericPromptResult2.IsCancelled;
		LaborHours = genericPromptResult2.Value1;
		LaborCategory = genericPromptResult2.Value3;
		return genericPromptResult.IsCancelled;
	}

	public override bool OnCheckRI(List<PromptInfo> entries, out int indexNumber)
	{
		GenericPromptResult<int> genericPromptResult = new GenericPromptResult<int>(-1);
		MotorEventPrompts.CheckRiTime(entries, genericPromptResult);
		indexNumber = genericPromptResult.Value;
		return genericPromptResult.IsCancelled;
	}

	public override bool OnCheckMultipleSections(List<PromptInfo> entries, out int indexNumber)
	{
		GenericPromptResult<int> genericPromptResult = new GenericPromptResult<int>(-1);
		MotorEventPrompts.SelectSectionTime(entries, genericPromptResult);
		indexNumber = genericPromptResult.Value;
		return genericPromptResult.IsCancelled;
	}

	public override bool OnCheckDrillTime(out bool forNewPanel)
	{
		GenericPromptResult<bool> genericPromptResult = new GenericPromptResult<bool>(defaultValue: false);
		MotorEventPrompts.CheckDrillTime(genericPromptResult);
		forNewPanel = genericPromptResult.Value;
		return genericPromptResult.IsCancelled;
	}

	public override bool OnCheckRearBumperRI(decimal curRiTime, List<PromptInfo> entries, out int indexNumber)
	{
		indexNumber = -1;
		entries = entries ?? new List<PromptInfo>();
		if (entries.Count == 0)
		{
			PromptResult promptResult = new PromptResult();
			MotorEventPrompts.VerifyAction("Part does not match the previously selected R&I time. Select anyway?", promptResult);
			return promptResult.IsCancelled;
		}
		GenericPromptResult<int> genericPromptResult = new GenericPromptResult<int>(-1);
		MotorEventPrompts.SelectOverlapRiTime(entries, genericPromptResult);
		indexNumber = genericPromptResult.Value;
		bool isCancelled = genericPromptResult.IsCancelled;
		if (!genericPromptResult.IsCancelled && curRiTime != entries[indexNumber].LaborHours)
		{
			PromptResult promptResult2 = new PromptResult();
			MotorEventPrompts.VerifyAction("Part does not match the previously selected R&I time. Select anyway?", promptResult2);
			return promptResult2.IsCancelled;
		}
		return isCancelled;
	}

	public override bool OnCheckBackGlassRI(decimal curRiTime, List<PromptInfo> entries, out int selectedIndex)
	{
		selectedIndex = -1;
		GenericPromptResult<int> indexPromptResult = new GenericPromptResult<int>(selectedIndex);
		MotorEventPrompts.SelectOverlapTime(entries, indexPromptResult);
		bool isCancelled = indexPromptResult.IsCancelled;
		if (!indexPromptResult.IsCancelled)
		{
			selectedIndex = indexPromptResult.Value;
			if (curRiTime > 0m && curRiTime != entries.Single((PromptInfo x) => x.Index == indexPromptResult.Value).LaborHours)
			{
				PromptResult promptResult = new PromptResult();
				MotorEventPrompts.VerifyAction("Part does not match the previously selected R&I time. Select anyway?", promptResult);
				isCancelled = promptResult.IsCancelled;
			}
		}
		return isCancelled;
	}

	public override bool OnCheckLaborAdds(List<PromptInfo> entries, out List<int> selectedIndexes)
	{
		selectedIndexes = new List<int>();
		List<PromptInfo> list = new List<PromptInfo>(entries);
		GenericPromptResult<IEnumerable<int>> genericPromptResult = new GenericPromptResult<IEnumerable<int>>(new List<int>());
		foreach (int index in getPreSelectedLaborAdds(entries))
		{
			PromptInfo item = list.Single((PromptInfo l) => l.Index == index);
			list.Remove(item);
			selectedIndexes.Add(index);
		}
		if (list.Count <= 0)
		{
			return genericPromptResult.IsCancelled;
		}
		MotorEventPrompts.CheckLaborAdds(list, genericPromptResult);
		selectedIndexes.AddRange(genericPromptResult.Value);
		if (genericPromptResult.IsCancelled && RestoreLogicInitiated)
		{
			RestoreEstimate = true;
		}
		return genericPromptResult.IsCancelled;
	}

	private IEnumerable<int> getPreSelectedLaborAdds(IEnumerable<PromptInfo> entries)
	{
		List<int> list = new List<int>();
		RepairFacilityEstimatics estimatingConfig = EstimatingService.EstimatingConfig;
		Guard.RequireIsNotNull(estimatingConfig, "estimatics");
		foreach (PromptInfo entry in entries)
		{
			if (entry != null)
			{
				string text = entry.Description.ToLower();
				if ((text.Contains("Aim headlamps".ToLower()) && estimatingConfig.AimHeadlamps == EstimateLaborPromptType.AddWithoutPrompt) || (text.Contains("Evacuate & recharge".ToLower()) && estimatingConfig.EvacuateAndRecharge == EstimateLaborPromptType.AddWithoutPrompt))
				{
					list.Add(entry.Index);
				}
			}
		}
		return list;
	}

	public override bool OnNoSectionTime()
	{
		_noSectionTime = true;
		return true;
	}

	public override bool OnCheckLineStatus(int position, LineStatus reason, ref int newPosition)
	{
		bool result = false;
		if (EstimatingService.SequenceType == EstimateSequenceType.None && reason == LineStatus.GroupDoesNotExist)
		{
			GenericPromptResult<int> genericPromptResult = new GenericPromptResult<int>(newPosition);
			MotorEventPrompts.GetLineInsertPosition(genericPromptResult);
			newPosition = genericPromptResult.Value;
			result = genericPromptResult.IsCancelled;
		}
		return result;
	}

	public override bool OnAddForEdging(IEstimateLineProperty property, out bool addForEdging, out bool withClearCoat)
	{
		addForEdging = true;
		withClearCoat = false;
		bool result = false;
		bool flag = VehicleOptionsService.SelectedVehicleOptions.Contains("IP");
		if (property.LineOperation == EstimateOperationType.Replace || property.LineOperation == EstimateOperationType.RecondReplace || property.LineOperation == EstimateOperationType.RecoreReplace || property.LineOperation == EstimateOperationType.Section || property.LineOperation == EstimateOperationType.Blank || property.LineOperation == EstimateOperationType.Repair)
		{
			if (EstimatingService.EstimatingConfig.AddForEdging == EstimateLaborPromptType.AddWithClearCoat)
			{
				if (flag)
				{
					addForEdging = true;
					withClearCoat = true;
				}
				else
				{
					addForEdging = true;
					withClearCoat = false;
				}
				return result;
			}
			if (EstimatingService.EstimatingConfig.AddForEdging == EstimateLaborPromptType.AddWithoutClearCoat)
			{
				addForEdging = true;
				withClearCoat = false;
				return result;
			}
			if (EstimatingService.EstimatingConfig.AddForEdging == EstimateLaborPromptType.AlwaysPrompt)
			{
				GenericPromptResult<AddOnLineResult> genericPromptResult = new GenericPromptResult<AddOnLineResult>(new AddOnLineResult(flag));
				MotorEventPrompts.CheckAddForEdging(genericPromptResult);
				addForEdging = genericPromptResult.Value.AddLine;
				withClearCoat = genericPromptResult.Value.WithClearCoat;
				return genericPromptResult.IsCancelled;
			}
		}
		else if (property.LineOperation == EstimateOperationType.Refinish)
		{
			addForEdging = false;
			withClearCoat = false;
			return result;
		}
		return result;
	}

	public override bool OnAddForLockPillar(IEstimateLineProperty property, out bool add, out bool withClearCoat)
	{
		add = true;
		withClearCoat = false;
		bool result = false;
		if (property.LineOperation == EstimateOperationType.Replace || property.LineOperation == EstimateOperationType.RecondReplace || property.LineOperation == EstimateOperationType.RecoreReplace || property.LineOperation == EstimateOperationType.Section || property.LineOperation == EstimateOperationType.Blank || property.LineOperation == EstimateOperationType.Repair)
		{
			GenericPromptResult<AddOnLineResult> genericPromptResult = new GenericPromptResult<AddOnLineResult>(new AddOnLineResult(VehicleOptionsService.SelectedVehicleOptions.Contains("IP")));
			MotorEventPrompts.CheckAddForLockPillar(genericPromptResult);
			add = genericPromptResult.Value.AddLine;
			withClearCoat = genericPromptResult.Value.WithClearCoat;
			return genericPromptResult.IsCancelled;
		}
		if (property.LineOperation == EstimateOperationType.Refinish)
		{
			add = false;
			withClearCoat = false;
			return result;
		}
		return result;
	}

	public override bool OnAddForInside(IEstimateLineProperty property, out bool add, out bool withClearCoat)
	{
		add = true;
		withClearCoat = false;
		bool result = false;
		bool flag = VehicleOptionsService.SelectedVehicleOptions.Contains("IP");
		if (property.LineOperation == EstimateOperationType.Replace || property.LineOperation == EstimateOperationType.RecondReplace || property.LineOperation == EstimateOperationType.RecoreReplace || property.LineOperation == EstimateOperationType.Section || property.LineOperation == EstimateOperationType.Blank || property.LineOperation == EstimateOperationType.Repair)
		{
			if (EstimatingService.EstimatingConfig.AddForInside == EstimateLaborPromptType.AddWithClearCoat)
			{
				if (flag)
				{
					add = true;
					withClearCoat = true;
				}
				else
				{
					add = true;
					withClearCoat = false;
				}
				return result;
			}
			if (EstimatingService.EstimatingConfig.AddForInside == EstimateLaborPromptType.AddWithoutClearCoat)
			{
				add = true;
				withClearCoat = false;
				return result;
			}
			if (EstimatingService.EstimatingConfig.AddForInside == EstimateLaborPromptType.AlwaysPrompt)
			{
				GenericPromptResult<AddOnLineResult> genericPromptResult = new GenericPromptResult<AddOnLineResult>(new AddOnLineResult(flag));
				MotorEventPrompts.CheckAddForInside(genericPromptResult);
				add = genericPromptResult.Value.AddLine;
				withClearCoat = genericPromptResult.Value.WithClearCoat;
				return genericPromptResult.IsCancelled;
			}
		}
		else if (property.LineOperation == EstimateOperationType.Refinish)
		{
			add = false;
			withClearCoat = false;
		}
		return result;
	}

	public override bool OnAddforUnderside(IEstimateLineProperty property, bool onlyComplete, out bool add, out bool withClearCoat, out bool usePerimeter)
	{
		add = true;
		withClearCoat = false;
		usePerimeter = false;
		bool result = false;
		bool flag = VehicleOptionsService.SelectedVehicleOptions.Contains("IP");
		if (property.LineOperation == EstimateOperationType.Replace || property.LineOperation == EstimateOperationType.RecondReplace || property.LineOperation == EstimateOperationType.RecoreReplace || property.LineOperation == EstimateOperationType.Section || property.LineOperation == EstimateOperationType.Blank || property.LineOperation == EstimateOperationType.Repair)
		{
			if (EstimatingService.EstimatingConfig.AddForUnderside == EstimateLaborPromptType.AddWithClearCoat)
			{
				if (flag)
				{
					add = true;
					withClearCoat = true;
					usePerimeter = false;
				}
				else
				{
					add = true;
					withClearCoat = false;
					usePerimeter = false;
				}
				return result;
			}
			if (EstimatingService.EstimatingConfig.AddForUnderside == EstimateLaborPromptType.AddWithoutClearCoat)
			{
				add = true;
				withClearCoat = false;
				usePerimeter = false;
				return result;
			}
			if (EstimatingService.EstimatingConfig.AddForUnderside == EstimateLaborPromptType.AlwaysPrompt)
			{
				if (onlyComplete)
				{
					GenericPromptResult<AddOnLineResult> genericPromptResult = new GenericPromptResult<AddOnLineResult>(new AddOnLineResult(flag));
					MotorEventPrompts.CheckAddForUnderside(genericPromptResult);
					add = genericPromptResult.Value.AddLine;
					withClearCoat = genericPromptResult.Value.WithClearCoat;
					usePerimeter = false;
					return genericPromptResult.IsCancelled;
				}
				GenericPromptResult<AddOnLineResult> genericPromptResult2 = new GenericPromptResult<AddOnLineResult>(new AddOnLineResult(flag));
				MotorEventPrompts.CheckAddForPerimeterUnderside(genericPromptResult2);
				add = genericPromptResult2.Value.AddLine;
				withClearCoat = genericPromptResult2.Value.WithClearCoat;
				usePerimeter = genericPromptResult2.Value.UsePerimeter;
				return genericPromptResult2.IsCancelled;
			}
		}
		else if (property.LineOperation == EstimateOperationType.Refinish)
		{
			add = false;
			withClearCoat = false;
			usePerimeter = false;
			return result;
		}
		return result;
	}

	public override bool OnAddTwoTone(out bool add)
	{
		GenericPromptResult<bool> genericPromptResult = new GenericPromptResult<bool>(defaultValue: true);
		MotorEventPrompts.CheckAddTwoTone(genericPromptResult);
		add = genericPromptResult.Value;
		return genericPromptResult.IsCancelled;
	}

	public override void OnAssemblyPartExist()
	{
		MotorEventPrompts.NotifyAssemblyPartExist();
	}

	public override bool OnBumperRefOffCar(out bool refinishOffCar)
	{
		bool result = false;
		if (EstimatingService.EstimatingConfig.BumperRefinish == EstimateLaborPromptType.DoNotPrompt)
		{
			refinishOffCar = true;
			return result;
		}
		GenericPromptResult<bool> genericPromptResult = new GenericPromptResult<bool>(defaultValue: false);
		MotorEventPrompts.CheckRefinishBumperOffVehicle(EstimatingService.EstimatingConfig.BumperRefinish == EstimateLaborPromptType.YesDefault, genericPromptResult);
		refinishOffCar = genericPromptResult.Value;
		return genericPromptResult.IsCancelled;
	}

	public override bool OnCheckCVA(CvaCheckType type, int reconditionRecoreType, out bool result)
	{
		result = false;
		bool result2 = false;
		switch (type)
		{
		case CvaCheckType.AllowCvaChecking:
			if (OperationType != EstimateOperationType.RecondReplace && OperationType != EstimateOperationType.RecoreReplace)
			{
				result = true;
			}
			break;
		case CvaCheckType.SelectAssemblyPart:
		{
			GenericPromptResult<bool> genericPromptResult = new GenericPromptResult<bool>(defaultValue: false);
			MotorEventPrompts.CheckCva(genericPromptResult);
			result = genericPromptResult.Value;
			if (result)
			{
				RestoreLogicInitiated = true;
			}
			result2 = genericPromptResult.IsCancelled;
			break;
		}
		}
		return result2;
	}

	public override bool OnCheckReconditioned(string partDescription, out bool apply, ref IEstimateLineProperty property)
	{
		apply = false;
		return false;
	}

	public override bool OnDuplicatePartFound(MotorPart part, DuplicatePartCheckType duplicate)
	{
		EstimateLocationType estimateLocationType = EstimateLocationType.None;
		if (string.IsNullOrEmpty(part.LocationID))
		{
			if (part.IsLeftRightPart ?? false)
			{
				estimateLocationType = EstimateLocationType.LeftRight;
			}
			else
			{
				string text = (part.DuplicatePart ?? string.Empty).ToUpper();
				if (text == "W" || text == "H")
				{
					estimateLocationType = EstimateLocationType.LeftRightFrontRear;
				}
			}
		}
		if (estimateLocationType == EstimateLocationType.None)
		{
			_userSelectedLocation = string.Empty;
			_selectedLocation = EstimateLocationIndicator.None;
		}
		string text2 = part.Description;
		if (!string.IsNullOrEmpty(_userSelectedLocation))
		{
			text2 = _userSelectedLocation + text2;
		}
		PromptResult promptResult = new PromptResult();
		MotorEventPrompts.CheckAddDuplicatePart(duplicate, text2, promptResult);
		return promptResult.IsCancelled;
	}

	public override bool OnMisMatchVehicle(bool yearMismatch, bool makeMismatch, bool modelMismatch, bool engineMismatch, bool optionsMismatch)
	{
		PromptResult promptResult = new PromptResult();
		MotorEventPrompts.NotifyVehicleMismatch(yearMismatch, makeMismatch, modelMismatch, engineMismatch, optionsMismatch, promptResult);
		return promptResult.IsCancelled;
	}

	public override bool OnOptionalRefinish(IEstimateLineProperty property, out bool refinish)
	{
		bool result = false;
		if (property.PartType == EstimatePartType.Recycled)
		{
			if (property.MotorPaintData == null)
			{
				refinish = false;
				return result;
			}
			if (property.PaintHours == 0)
			{
				refinish = false;
				return result;
			}
		}
		if (property.PaintHours > 0)
		{
			refinish = true;
			return false;
		}
		GenericPromptResult<bool> genericPromptResult = new GenericPromptResult<bool>(defaultValue: false);
		MotorEventPrompts.QueryRefinishPart(genericPromptResult);
		refinish = genericPromptResult.Value;
		if (!genericPromptResult.IsCancelled && !refinish)
		{
			_partCompareDataList.ToEnumerable().ForEach((PartCompareData x) =>
			{
				x.PaintHours = 0;
			});
		}
		return genericPromptResult.IsCancelled;
	}

	public override bool OnCheckDiscontinuedPart(IEstimateLineProperty property, out bool result)
	{
		GenericPromptResult<bool> genericPromptResult = new GenericPromptResult<bool>(defaultValue: false);
		MotorEventPrompts.QueryDiscontinuedPart(genericPromptResult);
		result = genericPromptResult.Value;
		return genericPromptResult.IsCancelled;
	}

	public override bool OnCheckPartPrice(IEstimateLineProperty property)
	{
		GenericPromptResult<decimal, ChargeCategorySubType> genericPromptResult = new GenericPromptResult<decimal, ChargeCategorySubType>(property.PartPrice.FromEstimatingPrice(), property.LineData.PartChargeCategory);
		MotorEventPrompts.SelectPriceInformation(genericPromptResult);
		property.PartPrice = genericPromptResult.Value1.ToEstimatingPrice();
		property.LineData.PartChargeCategory = genericPromptResult.Value2;
		return genericPromptResult.IsCancelled;
	}

	internal override bool OnCheckSubletGlassPrice(IEstimateLineProperty property)
	{
		GenericPromptResult<decimal, ChargeCategorySubType> genericPromptResult = new GenericPromptResult<decimal, ChargeCategorySubType>(property.PartPrice.FromEstimatingPrice(), property.LineData.PartChargeCategory);
		MotorEventPrompts.SelectPriceInformation(genericPromptResult);
		property.PartPrice = genericPromptResult.Value1.ToEstimatingPrice();
		property.LineData.PartChargeCategory = genericPromptResult.Value2;
		return genericPromptResult.IsCancelled;
	}

	public override bool OnReplaceAssemblyPart(decimal cost, out bool result)
	{
		GenericPromptResult<bool> genericPromptResult = new GenericPromptResult<bool>(defaultValue: false);
		MotorEventPrompts.QueryReplaceAssemblyPart(cost, genericPromptResult);
		result = genericPromptResult.Value;
		return genericPromptResult.IsCancelled;
	}

	public override bool OnGetSubletInformation(IEstimateLineProperty property)
	{
		GenericPromptResult<decimal, ChargeCategorySubType> genericPromptResult = new GenericPromptResult<decimal, ChargeCategorySubType>(property.PartPrice.FromEstimatingPrice(), property.LineData.PartChargeCategory);
		MotorEventPrompts.SelectSubletInformation(genericPromptResult);
		property.PartPrice = genericPromptResult.Value1.ToEstimatingPrice();
		property.LineData.PartChargeCategory = genericPromptResult.Value2;
		return genericPromptResult.IsCancelled;
	}

	public override bool OnGetSectionInformation(IEstimateLineProperty property)
	{
		GenericPromptResult<decimal, ChargeCategorySubType, EstimatePartType> genericPromptResult = new GenericPromptResult<decimal, ChargeCategorySubType, EstimatePartType>(property.PartPrice.FromEstimatingPrice(), property.LineData.PartChargeCategory, property.PartType);
		MotorEventPrompts.SelectPartInformation(genericPromptResult);
		property.PartPrice = genericPromptResult.Value1.ToEstimatingPrice();
		property.LineData.PartChargeCategory = genericPromptResult.Value2;
		property.PartType = genericPromptResult.Value3;
		return genericPromptResult.IsCancelled;
	}

	public override bool OnCheckPartLocation(EstimateLocationType locationType, out EstimateLocationIndicator locationID, ref IEstimateLineProperty property)
	{
		bool flag = false;
		locationID = EstimateLocationIndicator.None;
		_userSelectedLocation = string.Empty;
		_selectedLocation = EstimateLocationIndicator.None;
		if (locationType != EstimateLocationType.None)
		{
			GenericPromptResult<EstimateLocationIndicator> genericPromptResult = new GenericPromptResult<EstimateLocationIndicator>(EstimateLocationIndicator.None);
			MotorEventPrompts.QueryLeftRightPartLocation(locationType, genericPromptResult);
			flag = genericPromptResult.IsCancelled;
			locationID = genericPromptResult.Value;
			if (!flag)
			{
				_selectedLocation = genericPromptResult.Value;
				switch (genericPromptResult.Value)
				{
				case EstimateLocationIndicator.Left:
					_userSelectedLocation = "LT ";
					break;
				case EstimateLocationIndicator.Right:
					_userSelectedLocation = "RT ";
					break;
				case EstimateLocationIndicator.Spare:
					_userSelectedLocation = "Spare ";
					break;
				case EstimateLocationIndicator.LeftFront:
					_userSelectedLocation = "LT/Front ";
					break;
				case EstimateLocationIndicator.LeftRear:
					_userSelectedLocation = "LT/Rear ";
					break;
				case EstimateLocationIndicator.RightFront:
					_userSelectedLocation = "RT/Front ";
					break;
				case EstimateLocationIndicator.RightRear:
					_userSelectedLocation = "RT/Rear ";
					break;
				default:
					throw new CCCEnumSwitchException(genericPromptResult.Value);
				case EstimateLocationIndicator.None:
					break;
				}
			}
			_locationDescription = locationID.GetDisplayName() + " ";
		}
		return flag;
	}

	public override bool OnSelectNewAssemblyPart(List<PromptInfo> entries, decimal totalCost, out int indexNumber)
	{
		GenericPromptResult<int> genericPromptResult = new GenericPromptResult<int>(-1);
		MotorEventPrompts.SelectAssembly(totalCost, entries, genericPromptResult);
		indexNumber = genericPromptResult.Value;
		if (!genericPromptResult.IsCancelled)
		{
			RestoreLogicInitiated = true;
		}
		return genericPromptResult.IsCancelled;
	}

	public override bool OnCheckAltDatabase(MotorPart motorPart, ref IEstimateLineProperty property, ref EstimatePartType partType, out List<IStdDBProperty> standardPropertyList, out List<IEstimateLineProperty> racegAddsList)
	{
		standardPropertyList = null;
		racegAddsList = null;
		GenericPromptResult<IEstimateLineProperty, EstimatePartType> genericPromptResult = new GenericPromptResult<IEstimateLineProperty, EstimatePartType>(property, partType);
		MotorEventPrompts.CheckReplaceManual(genericPromptResult);
		if (genericPromptResult.IsCancelled)
		{
			return true;
		}
		partType = genericPromptResult.Value2;
		property = genericPromptResult.Value1;
		if (property.GetIDBPropData<RacegAssembly>() != null)
		{
			GenericPromptResult<IEnumerable<IEstimateLineProperty>> genericPromptResult2 = new GenericPromptResult<IEnumerable<IEstimateLineProperty>>(new List<IEstimateLineProperty>());
			MotorEventPrompts.CheckRecycledLaborAdds(genericPromptResult2);
			if (genericPromptResult2.IsCancelled)
			{
				return true;
			}
			racegAddsList = new List<IEstimateLineProperty>(genericPromptResult2.Value);
		}
		return false;
	}

	public override bool OnPostCheck(MotorPart part, ref IEstimateLineProperty property, ref List<IEstimateLineProperty> adds)
	{
		bool flag = base.OnPostCheck(part, ref property, ref adds);
		if (flag)
		{
			return flag;
		}
		if (LaborCategory.HasValue)
		{
			property.LaborCategory = (byte)LaborCategory.Value;
		}
		if (LaborHours.HasValue)
		{
			property.LaborHours = LaborHours.Value;
		}
		if (SectionTimePromptEnabled)
		{
			int paintHours = property.PaintHours;
			GenericPromptResult<int, int, ChargeCategorySubType> genericPromptResult = new GenericPromptResult<int, int, ChargeCategorySubType>(0, paintHours, ChargeCategorySubType.LbrBody);
			MotorEventPrompts.SelectRepairTime(isRefinishHidden: false, genericPromptResult);
			Guard.Require<ArgumentException>(genericPromptResult.Value3 != ChargeCategorySubType.NoChrg, "Invalid Labor Category Selected.");
			flag = genericPromptResult.IsCancelled;
			if (flag)
			{
				return true;
			}
			property.LaborHours = genericPromptResult.Value1;
			property.PaintHours = genericPromptResult.Value2;
			property.LaborCategory = (byte)genericPromptResult.Value3;
		}
		if (OperationType == EstimateOperationType.Repair || OperationType == EstimateOperationType.Align)
		{
			int defaultValue = property.PaintHours;
			if (property.MotorPaintData != null && property.MotorPaintData.FlatPanelHours > 0)
			{
				defaultValue = property.MotorPaintData.FlatPanelHours;
			}
			if (OperationType == EstimateOperationType.Align)
			{
				defaultValue = 0;
			}
			GenericPromptResult<int, int, ChargeCategorySubType> genericPromptResult2 = new GenericPromptResult<int, int, ChargeCategorySubType>(0, defaultValue, ChargeCategorySubType.NoChrg);
			MotorEventPrompts.SelectRepairTime(OperationType == EstimateOperationType.Align, genericPromptResult2);
			flag = genericPromptResult2.IsCancelled;
			if (flag)
			{
				return true;
			}
			Guard.Require<ArgumentException>(genericPromptResult2.Value3 != ChargeCategorySubType.NoChrg, "Invalid Labor Category Selected.");
			property.PartQuantity = 0;
			property.PartPrice = 0;
			property.LaborHours = genericPromptResult2.Value1;
			property.PaintHours = genericPromptResult2.Value2;
			property.LaborCategory = (byte)genericPromptResult2.Value3;
			EstimateOperationType? operationType = OperationType;
			EstimateOperationType estimateOperationType = EstimateOperationType.Repair;
			if (operationType.GetValueOrDefault() == estimateOperationType && operationType.HasValue && property.CheckRepairVsReplace(EstimatingService, RatesService, MotorEventPrompts) && OperationType != property.LineOperation)
			{
				property.SetModifyLineOperation(modify: true);
				OperationType = property.LineOperation;
			}
		}
		if (OperationType == EstimateOperationType.RefinishBlend)
		{
			bool flag2 = VehicleOptionsService.SelectedVehicleOptions.Contains("IP");
			bool flag3 = VehicleOptionsService.SelectedVehicleOptions.Contains("HP");
			if (!flag2 && !flag3)
			{
				GenericPromptResult<bool> genericPromptResult3 = new GenericPromptResult<bool>(defaultValue: false);
				MotorEventPrompts.QueryRefinishPart(genericPromptResult3, "Blend formula is not available. Enter time manually?");
				if (genericPromptResult3.IsCancelled)
				{
					return true;
				}
				if (genericPromptResult3.Value)
				{
					GenericPromptResult<int> genericPromptResult4 = new GenericPromptResult<int>(0);
					MotorEventPrompts.SelectRefinishTime(genericPromptResult4);
					if (genericPromptResult4.IsCancelled)
					{
						return true;
					}
					property.PaintHours = genericPromptResult4.Value;
				}
			}
			else if ((flag2 | flag3) && (OnGetBlendRules().IsBlendPromptEnabled ? 1 : 5) == 1)
			{
				GenericPromptResult<int> genericPromptResult5 = new GenericPromptResult<int>(property.PaintHours);
				MotorEventPrompts.SelectRefinishTime(genericPromptResult5);
				if (genericPromptResult5.IsCancelled)
				{
					return true;
				}
				property.PaintHours = genericPromptResult5.Value;
			}
		}
		if ((OperationType == EstimateOperationType.Repair || OperationType == EstimateOperationType.Replace) && property.LineData != null)
		{
			GenericPromptResult<string> genericPromptResult6 = new GenericPromptResult<string>(null);
			MotorEventPrompts.CheckLineNotes(genericPromptResult6);
			if (!string.IsNullOrEmpty(genericPromptResult6.Value))
			{
				property.LineData.Note = genericPromptResult6.Value;
			}
		}
		string text = property.Description;
		if (!string.IsNullOrEmpty(_locationDescription) && !string.IsNullOrEmpty(text))
		{
			text = _locationDescription + text;
		}
		property.Description = text;
		return flag;
	}
}
