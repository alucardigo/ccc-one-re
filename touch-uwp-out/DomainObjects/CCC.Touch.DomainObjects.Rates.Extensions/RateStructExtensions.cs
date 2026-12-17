using System.Linq;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.Rates.Extensions;

public static class RateStructExtensions
{
	private const int MaxUserDefaultLabor = 4;

	private const int MaxUserDefaultMisc = 4;

	public static Tax FindTaxByType(this RateStruct rateStruct, TaxType taxType)
	{
		return rateStruct.Taxes.FirstOrDefault((Tax x) => x.Type == taxType);
	}

	public static void ReplaceTaxByType(this RateStruct rateStruct, Tax tax, TaxType taxType)
	{
		rateStruct.Taxes.RemoveAll((Tax t) => t.Type == taxType);
		rateStruct.Taxes.Add(tax);
	}

	public static ChargeCategory FindChargeCategoryBySubType(this RateStruct rateStruct, ChargeCategorySubType chargeSubTypeValue)
	{
		return rateStruct.ChargeCategories.FirstOrDefault((ChargeCategory x) => x.SubType == chargeSubTypeValue);
	}

	public static RateHistory FindRateHistoryByType(this RateStruct rateStruct, RateHistoryType rateHistoryType)
	{
		return rateStruct.RateHistory.FirstOrDefault((RateHistory x) => x.Type == rateHistoryType);
	}

	public static RateItem GetTaxRateByType(this RateStruct rateStruct, TaxType taxType, EstimateType effectiveStage, EstimateType originalStage)
	{
		RateItem result = null;
		Tax tax = rateStruct.FindTaxByType(taxType);
		if (tax != null)
		{
			result = tax.TaxRateHistory.GetRate(effectiveStage, originalStage);
		}
		return result;
	}

	public static RateItem GetRateOfHistory(this RateStruct rateStruct, RateHistoryType rateHistoryType, EstimateType effectiveStage, EstimateType originalStage)
	{
		RateItem result = null;
		RateHistory rateHistory = rateStruct.FindRateHistoryByType(rateHistoryType);
		if (rateHistory != null)
		{
			result = rateHistory.GetRate(effectiveStage, originalStage);
		}
		return result;
	}

	public static decimal? GetRateOfHistoryAsPercent(this RateStruct rateStruct, RateHistoryType rateHistoryType, EstimateType effectiveStage, EstimateType originalStage)
	{
		RateItem rateOfHistory = rateStruct.GetRateOfHistory(rateHistoryType, effectiveStage, originalStage);
		if (rateOfHistory == null)
		{
			return null;
		}
		SFixedDecimal source = SFixedDecimal.From(rateOfHistory.ActualRate);
		SFixedDecimal sFixedDecimal = new SFixedDecimal(0L, 3);
		sFixedDecimal.AssignFrom(source);
		source = sFixedDecimal / SFixedDecimalFactory.HundredForTwoDecimal;
		sFixedDecimal.AssignFrom(source);
		return SFixedDecimal.ToDecimal(sFixedDecimal);
	}

	public static void CreateChargeCategory(this RateStruct rateStruct, EstimateType originalStage, EstimateOtherCharge otherCharge)
	{
		Guard.Require(rateStruct.ChargeCategories.Select((ChargeCategory x) => x.SubType.GetGroupName() == otherCharge.ChargeType.GetGroupName()).Count() < 4, $"Max number of [{otherCharge.ChargeType}]charge categories reached.");
		ChargeCategory chargeCategory = new ChargeCategory
		{
			Type = EnumUtility.FromDisplayGroupName<ChargeCategoryType>(otherCharge.ChargeType.GetDisplayGroupName()),
			SubType = otherCharge.ChargeType,
			Label = otherCharge.Description,
			Abbreviation = otherCharge.ChargeType.ToAbbreviation(),
			IsPermanent = false
		};
		chargeCategory.SetRate(originalStage, originalStage, otherCharge.UnitPrice);
		if (rateStruct.GetTaxRateByType(TaxType.Sales, originalStage, originalStage) != null)
		{
			chargeCategory.AssignTax(TaxType.Sales);
		}
		if (rateStruct.GetTaxRateByType(TaxType.TotalLoss, originalStage, originalStage) != null)
		{
			chargeCategory.AssignTax(TaxType.TotalLoss);
		}
		if (rateStruct.GetTaxRateByType(TaxType.Municipal, originalStage, originalStage) != null)
		{
			chargeCategory.AssignTax(TaxType.Municipal);
		}
		if (rateStruct.GetTaxRateByType(TaxType.County, originalStage, originalStage) != null)
		{
			chargeCategory.AssignTax(TaxType.County);
		}
		if (rateStruct.GetTaxRateByType(TaxType.Other1, originalStage, originalStage) != null)
		{
			chargeCategory.AssignTax(TaxType.Other1);
		}
		if (rateStruct.GetTaxRateByType(TaxType.Other2, originalStage, originalStage) != null)
		{
			chargeCategory.AssignTax(TaxType.Other2);
		}
		chargeCategory.SetRate(EstimateType.UnrelatedPriorDamage, EstimateType.UnrelatedPriorDamage, otherCharge.UnitPrice);
		chargeCategory.SetRate(EstimateType.RelatedPriorDamage, EstimateType.RelatedPriorDamage, otherCharge.UnitPrice);
		rateStruct.ChargeCategories.Add(chargeCategory);
	}

