using CCC.Touch.DomainObjects.Rules;

namespace CCC.Touch.DomainObjects;

public static class TotalLossThresholdExtensions
{
	public static decimal GetThresholdPercentage(this TotalLossThreshold totalLossThreshold, short vehicleYear)
	{
		if (vehicleYear > totalLossThreshold.OlderThenYear)
		{
			return (decimal)totalLossThreshold.StandardPercentage / 100.00m;
		}
		return (decimal)totalLossThreshold.OlderPercentage / 100.00m;
	}
}
