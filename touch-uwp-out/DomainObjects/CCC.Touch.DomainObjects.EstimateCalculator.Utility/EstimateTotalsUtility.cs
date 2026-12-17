using System;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Estimating.Utility;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.DomainObjects.Rates.Extensions;
using CCC.Touch.DomainObjects.Rules;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.EstimateCalculator.Utility;

public static class EstimateTotalsUtility
{
	private static bool CanIncludeBodySupply(EstimateRules estimateRules, SFixedDecimal sDecLaborHour, EstimateOperationType operation)
	{
		if (!estimateRules.TotalsRules.AllowBodySupply || sDecLaborHour == SFixedDecimalFactory.OneZeroDecimal)
		{
			return false;
		}
		bool flag = true;
		bool flag2 = estimateRules.TotalsRules.IncludeRepairHours;
		switch (operation)
		{
		case EstimateOperationType.Replace:
		case EstimateOperationType.Section:
		case EstimateOperationType.RecondReplace:
		case EstimateOperationType.RecoreReplace:
			flag2 = estimateRules.TotalsRules.IncludeReplaceSectionHours;
			break;
		case EstimateOperationType.Repair:
			flag2 = estimateRules.TotalsRules.IncludeRepairHours;
			break;
		case EstimateOperationType.RI:
			flag2 = estimateRules.TotalsRules.IncludeRIHours;
			break;
		case EstimateOperationType.None:
		case EstimateOperationType.Blank:
		case EstimateOperationType.BlankOverhaul:
			flag2 = estimateRules.TotalsRules.IncludeBlankOperationHours;
			break;
		default:
			flag = false;
			break;
		}
		return flag & flag2;
	}

