using System;
using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects.Aftermarket;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.EstimateCalculator.Utility;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Estimating.Utility;
using CCC.Touch.DomainObjects.Motor;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.DomainObjects.Rates.Extensions;
using CCC.Touch.Estimating.Extensions;
using CCC.Touch.Estimating.Services;
using CCC.Touch.Estimating.Views.Workfile.Sections.Contacts;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;
using CCC.Touch.Framework.Patterns.IoC;

namespace CCC.Touch.Estimating.Views.Workfile.Services.EstimatingService;

internal abstract class ApplicationMotorEventsBase : IMotorEvents
{
	protected class Constants
	{
		internal const string NonMatchingRiTime = "Part does not match the previously selected R&I time. Select anyway?";

		internal const string SectionTimeNotAvailable = "Section time is not available. Enter time manually?";
	}

	protected PartCompareDataList _partCompareDataList = new PartCompareDataList();

	public EstimateOperationType? OperationType { get; protected set; }

	internal GlassData GlassData { get; private set; }

	internal IInsuranceDataProvider InsuranceData { get; private set; }

	internal WorkfileEstimatingService EstimatingService { get; private set; }

	internal IWorkfileRatesService RatesService { get; private set; }

	internal IWorkfileVehicleOptionService VehicleOptionsService { get; private set; }

	internal IPartService PartService { get; private set; }

	internal Estimate Estimate { get; private set; }

	internal ChargeCategorySubType? ChargeSubType { get; private set; }

	internal RateStruct RateStruct { get; private set; }

	internal MatrixStruct MatrixStruct { get; private set; }

	protected abstract bool SectionTimePromptEnabled { get; }

	protected ApplicationMotorEventsBase(IContainer container, Estimate estimate)
	{
		OperationType = null;
		Guard.RequireIsNotNull(container, "container");
		EstimatingService = (WorkfileEstimatingService)container.Resolve<IWorkfileEstimatingService>();
		RatesService = container.Resolve<IWorkfileRatesService>();
		VehicleOptionsService = container.Resolve<IWorkfileVehicleOptionService>();
		PartService = container.Resolve<IPartService>();
		InsuranceData = container.Resolve<IInsuranceDataProvider>();
		Guard.RequireIsNotNull(estimate, "estimate");
		Estimate = estimate;
	}

	protected ApplicationMotorEventsBase(EstimateOperationType operationType, GlassData glassData, ChargeCategorySubType? chargeSubType, IContainer container, Estimate estimate)
	{
		OperationType = operationType;
		GlassData = glassData;
		ChargeSubType = chargeSubType;
		Guard.RequireIsNotNull(container, "container");
		EstimatingService = (WorkfileEstimatingService)container.Resolve<IWorkfileEstimatingService>();
		VehicleOptionsService = container.Resolve<IWorkfileVehicleOptionService>();
		PartService = container.Resolve<IPartService>();
		InsuranceData = container.Resolve<IInsuranceDataProvider>();
		IWorkfileRatesService workfileRatesService = container.Resolve<IWorkfileRatesService>();
		RateStruct = workfileRatesService.CurrentRates.RateStruct;
		MatrixStruct = workfileRatesService.CurrentRates.MatrixStruct;
		Guard.RequireIsNotNull(estimate, "estimate");
		Estimate = estimate;
	}

	public abstract bool OnNoRITime(int defaultHours, out bool defaultRRTime);

	public abstract bool OnCheckRI(List<PromptInfo> entries, out int indexNumber);

	public abstract bool OnCheckMultipleSections(List<PromptInfo> entries, out int indexNumber);

	public abstract bool OnCheckDrillTime(out bool forNewPanel);

	public abstract bool OnCheckRearBumperRI(decimal curRITime, List<PromptInfo> entries, out int indexNumber);

	public abstract bool OnCheckBackGlassRI(decimal curRITime, List<PromptInfo> entries, out int indexNumber);

	public abstract bool OnCheckLaborAdds(List<PromptInfo> entries, out List<int> selectedIndexes);

	public abstract bool OnCheckLineStatus(int position, LineStatus reason, ref int newPosition);

	public abstract bool OnAddForEdging(IEstimateLineProperty property, out bool add, out bool withClearCoat);

	public abstract bool OnAddForLockPillar(IEstimateLineProperty property, out bool add, out bool withClearCoat);

	public abstract bool OnAddForInside(IEstimateLineProperty property, out bool add, out bool withClearCoat);

	public abstract bool OnAddforUnderside(IEstimateLineProperty property, bool onlyComplete, out bool add, out bool withClearCoat, out bool usePerimeter);

	public abstract bool OnAddTwoTone(out bool add);

	public abstract void OnAssemblyPartExist();

	public abstract bool OnBumperRefOffCar(out bool refinishOffCar);

