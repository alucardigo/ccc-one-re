using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Rates.Extensions;

public static class ChargeCategoryExtensions
{
	public static bool IsTaxed(this ChargeCategory chargeCategory, TaxType taxType)
	{
		if (chargeCategory != null)
		{
			return taxType switch
			{
				TaxType.Sales => chargeCategory.ApplicableTax.Sales, 
				TaxType.County => chargeCategory.ApplicableTax.County, 
				TaxType.Municipal => chargeCategory.ApplicableTax.Municipal, 
				TaxType.Other1 => chargeCategory.ApplicableTax.Other1, 
				TaxType.Other2 => chargeCategory.ApplicableTax.Other2, 
				TaxType.TotalLoss => chargeCategory.ApplicableTax.TotalLoss, 
				_ => throw new CCCEnumSwitchException(taxType), 
			};
		}
		return false;
	}

	public static decimal GetRate(this ChargeCategory chargeCategory, EstimateType effectiveStage, EstimateType originalStage)
	{
		decimal num = 0m;
		return chargeCategory.RateHistory.GetRate(effectiveStage, originalStage)?.ActualRate ?? num;
	}

	public static decimal GetDiscount(this ChargeCategory chargeCategory, EstimateType effectiveStage, EstimateType originalStage)
	{
		decimal num = 0m;
		return chargeCategory.DiscountHistory.GetRate(effectiveStage, originalStage)?.ActualRate ?? num;
	}

	public static decimal GetDiscountSafe(this ChargeCategory chargeCategory, EstimateType effectiveStage, EstimateType originalStage)
	{
		decimal result = 0m;
		if (chargeCategory != null)
		{
			RateItem rate = chargeCategory.DiscountHistory.GetRate(effectiveStage, originalStage);
			if (rate != null)
			{
				return rate.ActualRate;
			}
		}
		return result;
	}

	public static decimal GetMarkup(this ChargeCategory chargeCategory, EstimateType effectiveStage, EstimateType originalStage)
	{
		decimal num = 0m;
		return chargeCategory.MarkupHistory.GetRate(effectiveStage, originalStage)?.ActualRate ?? num;
	}

	public static decimal GetMarkupSafe(this ChargeCategory chargeCategory, EstimateType effectiveStage, EstimateType originalStage)
	{
		decimal result = 0m;
		if (chargeCategory != null)
		{
			RateItem rate = chargeCategory.MarkupHistory.GetRate(effectiveStage, originalStage);
			if (rate != null)
			{
				return rate.ActualRate;
			}
		}
		return result;
	}

	public static void AssignTax(this ChargeCategory chargeCategory, TaxType taxType, bool isTaxable = true)
	{
		switch (taxType)
		{
		case TaxType.County:
			chargeCategory.ApplicableTax.County = isTaxable;
			break;
		case TaxType.Municipal:
			chargeCategory.ApplicableTax.Municipal = isTaxable;
			break;
		case TaxType.Other1:
			chargeCategory.ApplicableTax.Other1 = isTaxable;
			break;
		case TaxType.Other2:
			chargeCategory.ApplicableTax.Other2 = isTaxable;
			break;
		case TaxType.Sales:
			chargeCategory.ApplicableTax.Sales = isTaxable;
			break;
		case TaxType.TotalLoss:
			chargeCategory.ApplicableTax.TotalLoss = isTaxable;
			break;
		default:
			throw new CCCEnumSwitchException(taxType);
		}
	}

	public static void SetRate(this ChargeCategory chargeCategory, EstimateType effectiveStage, EstimateType originalStage, decimal rateAmount)
	{
		RateItem rateItem = chargeCategory.RateHistory.Upsert(originalStage, effectiveStage);
		Guard.RequireIsNotNull(rateItem, "RateItem");
		rateItem.ActualRate = rateAmount;
		rateItem.IsByPercentage = false;
	}

	public static void SetDiscount(this ChargeCategory chargeCategory, EstimateType effectiveStage, EstimateType originalStage, decimal rateAmount)
	{
		RateItem rateItem = chargeCategory.DiscountHistory.Upsert(originalStage, effectiveStage);
		Guard.RequireIsNotNull(rateItem, "RateItem");
		rateItem.ActualRate = rateAmount;
		rateItem.IsByPercentage = true;
	}

	public static void AssignTax(this ChargeCategory chargeCategory, ApplicableTax applicableTax)
	{
		chargeCategory.AssignTax(TaxType.Sales, applicableTax.Sales);
		chargeCategory.AssignTax(TaxType.TotalLoss, applicableTax.TotalLoss);
		chargeCategory.AssignTax(TaxType.County, applicableTax.County);
		chargeCategory.AssignTax(TaxType.Municipal, applicableTax.Municipal);
		chargeCategory.AssignTax(TaxType.Other1, applicableTax.Other1);
		chargeCategory.AssignTax(TaxType.Other2, applicableTax.Other2);
	}

	public static void CreateRpd(this ChargeCategory chargeCategory, EstimateType estimateStage)
	{
		RateItem rate = chargeCategory.RateHistory.GetRate(estimateStage, estimateStage);
		chargeCategory.RateHistory.Upsert(EstimateType.RelatedPriorDamage, EstimateType.RelatedPriorDamage).Copy(rate, EstimateType.RelatedPriorDamage, EstimateType.RelatedPriorDamage);
		rate = chargeCategory.MarkupHistory.GetRate(estimateStage, estimateStage);
		chargeCategory.MarkupHistory.Upsert(EstimateType.RelatedPriorDamage, EstimateType.RelatedPriorDamage).Copy(rate, EstimateType.RelatedPriorDamage, EstimateType.RelatedPriorDamage);
		rate = chargeCategory.DiscountHistory.GetRate(estimateStage, estimateStage);
		chargeCategory.DiscountHistory.Upsert(EstimateType.RelatedPriorDamage, EstimateType.RelatedPriorDamage).Copy(rate, EstimateType.RelatedPriorDamage, EstimateType.RelatedPriorDamage);
	}

	public static void CreateUpd(this ChargeCategory chargeCategory, EstimateType estimateStage)
	{
		RateItem rate = chargeCategory.RateHistory.GetRate(estimateStage, estimateStage);
		chargeCategory.RateHistory.Upsert(EstimateType.UnrelatedPriorDamage, EstimateType.UnrelatedPriorDamage).Copy(rate, EstimateType.UnrelatedPriorDamage, EstimateType.UnrelatedPriorDamage);
		rate = chargeCategory.MarkupHistory.GetRate(estimateStage, estimateStage);
		chargeCategory.MarkupHistory.Upsert(EstimateType.UnrelatedPriorDamage, EstimateType.UnrelatedPriorDamage).Copy(rate, EstimateType.UnrelatedPriorDamage, EstimateType.UnrelatedPriorDamage);
		rate = chargeCategory.DiscountHistory.GetRate(estimateStage, estimateStage);
		chargeCategory.DiscountHistory.Upsert(EstimateType.UnrelatedPriorDamage, EstimateType.UnrelatedPriorDamage).Copy(rate, EstimateType.UnrelatedPriorDamage, EstimateType.UnrelatedPriorDamage);
	}
}
