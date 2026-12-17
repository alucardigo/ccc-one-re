using System.Linq;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Rules;

public static class TotalLossThresholdRulesExtensions
{
	public static TotalLossThreshold GetThreshold(this TotalLossThresholdRules totalLossThresholdRules, string vehicleMake)
	{
		if (string.IsNullOrEmpty(vehicleMake))
		{
			return new TotalLossThreshold();
		}
		Guard.RequireIsNotNull(totalLossThresholdRules, "totalLossThresholdRules");
		Guard.RequireIsNotNull(totalLossThresholdRules.DefaultThreshold, "totalLossThresholdRules.DefaultThreshold");
		return totalLossThresholdRules.TotalLossThresholdCollection.FirstOrDefault((TotalLossThreshold x) => x.Make == vehicleMake) ?? totalLossThresholdRules.DefaultThreshold;
	}
}