	public static decimal CalculateBetterments(Estimate estimate, EstimateRules estimateRules, EstimateType lastEstId, IEstimateLine estimateLine, RateStruct rateStruct)
	{
		if (estimateLine.LineData == null)
		{
			return 0m;
		}
		if (estimateLine.LineData.Betterment.AdjustmentType == PriceAdjustmentType.None)
		{
			return 0m;
		}
		bool num = estimateLine.LineData.Betterment.IsBettermentForPrice() && !estimateLine.IsPriceIncluded;
		bool flag = estimateLine.LineData.Betterment.IsBettermentForLabor() && !estimateLine.IsLaborIncluded;
		bool flag2 = estimateLine.LineData.Betterment.IsBettermentForPaint() && !estimateLine.IsPaintIncluded;
		EstimateType estimateType = ((estimate.EstimateId == 40) ? lastEstId : EnumUtility.FromValue<EstimateType>(estimate.EstimateId));
		EstimateType estimateType2 = ((estimate.EstimateType == EstimateType.TotalLoss) ? estimateType : EnumUtility.FromValue<EstimateType>(estimateLine.OriginalEstID));
		SFixedDecimal sFixedDecimal = SFixedDecimalFactory.CreateTwoZeroDecimal();
		SFixedDecimal sFixedDecimal2 = SFixedDecimalFactory.CreateTwoZeroDecimal();
		SFixedDecimal sFixedDecimal3 = SFixedDecimalFactory.CreateTwoZeroDecimal();
		SFixedDecimal sFixedDecimal4 = SFixedDecimalFactory.CreateTwoZeroDecimal();
		SFixedDecimal sFixedDecimal5 = SFixedDecimalFactory.CreateTwoZeroDecimal();
		SFixedDecimal source;
		if (num)
		{
			source = SFixedDecimal.From(Convert.ToDecimal(estimateLine.PartQuantity * estimateLine.PartPrice));
			sFixedDecimal.AssignFrom(source);
		}
		if (flag)
		{
			SFixedDecimal sFixedDecimal6 = SFixedDecimalFactory.CreateOneZeroDecimal();
			source = SFixedDecimal.From(Convert.ToDecimal(estimateLine.LaborHours));
			sFixedDecimal6.AssignFrom(source);
			ChargeCategory chargeCategory = rateStruct.FindChargeCategoryBySubType(estimateLine.LaborChargeCategorySubType);
			if (chargeCategory != null)
			{
				SFixedDecimal sFixedDecimal7 = SFixedDecimalFactory.CreateTwoZeroDecimal();
				source = SFixedDecimal.From(chargeCategory.GetRate(estimateType, estimateType2));
				sFixedDecimal7.AssignFrom(source);
				if (sFixedDecimal7 != SFixedDecimal.Null)
				{
					source = sFixedDecimal6 * sFixedDecimal7;
					sFixedDecimal2.AssignFrom(source);
				}
			}
			if (CanIncludeBodySupply(estimateRules, sFixedDecimal6, estimateLine.LineOperation))
			{
				chargeCategory = rateStruct.FindChargeCategoryBySubType(ChargeCategorySubType.MatBodySupplies);
				if (chargeCategory != null)
				{
					SFixedDecimal sFixedDecimal8 = SFixedDecimalFactory.CreateTwoZeroDecimal();
					source = SFixedDecimal.From(chargeCategory.GetRate(estimateType, estimateType2));
					sFixedDecimal8.AssignFrom(source);
					if (sFixedDecimal8 != SFixedDecimal.Null)
					{
						source = sFixedDecimal6 * sFixedDecimal8;
						sFixedDecimal3.AssignFrom(source);
					}
				}
			}
		}
		if (flag2)
		{
			SFixedDecimal sFixedDecimal9 = SFixedDecimalFactory.CreateOneZeroDecimal();
			source = SFixedDecimal.From(Convert.ToDecimal(estimateLine.PaintHours));
			sFixedDecimal9.AssignFrom(source);
			ChargeCategory chargeCategory2 = rateStruct.FindChargeCategoryBySubType(ChargeCategorySubType.LbrPaint);
			if (chargeCategory2 != null)
			{
				SFixedDecimal sFixedDecimal10 = SFixedDecimalFactory.CreateTwoZeroDecimal();
				source = SFixedDecimal.From(chargeCategory2.GetRate(estimateType, estimateType2));
				sFixedDecimal10.AssignFrom(source);
				if (sFixedDecimal10 != SFixedDecimal.Null)
				{
					source = sFixedDecimal9 * sFixedDecimal10;
					sFixedDecimal4.AssignFrom(source);
				}
			}
			ChargeCategory chargeCategory3 = rateStruct.FindChargeCategoryBySubType(ChargeCategorySubType.MatPaint);
			if (chargeCategory3 != null)
			{
				SFixedDecimal sFixedDecimal11 = SFixedDecimalFactory.CreateTwoZeroDecimal();
				source = SFixedDecimal.From(chargeCategory3.GetRate(estimateType, estimateType2));
				sFixedDecimal11.AssignFrom(source);
				if (sFixedDecimal11 != SFixedDecimal.Null)
				{
					source = sFixedDecimal9 * sFixedDecimal11;
					sFixedDecimal5.AssignFrom(source);
				}
			}
		}
		SFixedDecimal sFixedDecimal12 = SFixedDecimalFactory.CreateTwoZeroDecimal();
		if (num)
		{
			SFixedDecimal sFixedDecimal13 = SFixedDecimalFactory.CreateTwoZeroDecimal();
			source = getTaxAmountForBetterment(rateStruct, estimateLine.LineData.PartChargeCategory, estimateType, estimateType2, sFixedDecimal);
			sFixedDecimal13.AssignFrom(source);
			source = sFixedDecimal / SFixedDecimalFactory.HundredForTwoDecimal;
			sFixedDecimal.AssignFrom(source);
			source = sFixedDecimal13 / SFixedDecimalFactory.HundredForTwoDecimal;
			sFixedDecimal13.AssignFrom(source);
			source = sFixedDecimal12 + sFixedDecimal + sFixedDecimal13;
			sFixedDecimal12.AssignFrom(source);
		}
		if (flag)
		{
			SFixedDecimal sFixedDecimal14 = SFixedDecimalFactory.CreateTwoZeroDecimal();
			source = getTaxAmountForBetterment(rateStruct, estimateLine.LaborChargeCategorySubType, estimateType, estimateType2, sFixedDecimal2);
			sFixedDecimal14.AssignFrom(source);
			source = sFixedDecimal2 / SFixedDecimalFactory.TenForOneDecimal;
			sFixedDecimal2.AssignFrom(source);
			source = sFixedDecimal14 / SFixedDecimalFactory.TenForOneDecimal;
			sFixedDecimal14.AssignFrom(source);
			source = sFixedDecimal12 + sFixedDecimal2 + sFixedDecimal14;
			sFixedDecimal12.AssignFrom(source);
			SFixedDecimal sFixedDecimal15 = SFixedDecimalFactory.CreateTwoZeroDecimal();
			source = getTaxAmountForBetterment(rateStruct, ChargeCategorySubType.MatBodySupplies, estimateType, estimateType2, sFixedDecimal3);
			sFixedDecimal15.AssignFrom(source);
			source = sFixedDecimal3 / SFixedDecimalFactory.TenForOneDecimal;
			sFixedDecimal3.AssignFrom(source);
			source = sFixedDecimal15 / SFixedDecimalFactory.TenForOneDecimal;
			sFixedDecimal15.AssignFrom(source);
			source = sFixedDecimal12 + sFixedDecimal3 + sFixedDecimal15;
			sFixedDecimal12.AssignFrom(source);
		}
		if (flag2)
		{
			SFixedDecimal sFixedDecimal16 = SFixedDecimalFactory.CreateTwoZeroDecimal();
			source = getTaxAmountForBetterment(rateStruct, ChargeCategorySubType.LbrPaint, estimateType, estimateType2, sFixedDecimal4);
			sFixedDecimal16.AssignFrom(source);
			source = sFixedDecimal4 / SFixedDecimalFactory.TenForOneDecimal;
			sFixedDecimal4.AssignFrom(source);
			source = sFixedDecimal16 / SFixedDecimalFactory.TenForOneDecimal;
			sFixedDecimal16.AssignFrom(source);
			source = sFixedDecimal12 + sFixedDecimal4 + sFixedDecimal16;
			sFixedDecimal12.AssignFrom(source);
			SFixedDecimal sFixedDecimal17 = SFixedDecimalFactory.CreateTwoZeroDecimal();
			source = getTaxAmountForBetterment(rateStruct, ChargeCategorySubType.MatPaint, estimateType, estimateType2, sFixedDecimal5);
			sFixedDecimal17.AssignFrom(source);
			source = sFixedDecimal5 / SFixedDecimalFactory.TenForOneDecimal;
			sFixedDecimal5.AssignFrom(source);
			source = sFixedDecimal17 / SFixedDecimalFactory.TenForOneDecimal;
			sFixedDecimal17.AssignFrom(source);
			source = sFixedDecimal12 + sFixedDecimal5 + sFixedDecimal17;
			sFixedDecimal12.AssignFrom(source);
		}
		SFixedDecimal source2 = SFixedDecimal.From(estimateLine.LineData.Betterment.Percentage);
		SFixedDecimal sFixedDecimal18 = SFixedDecimalFactory.CreateTwoZeroDecimal();
		sFixedDecimal18.AssignFrom(source2);
		source = sFixedDecimal12 * sFixedDecimal18;
		sFixedDecimal12.AssignFrom(source);
		return SFixedDecimal.ToDecimal(sFixedDecimal12);
	}

