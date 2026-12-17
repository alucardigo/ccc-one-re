using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Estimating.Totals;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Rates.Extensions;

public static class TaxExtensions
{
	public static void SetRate(this Tax tax, EstimateType effectiveStage, EstimateType originalStage, decimal rateAmount)
	{
		RateItem rateItem = upsert(tax, originalStage, effectiveStage);
		Guard.RequireIsNotNull(rateItem, "RateItem");
		rateItem.ActualRate = rateAmount;
		rateItem.IsByPercentage = true;
	}

	public static void SetSurcharge(this Tax tax, EstimateType effectiveStage, EstimateType originalStage, decimal surchargeAmount)
	{
		RateItem rateItem = upsert(tax, originalStage, effectiveStage);
		Guard.RequireIsNotNull(rateItem, "RateItem");
		rateItem.Surcharge = surchargeAmount;
		rateItem.IsByPercentage = true;
	}

	public static TaxTier UpsertTier(this Tax tax, EstimateType effectiveStage, EstimateType originalStage, TaxTier taxTier)
	{
		Guard.RequireIsNotNull(tax, "tax");
		Guard.RequireIsNotNull(taxTier, "taxTier");
		RateItem rateItem = upsert(tax, originalStage, effectiveStage);
		TaxTier taxTier2 = rateItem.Tiers.Find((TaxTier x) => x.Bottom == taxTier.Bottom);
		if (taxTier2 == null)
		{
			rateItem.Tiers.Add(taxTier);
			tax.IsTaxTiered = rateItem.Tiers.Count > 0;
			return taxTier;
		}
		taxTier2.Bottom = taxTier.Bottom;
		taxTier2.Percent = taxTier.Percent;
		taxTier2.Surcharge = taxTier.Surcharge;
		return taxTier2;
	}

	public static void EditTier(this Tax tax, EstimateType effectiveStage, EstimateType originalStage, TaxTier taxTier, int rowIndex)
	{
		Guard.RequireIsNotNull(tax, "tax");
		Guard.RequireIsNotNull(taxTier, "taxTier");
		RateItem rateItem = upsert(tax, originalStage, effectiveStage);
		Guard.Require(rateItem.Tiers.Count > rowIndex, "Invalid tax tier row");
		TaxTier taxTier2 = rateItem.Tiers[rowIndex];
		taxTier2.Bottom = taxTier.Bottom;
		taxTier2.Percent = taxTier.Percent;
		taxTier2.Surcharge = taxTier.Surcharge;
	}

	public static void RemoveTier(this Tax tax, EstimateType effectiveStage, EstimateType originalStage, decimal bottom)
	{
		Guard.RequireIsNotNull(tax, "tax");
		RateItem rateItem = upsert(tax, originalStage, effectiveStage);
		TaxTier taxTier = rateItem.Tiers.Find((TaxTier x) => x.Bottom == bottom);
		if (taxTier != null)
		{
			rateItem.Tiers.Remove(taxTier);
			tax.IsTaxTiered = rateItem.Tiers.Count > 0;
		}
	}

