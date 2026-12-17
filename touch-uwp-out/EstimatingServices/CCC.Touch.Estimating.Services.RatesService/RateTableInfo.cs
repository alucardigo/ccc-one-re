using CCC.Touch.DomainObjects.Rates;

namespace CCC.Touch.Estimating.Services.RatesService;

public class RateTableInfo
{
	public string CurrentRateTableCode { get; set; }

	public string DefaultRateTableCode { get; set; }

	public string DisplayName { get; set; }

	public RateSourceType RateSourceType { get; set; }

	public RateStructCollection RateTables { get; set; }

	public RateTableInfo(string displayName, RateStructCollection rateStructCollection)
	{
		DisplayName = displayName;
		RateTables = rateStructCollection;
	}
}