	public abstract bool OnCheckCVA(CvaCheckType type, int reconditionRecoreType, out bool result);

	public abstract bool OnCheckReconditioned(string partDescription, out bool apply, ref IEstimateLineProperty property);

	public abstract bool OnDuplicatePartFound(MotorPart part, DuplicatePartCheckType duplicate);

	public abstract bool OnMisMatchVehicle(bool yearMismatch, bool makeMismatch, bool modelMismatch, bool engineMismatch, bool optionsMismatch);

	public abstract bool OnOptionalRefinish(IEstimateLineProperty property, out bool refinish);

	public abstract bool OnReplaceAssemblyPart(decimal cost, out bool result);

	public abstract bool OnCheckPartLocation(EstimateLocationType locationType, out EstimateLocationIndicator locationID, ref IEstimateLineProperty property);

	public abstract bool OnSelectNewAssemblyPart(List<PromptInfo> entries, decimal totalCost, out int indexNumber);

	public abstract bool OnCheckAltDatabase(MotorPart motorPart, ref IEstimateLineProperty property, ref EstimatePartType partType, out List<IStdDBProperty> stdDbProperties, out List<IEstimateLineProperty> estLineProperties);

	public abstract bool OnCheckDiscontinuedPart(IEstimateLineProperty property, out bool result);

	public abstract bool OnCheckPartPrice(IEstimateLineProperty property);

	internal abstract bool OnCheckSubletGlassPrice(IEstimateLineProperty property);

	public virtual bool OnGetSubletInformation(IEstimateLineProperty property)
	{
		return false;
	}

	public virtual bool OnGetSectionInformation(IEstimateLineProperty property)
	{
		return false;
	}

	public virtual void OnClearCoatRecalc(bool overCap, int totalClearCoatHours)
	{
		Estimate.OverClearCoatCap = overCap;
		Estimate.ClearCoatTotal = totalClearCoatHours.FromEstimatingHours();
	}

	public virtual bool OnDoPaintLogic()
	{
		return true;
	}

	public virtual decimal OnGetClearCoatCap()
	{
		return EstimatingService.EstimateRules.RefinishRules.MaxClearCoatHours.FromEstimatingHours();
	}

	public virtual bool OnNoSectionTime()
	{
		return false;
	}

	public virtual void OnUpdateApplicationLineData(ref IEstimateLine estimateLine)
	{
		EstimateLineData estimateLineData = new EstimateLineData();
		if (estimateLine.LineData != null)
		{
			estimateLineData = (EstimateLineData)estimateLine.LineData.Clone();
			estimateLine.RemoveIDBData(estimateLine.LineData);
		}
		estimateLine.SetIDBData(estimateLineData);
		if (estimateLine.IsAddOnLine())
		{
			if (estimateLine.OriginalEstID <= 0)
			{
				estimateLine.OriginalEstID = Estimate.EstimateId;
				estimateLineData.LineModifyEstID = Estimate.EstimateId;
			}
		}
		else
		{
			estimateLine.OriginalEstID = Estimate.EstimateId;
			estimateLineData.LineModifyEstID = Estimate.EstimateId;
		}
		estimateLineData.LineType = EstimateLineType.EstimateReg;
		if (Estimate.EstimateType == EstimateType.UnrelatedPriorDamage)
		{
			estimateLineData.LineType = EstimateLineType.EstimateUpd;
		}
		else if (Estimate.EstimateType == EstimateType.RelatedPriorDamage)
		{
			estimateLineData.LineType = EstimateLineType.EstimateRpd;
		}
		if (estimateLine.GenericLineSource == GenericLineSourceType.Header)
		{
			estimateLine.Description = "   " + (estimateLine.Description.SafeTrim() ?? string.Empty);
		}
	}

	public virtual void OnUpdateApplicationLineProperty(ref IEstimateLineProperty estimateLineProperty)
	{
		EstimateLineData iDBPropData = new EstimateLineData();
		if (estimateLineProperty.LineData != null)
		{
			iDBPropData = (EstimateLineData)estimateLineProperty.LineData.Clone();
			estimateLineProperty.RemoveIDBPropData(estimateLineProperty.LineData);
		}
		estimateLineProperty.SetIDBPropData(iDBPropData);
	}

	public virtual int GetReconditionRecoreType()
	{
		if (OperationType.HasValue)
		{
			if (OperationType == EstimateOperationType.RecondReplace)
			{
				return 1;
			}
			if (OperationType == EstimateOperationType.RecoreReplace)
			{
				return 2;
			}
		}
		return 0;
	}