	public static EstimateTaxTierTotal GetTierTotals(this Tax tax, decimal totalAmount, EstimateType estimateType, int tierNumber)
	{
		if (tierNumber < 1)
		{
			return new EstimateTaxTierTotal();
		}
		SFixedDecimal sFixedDecimal = SFixedDecimalFactory.CreateNullStateDecimal();
		SFixedDecimal sFixedDecimal2 = SFixedDecimalFactory.CreateSixZeroDecimal();
		SFixedDecimal sFixedDecimal3 = SFixedDecimalFactory.CreateNullStateDecimal();
		SFixedDecimal sFixedDecimal4 = SFixedDecimalFactory.CreateNullStateDecimal();
		SFixedDecimal sFixedDecimal5 = SFixedDecimalFactory.CreateNullStateDecimal();
		SFixedDecimal sFixedDecimal6 = SFixedDecimalFactory.CreateTwoZeroDecimal();
		SFixedDecimal sFixedDecimal7 = SFixedDecimalFactory.CreateTwoZeroDecimal();
		sFixedDecimal7 = SFixedDecimal.From(totalAmount);
		sFixedDecimal6.AssignFrom(sFixedDecimal7);
		RateItem rate = tax.TaxRateHistory.GetRate(estimateType, estimateType);
		TaxTierCollection tiers = rate.Tiers;
		int count = tiers.Count;
		if (tierNumber > count + 1)
		{
			return new EstimateTaxTierTotal();
		}
		SFixedDecimal sFixedDecimal8 = SFixedDecimalFactory.CreateTwoZeroDecimal();
		SFixedDecimal sFixedDecimal9 = SFixedDecimalFactory.CreateTwoZeroDecimal();
		if (tierNumber == 1)
		{
			decimal actualRate = rate.ActualRate;
			SFixedDecimal sFixedDecimal10 = SFixedDecimalFactory.CreateSixZeroDecimal();
			sFixedDecimal10 = SFixedDecimal.From(actualRate);
			sFixedDecimal2.AssignFrom(sFixedDecimal10);
			decimal surcharge = rate.Surcharge;
			SFixedDecimal sFixedDecimal11 = SFixedDecimalFactory.CreateTwoZeroDecimal();
			sFixedDecimal11 = SFixedDecimal.From(surcharge);
			sFixedDecimal3.AssignFrom(sFixedDecimal11);
		}
		else
		{
			int num = tierNumber - 2;
			if (tiers.Count <= num)
			{
				return new EstimateTaxTierTotal();
			}
			TaxTier taxTier = tiers[num];
			decimal bottom = taxTier.Bottom;
			SFixedDecimal sFixedDecimal12 = SFixedDecimalFactory.CreateTwoZeroDecimal();
			sFixedDecimal12 = SFixedDecimal.From(bottom);
			sFixedDecimal8.AssignFrom(sFixedDecimal12);
			if (sFixedDecimal8 >= sFixedDecimal6)
			{
				return new EstimateTaxTierTotal();
			}
			sFixedDecimal5.AssignFrom(sFixedDecimal8);
			decimal percent = taxTier.Percent;
			SFixedDecimal sFixedDecimal13 = SFixedDecimalFactory.CreateSixZeroDecimal();
			sFixedDecimal13 = SFixedDecimal.From(percent);
			sFixedDecimal2.AssignFrom(sFixedDecimal13);
			decimal surcharge2 = taxTier.Surcharge;
			SFixedDecimal sFixedDecimal14 = SFixedDecimalFactory.CreateTwoZeroDecimal();
			sFixedDecimal14 = SFixedDecimal.From(surcharge2);
			sFixedDecimal3.AssignFrom(sFixedDecimal14);
		}
		if (tierNumber == count + 1)
		{
			sFixedDecimal9.AssignFrom(sFixedDecimal6);
		}
		else
		{
			int num2 = tierNumber - 1;
			if (tiers.Count <= num2)
			{
				return new EstimateTaxTierTotal();
			}
			decimal bottom2 = tiers[num2].Bottom;
			SFixedDecimal sFixedDecimal15 = SFixedDecimalFactory.CreateTwoZeroDecimal();
			sFixedDecimal15 = SFixedDecimal.From(bottom2);
			sFixedDecimal9.AssignFrom(sFixedDecimal15);
			if (sFixedDecimal9 > sFixedDecimal6)
			{
				sFixedDecimal9.AssignFrom(sFixedDecimal6);
			}
		}
		sFixedDecimal.AssignFrom(sFixedDecimal9 - sFixedDecimal8);
		SFixedDecimal sFixedDecimal16 = SFixedDecimalFactory.CreateThousandForSixDecimal();
		sFixedDecimal2.AssignFrom(sFixedDecimal2 / sFixedDecimal16);
		sFixedDecimal4 = SFixedDecimalFactory.CreateTwoZeroDecimal();
		sFixedDecimal4.AssignFrom(sFixedDecimal * sFixedDecimal2 + sFixedDecimal3);
		return new EstimateTaxTierTotal
		{
			Rate = SFixedDecimal.ToDecimal(sFixedDecimal2),
			Surcharge = SFixedDecimal.ToDecimal(sFixedDecimal3),
			Amount = SFixedDecimal.ToDecimal(sFixedDecimal4),
			Bottom = SFixedDecimal.ToDecimal(sFixedDecimal5),
			TaxableAmount = SFixedDecimal.ToDecimal(sFixedDecimal)
		};
	}

	private static RateItem upsert(Tax tax, EstimateType originalStage, EstimateType effectiveStage)
	{
		RateItem rateItem = tax.TaxRateHistory.Upsert(originalStage, effectiveStage, out var rateItemCreated);
		if (rateItemCreated)
		{
			EstimateType effectiveStage2 = ((effectiveStage <= EstimateType.E01) ? EstimateType.NoEstimate : (effectiveStage - 1));
			EstimateType originalStage2 = ((originalStage <= EstimateType.E01) ? EstimateType.NoEstimate : (originalStage - 1));
			RateItem rate = tax.TaxRateHistory.GetRate(effectiveStage2, originalStage2);
			rateItem.ActualRate = rate.ActualRate;
			rateItem.IsByPercentage = rate.IsByPercentage;
			rateItem.Surcharge = rate.Surcharge;
			foreach (TaxTier tier in rate.Tiers)
			{
				rateItem.Tiers.Add(new TaxTier
				{
					Bottom = tier.Bottom,
					Percent = tier.Percent,
					Surcharge = tier.Surcharge
				});
			}
		}
		return rateItem;
	}
}
