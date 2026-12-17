using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Rates.Extensions;

public static class RateItemExtensions
{
	public static void Copy(this RateItem rateItem, RateItem sourceRateItem, EstimateType effectiveStage, EstimateType originalStage)
	{
		Guard.RequireIsNotNull(sourceRateItem, "sourceRateItem");
		Guard.RequireIsNotNull(rateItem, "rateItem");
		rateItem.ActualRate = sourceRateItem.ActualRate;
		rateItem.IsByPercentage = sourceRateItem.IsByPercentage;
		rateItem.Surcharge = sourceRateItem.Surcharge;
		rateItem.OriginalStage = (int)originalStage;
		rateItem.EffectiveStage = (int)effectiveStage;
		rateItem.Tiers.Clear();
		foreach (TaxTier tier in sourceRateItem.Tiers)
		{
			rateItem.Tiers.Add(new TaxTier
			{
				Bottom = tier.Bottom,
				Percent = tier.Percent,
				Surcharge = tier.Surcharge
			});
		}
	}
}
