namespace CCC.Touch.DomainObjects.Profiles.Rates;

public class CpmProfileRate
{
	public int RateId { get; set; }

	public int? OriginalStage { get; set; }

	public double? ActualRate { get; set; }

	public double? Surcharge { get; set; }

	public bool? IsByPercentage { get; set; }

	public int? EffectiveStage { get; set; }
}
