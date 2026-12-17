using System.Linq;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.DomainObjects.Rules;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Estimating;

public static class EstimateExtensions
{
	public static bool AnySubletGlassLinesExist(this Estimate estimate)
	{
		return estimate.Lines.Any((IEstimateLine estimateLine) => estimateLine.LineData.IsSubletGlassLine);
	}

	public static bool IsEstimateStarted(this Estimate estimate)
	{
		if (estimate.EstimateState > EstimateState.PRELIMINARY || estimate.Lines.Count > 0)
		{
			return true;
		}
		return estimate.OtherCharges.Any((EstimateOtherCharge otherCharge) => otherCharge.Quantity > 0);
	}

	public static string GetShortDescription(this Estimate estimate)
	{
		Guard.RequireIsNotNull(estimate, "estimate");
		return EstimatingUtility.GetEstimateShortDescription(estimate.EstimateId);
	}

	public static void RulesUpdated(this Estimate estimate, EstimateRules estimateRules)
	{
		updateOtherChargeForNewRules(estimate, estimateRules);
	}

	private static void updateOtherChargeForNewRules(Estimate estimate, EstimateRules estimateRules)
	{
		if (estimate.OtherCharges.Count == 0)
		{
			return;
		}
		for (int num = estimate.OtherCharges.Count - 1; num >= 0; num--)
		{
			switch (estimate.OtherCharges[num].ChargeType)
			{
			case ChargeCategorySubType.MiscEpc:
				if (!estimateRules.TotalsRules.AddEpcCharges)
				{
					estimate.OtherCharges.RemoveAt(num);
				}
				break;
			case ChargeCategorySubType.MiscStorage:
				if (!estimateRules.TotalsRules.AddStorageCharges)
				{
					estimate.OtherCharges.RemoveAt(num);
				}
				break;
			case ChargeCategorySubType.MiscTowing:
				if (!estimateRules.TotalsRules.AddTowingCharges)
				{
					estimate.OtherCharges.RemoveAt(num);
				}
				break;
			}
		}
	}
}