	private bool addSubletGlassInfo(IEstimateLineProperty property, List<IEstimateLineProperty> adds)
	{
		property.LineData.IsDesciptionModified = true;
		property.LineData.DescriptionModified = true;
		property.LineData.IsSubletGlassLine = true;
		ChargeCategory chargeCategory = RateStruct.FindChargeCategoryBySubType(ChargeCategorySubType.PartStd);
		property.LineData.PartChargeCategory = ((!chargeCategory.ApplicableTax.ToTaxTypeList().Any()) ? ChargeCategorySubType.PartMiscUntaxed : ChargeCategorySubType.PartMiscTaxed);
		property.PartQuantity = 1;
		property.LaborHours = 0;
		property.PaintHours = 0;
		property.PartType = EstimatePartType.Aftermarket;
		property.CleanSubletGlassDescription();
		string description = property.Description;
		int num = GlassData.GlassPartPrice.ToEstimatingPrice();
		int num2 = GlassData.KitPartPrice.ToEstimatingPrice();
		string text = description;
		if (num == 0)
		{
			text += " plus kit";
			if (OnCheckSubletGlassPrice(property))
			{
				return true;
			}
			num = property.PartPrice;
		}
		else if (num2 > 0)
		{
			text += " plus kit";
			num += num2;
		}
		property.Description = text;
		property.PartPrice = num;
		IEstimateLineProperty estimateLineProperty = EstimatingService.CreateLineProperties();
		estimateLineProperty.SetIDBPropData(new EstimateLineData());
		estimateLineProperty.BuildAlternatePartMetadata(EstimatingService.EstimateRules);
		string text2 = description;
		text2 += " Labor";
		estimateLineProperty.Description = text2;
		estimateLineProperty.LineData.IsDesciptionModified = true;
		estimateLineProperty.LineData.DescriptionModified = true;
		estimateLineProperty.LineData.IsSubletGlassLine = true;
		ChargeCategory chargeCategory2 = RateStruct.FindChargeCategoryBySubType(ChargeCategorySubType.LbrGlass);
		estimateLineProperty.LineData.PartChargeCategory = ((!chargeCategory2.ApplicableTax.ToTaxTypeList().Any()) ? ChargeCategorySubType.PartMiscUntaxed : ChargeCategorySubType.PartMiscTaxed);
		estimateLineProperty.PartQuantity = 1;
		estimateLineProperty.PartPrice = (int)GlassData.LaborRate * 100;
		estimateLineProperty.LineOperation = EstimateOperationType.Sublet;
		estimateLineProperty.GenericLineSourceSubType = GenericLineSourceSubType.SubletGlassLaborAdd;
		adds.Add(estimateLineProperty);
		return false;
	}

	public virtual bool OnPostCheck(IStdDBPart part, ref IEstimateLineProperty property, ref List<IEstimateLineProperty> adds)
	{
		Guard.RequireIsNotNull(part, "part");
		if (part is MotorPart part2)
		{
			return OnPostCheck(part2, ref property, ref adds);
		}
		if (part is PartCodePart part3)
		{
			return OnPostCheck(part3, ref property, ref adds);
		}
		throw new CCCException("Unrecognized Part Detected: " + part.GetType().FullName);
	}

	public virtual bool OnPostCheck(PartCodePart part, ref IEstimateLineProperty property, ref List<IEstimateLineProperty> adds)
	{
		if (ChargeSubType.HasValue && ChargeSubType != ChargeCategorySubType.NoChrg)
		{
			property.LaborCategory = (byte)ChargeSubType.Value;
		}
		if (property.LaborCategory == 0)
		{
			property.LaborCategory = 1;
		}
		property.IsOpenItem = false;
		Task<List<AftermarketPartStatus>> partStatusAsync = PartService.GetPartStatusAsync();
		partStatusAsync.Wait();
		property.LineData.PrefixDescription = property.BuildPrefixDescription(EstimatingService.EstimateRules, partStatusAsync.Result);
		property.LineData.SuffixDescription = property.BuildSuffixDescription();
		property.BuildAlternatePartMetadata(EstimatingService.EstimateRules);
		return false;
	}

