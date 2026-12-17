namespace CCC.Touch.DomainObjects.Profiles.Rates;

public class CpmProfileRateTier
{
	public int RateId { get; set; }

	public double? Bottom { get; set; }

	public double? Percent { get; set; }

	public double? Surcharge { get; set; }
}