	private static SFixedDecimal getTaxAmountForBetterment(RateStruct rateStruct, ChargeCategorySubType chargeType, EstimateType effectiveStage, EstimateType originalLineId, SFixedDecimal sDecCost)
	{
		if (sDecCost == SFixedDecimalFactory.TwoZeroDecimal)
		{
			return SFixedDecimalFactory.CreateTwoZeroDecimal();
		}
		ChargeCategory chargeCategory = rateStruct.FindChargeCategoryBySubType(chargeType);
		if (chargeCategory == null)
		{
			return SFixedDecimalFactory.CreateTwoZeroDecimal();
		}
		SFixedDecimal sFixedDecimal = SFixedDecimalFactory.CreateTwoZeroDecimal();
		foreach (TaxType item in chargeCategory.ApplicableTax.ToTaxTypeList())
		{
			Tax tax = rateStruct.FindTaxByType(item);
			if (tax != null)
			{
				decimal decValue = 0m;
				RateItem rate = tax.TaxRateHistory.GetRate(effectiveStage, originalLineId);
				if (rate != null)
				{
					decValue = rate.ActualRate;
				}
				SFixedDecimal sFixedDecimal2 = SFixedDecimalFactory.CreateSixZeroDecimal();
				SFixedDecimal source = SFixedDecimal.From(decValue);
				sFixedDecimal2.AssignFrom(source);
				if (sFixedDecimal2 != SFixedDecimal.Null)
				{
					source = sFixedDecimal2 / SFixedDecimalFactory.HundredForFourDecimal;
					sFixedDecimal2.AssignFrom(source);
				}
				SFixedDecimal sFixedDecimal3 = new SFixedDecimal(9000000000L, 2);
				if (sDecCost > sFixedDecimal3)
				{
					sDecCost.AssignFrom(sFixedDecimal3);
				}
				source = sFixedDecimal + sDecCost * sFixedDecimal2;
				sFixedDecimal.AssignFrom(source);
			}
		}
		return sFixedDecimal;
	}
}