	public virtual bool OnPostCheck(MotorPart part, ref IEstimateLineProperty property, ref List<IEstimateLineProperty> adds)
	{
		if (ChargeSubType.HasValue && ChargeSubType != ChargeCategorySubType.NoChrg)
		{
			property.LaborCategory = (byte)ChargeSubType.Value;
		}
		if (property.LaborCategory == 0)
		{
			property.LaborCategory = 1;
		}
		property.IsOpenItem = false;
		if (!string.IsNullOrEmpty(part.PartNumber))
		{
			bool flag = false;
			if (string.Equals(part.Status, "D", StringComparison.OrdinalIgnoreCase) && OperationType == EstimateOperationType.Replace)
			{
				flag = OnCheckDiscontinuedPart(property, out var result);
				flag = !result | flag;
			}
			if (!flag && !SectionTimePromptEnabled && part.PartPrice == 0)
			{
				EstimateOperationType? operationType = OperationType;
				EstimateOperationType estimateOperationType = EstimateOperationType.Replace;
				if ((operationType.GetValueOrDefault() != estimateOperationType || !operationType.HasValue || property.PartPrice == 0) && GlassData == null && OperationType != EstimateOperationType.Pdr && OperationType != EstimateOperationType.Sublet)
				{
					flag = OnCheckPartPrice(property);
				}
			}
			if (flag)
			{
				return true;
			}
		}
		switch (OperationType)
		{
		case EstimateOperationType.RecondReplace:
			property.LineData.PartChargeCategory = (EstimatingService.EstimateRules.PartDatabaseSelectRules.TaxRecondRecore ? ChargeCategorySubType.PartStd : ChargeCategorySubType.PartMiscUntaxed);
			property.LineData.RecondRecoreType = RecondRecoreType.ReconditionPart;
			break;
		case EstimateOperationType.RecoreReplace:
			property.LineData.PartChargeCategory = (EstimatingService.EstimateRules.PartDatabaseSelectRules.TaxRecondRecore ? ChargeCategorySubType.PartStd : ChargeCategorySubType.PartMiscUntaxed);
			property.LineData.RecondRecoreType = RecondRecoreType.RecorePart;
			break;
		case EstimateOperationType.Sublet:
			property.LineData.PartChargeCategory = ChargeCategorySubType.PartMiscUntaxed;
			if (GlassData == null && OnGetSubletInformation(property))
			{
				return true;
			}
			break;
		}
		if (property.PartType == EstimatePartType.Tire)
		{
			property.PartPrice = _partCompareDataList.Oem.Price;
			property.LaborHours = _partCompareDataList.Oem.LaborHours;
			property.ManualPriceIncluded = _partCompareDataList.Oem.ManualPriceInclude;
			property.ManualLaborIncluded = _partCompareDataList.Oem.ManualLaborInclude;
		}
		RacegAssembly iDBPropData = property.GetIDBPropData<RacegAssembly>();
		if (iDBPropData == null)
		{
			string text = part.LocationID ?? string.Empty;
			if (!(text == "L"))
			{
				if (text == "R")
				{
					property.Description = "RT " + property.Description;
				}
			}
			else
			{
				property.Description = "LT " + property.Description;
			}
		}
		if (iDBPropData != null && property.MotorData != null && property.GetIDBPropData<RpsData>() == null && property.PartType == EstimatePartType.Recycled)
		{
			property.Description = property.GetRecycledPartDescription(part);
		}
		else if (!string.IsNullOrEmpty(_partCompareDataList.Oem.Description) && !string.IsNullOrEmpty(property.Description))
		{
			property.Description = _partCompareDataList.Oem.Description + property.Description;
		}
		Task<List<AftermarketPartStatus>> partStatusAsync = PartService.GetPartStatusAsync();
		partStatusAsync.Wait();
		if (GlassData != null)
		{
			if (adds == null)
			{
				adds = new List<IEstimateLineProperty>();
			}
			if (addSubletGlassInfo(property, adds))
			{
				return true;
			}
		}
		property.LineData.CiecaCode = part.CiecaCode;
		property.LineData.PrefixDescription = property.BuildPrefixDescription(EstimatingService.EstimateRules, partStatusAsync.Result);
		property.LineData.SuffixDescription = property.BuildSuffixDescription();
		property.BuildAlternatePartMetadata(EstimatingService.EstimateRules);
		return false;
	}

	public virtual void OnGetBlendPercentages(out int percentageClearCoat, out int percentageThreeStage)
	{
		BlendRules blendRules = OnGetBlendRules();
		percentageClearCoat = (int)(blendRules.TwoStageBlendPercentage * 100m);
		percentageThreeStage = (int)(blendRules.ThreeStageBlendPercentage * 100m);
	}

	public virtual BlendRules OnGetBlendRules()
	{
		BlendRules blendRules = null;
		BlendRules blendRules2 = EstimatingService.BlendRules.FirstOrDefault((BlendRules rule) => rule.CarrierCode == null);
		if (!InsuranceData.RoutingCompanyCode.IsNullOrWhiteSpace())
		{
			blendRules = EstimatingService.BlendRules.FirstOrDefault((BlendRules rule) => string.Compare(rule.CarrierCode, InsuranceData.RoutingCompanyCode, StringComparison.CurrentCultureIgnoreCase) == 0);
		}
		if (blendRules != null)
		{
			return blendRules;
		}
		if (blendRules2 != null)
		{
			return blendRules2;
		}
		return BlendRulesDefaults.DefaultBlendRules;
	}
}
