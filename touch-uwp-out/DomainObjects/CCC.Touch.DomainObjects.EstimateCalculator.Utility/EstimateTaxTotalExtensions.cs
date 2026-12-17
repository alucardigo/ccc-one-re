using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating.Totals;
using CCC.Touch.DomainObjects.Rates;

namespace CCC.Touch.DomainObjects.EstimateCalculator.Utility;

public static class EstimateTaxTotalExtensions
{
	public static void Calculate(this EstimateTaxTotal taxTotal, RateItem taxRate)
	{
		decimal surcharge = taxRate.Surcharge;
		SFixedDecimal sFixedDecimal = new SFixedDecimal(0L, 2);
		SFixedDecimal sFixedDecimal2 = SFixedDecimal.From(surcharge);
		SFixedDecimal sFixedDecimal3 = new SFixedDecimal(0L, 6);
		SFixedDecimal sFixedDecimal4 = new SFixedDecimal(1000000L, 4);
		SFixedDecimal sFixedDecimal5 = new SFixedDecimal("0.00");
		SFixedDecimal sFixedDecimal6 = SFixedDecimal.From(taxRate.ActualRate);
		sFixedDecimal3.AssignFrom(sFixedDecimal6 / sFixedDecimal4);
		foreach (TaxTier tier in taxRate.Tiers)
		{
			decimal bottom = tier.Bottom;
			if (tier.Bottom > taxTotal.TaxableAmount)
			{
				break;
			}
			SFixedDecimal sFixedDecimal7 = SFixedDecimal.From(bottom);
			sFixedDecimal5.AssignFrom(sFixedDecimal5 + (sFixedDecimal7 - sFixedDecimal) * sFixedDecimal3 + sFixedDecimal2);
			sFixedDecimal = sFixedDecimal7;
			sFixedDecimal6 = SFixedDecimal.From(tier.Percent);
			sFixedDecimal3.AssignFrom(sFixedDecimal6 / sFixedDecimal4);
			sFixedDecimal2 = SFixedDecimal.From(tier.Surcharge);
		}
		SFixedDecimal sFixedDecimal8 = SFixedDecimal.From(taxTotal.TaxableAmount);
		SFixedDecimal sFixedDecimal9 = SFixedDecimalFactory.CreateTwoZeroDecimal();
		if (sFixedDecimal8 != sFixedDecimal9)
		{
			sFixedDecimal5.AssignFrom(sFixedDecimal5 + (sFixedDecimal8 - sFixedDecimal) * sFixedDecimal3 + sFixedDecimal2);
		}
		taxTotal.Amount = SFixedDecimal.ToDecimal(sFixedDecimal5);
	}
}
