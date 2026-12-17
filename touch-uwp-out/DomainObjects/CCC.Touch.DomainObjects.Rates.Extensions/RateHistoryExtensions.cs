using System.Linq;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.Rates.Extensions;

public static class RateHistoryExtensions
{
	public static RateItem GetRate(this RateHistory rateHistory, EstimateType effectiveStage, EstimateType originalStage)
	{
		RateItem result = null;
		if (effectiveStage < originalStage)
		{
			return null;
		}
		switch (originalStage)
		{
		case EstimateType.UnrelatedPriorDamage:
			return rateHistory.UpdRate;
		case EstimateType.RelatedPriorDamage:
			return rateHistory.RpdRate;
		default:
			foreach (RateItem rate in rateHistory.Rates)
			{
				if (rate.EffectiveStage == (int)effectiveStage && rate.OriginalStage == (int)originalStage)
				{
					result = rate;
					break;
				}
				if (rate.EffectiveStage == rate.OriginalStage && rate.OriginalStage <= (int)originalStage)
				{
					result = rate;
				}
				else if (rate.OriginalStage == (int)originalStage && rate.EffectiveStage <= (int)effectiveStage)
				{
					result = rate;
				}
				else if (rate.OriginalStage >= (int)originalStage && rate.EffectiveStage >= (int)effectiveStage)
				{
					break;
				}
			}
			return result;
		}
	}

	public static RateItem Upsert(this RateHistory rateHistory, EstimateType originalStage, EstimateType effectiveStage)
	{
		bool rateItemCreated;
		return rateHistory.Upsert(originalStage, effectiveStage, out rateItemCreated);
	}

	public static RateItem Upsert(this RateHistory rateHistory, EstimateType originalStage, EstimateType effectiveStage, out bool rateItemCreated)
	{
		rateItemCreated = false;
		if (originalStage > effectiveStage)
		{
			return null;
		}
		if (originalStage == EstimateType.UnrelatedPriorDamage)
		{
			if (rateHistory.UpdRate == null || rateHistory.UpdRate.EffectiveStage == 0)
			{
				rateItemCreated = true;
				rateHistory.UpdRate = new UpdRateItem
				{
					IsByPercentage = false,
					OriginalStage = (int)originalStage,
					EffectiveStage = (int)effectiveStage
				};
			}
			return rateHistory.UpdRate;
		}
		if (originalStage == EstimateType.RelatedPriorDamage)
		{
			if (rateHistory.RpdRate == null || rateHistory.RpdRate.EffectiveStage == 0)
			{
				rateItemCreated = true;
				rateHistory.RpdRate = new RpdRateItem
				{
					IsByPercentage = false,
					OriginalStage = (int)originalStage,
					EffectiveStage = (int)effectiveStage
				};
			}
			return rateHistory.RpdRate;
		}
		RateItem rateItem = rateHistory.Rates.Find((RateItem r) => r.OriginalStage == (int)originalStage && r.EffectiveStage == (int)effectiveStage);
		if (rateItem == null)
		{
			rateItemCreated = true;
			rateItem = new RateItem
			{
				IsByPercentage = false,
				OriginalStage = (int)originalStage,
				EffectiveStage = (int)effectiveStage
			};
			rateHistory.Rates.Add(rateItem);
		}
		return rateItem;
	}

	public static void Remove(this RateHistory rateHistory, EstimateType effectiveStage)
	{
		rateHistory.Rates.Where((RateItem rateItem) => rateItem.EffectiveStage == (int)effectiveStage).ToArray().ForEach((RateItem x) =>
		{
			rateHistory.Rates.Remove(x);
		});
	}

	public static void SetRate(this RateHistory rateHistory, EstimateType effectiveStage, EstimateType originalStage, decimal rateAmount)
	{
		RateItem rateItem = rateHistory.Upsert(originalStage, effectiveStage);
		Guard.RequireIsNotNull(rateItem, "RateItem");
		rateItem.ActualRate = rateAmount;
		rateItem.IsByPercentage = false;
	}

	public static void CreateRpd(this RateHistory rateHistory, EstimateType estimateStage)
	{
		RateItem rate = rateHistory.GetRate(estimateStage, estimateStage);
		rateHistory.Upsert(EstimateType.RelatedPriorDamage, EstimateType.RelatedPriorDamage).Copy(rate, EstimateType.RelatedPriorDamage, EstimateType.RelatedPriorDamage);
	}

	public static void CreateUpd(this RateHistory rateHistory, EstimateType estimateStage)
	{
		RateItem rate = rateHistory.GetRate(estimateStage, estimateStage);
		rateHistory.Upsert(EstimateType.UnrelatedPriorDamage, EstimateType.UnrelatedPriorDamage).Copy(rate, EstimateType.UnrelatedPriorDamage, EstimateType.UnrelatedPriorDamage);
	}
}