	public static void AddChargeCategory(this RateStruct rateStruct, ChargeCategory chargeCategory)
	{
		int index = getIndex(rateStruct, chargeCategory);
		rateStruct.ChargeCategories.Insert(index, chargeCategory);
	}

	public static void AddMarkupHistory(this RateStruct rateStruct, ChargeCategory chargeCategory)
	{
		int index = getIndex(rateStruct, chargeCategory);
		rateStruct.ChargeCategories.Insert(index, chargeCategory);
	}

	public static void AddDiscountHistory(this RateStruct rateStruct, ChargeCategory chargeCategory)
	{
		int index = getIndex(rateStruct, chargeCategory);
		rateStruct.ChargeCategories.Insert(index, chargeCategory);
	}

	public static void UpdateRateOfHistory(this RateStruct rateStruct, RateHistoryType rateHistoryType, EstimateType effectiveStage, EstimateType originalStage, bool isByPercent, decimal newValue)
	{
		RateHistory rateHistory = rateStruct.FindRateHistoryByType(rateHistoryType);
		if (rateHistory != null)
		{
			RateItem rateItem = rateHistory.Upsert(originalStage, effectiveStage);
			if (rateItem != null)
			{
				rateItem.ActualRate = newValue;
				rateItem.IsByPercentage = isByPercent;
			}
		}
	}

	public static void CreateRpd(this RateStruct rateStruct, EstimateType estimateStage)
	{
		foreach (RateHistory item in rateStruct.RateHistory)
		{
			item.CreateRpd(estimateStage);
		}
		foreach (ChargeCategory chargeCategory in rateStruct.ChargeCategories)
		{
			chargeCategory.CreateRpd(estimateStage);
		}
		foreach (Tax taxis in rateStruct.Taxes)
		{
			taxis.TaxRateHistory.CreateRpd(estimateStage);
		}
	}

	public static void CreateUpd(this RateStruct rateStruct, EstimateType estimateStage)
	{
		foreach (RateHistory item in rateStruct.RateHistory)
		{
			item.CreateUpd(estimateStage);
		}
		foreach (ChargeCategory chargeCategory in rateStruct.ChargeCategories)
		{
			chargeCategory.CreateUpd(estimateStage);
		}
		foreach (Tax taxis in rateStruct.Taxes)
		{
			taxis.TaxRateHistory.CreateUpd(estimateStage);
		}
	}

	private static int getIndex(RateStruct rateStruct, ChargeCategory chargeCategory)
	{
		ChargeCategorySubType chargeCategorySubType;
		ChargeCategorySubType chargeCategorySubType2;
		if (chargeCategory.Type == ChargeCategoryType.Labor)
		{
			chargeCategorySubType = ChargeCategorySubType.LbrUser1;
			chargeCategorySubType2 = ChargeCategorySubType.MatBodySupplies;
		}
		else
		{
			chargeCategorySubType = ChargeCategorySubType.MiscUser1;
			chargeCategorySubType2 = ChargeCategorySubType.Max;
		}
		int index;
		for (index = (int)chargeCategorySubType; index < (int)chargeCategorySubType2 && rateStruct.FindChargeCategoryBySubType((ChargeCategorySubType)index) != null; index++)
		{
		}
		return Enumerable.Count(rateStruct.ChargeCategories, (ChargeCategory category) => (int)category.SubType < index);
	}
}
