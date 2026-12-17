namespace CCC.Touch.DomainObjects.Profiles.Rates;

public class CpmProfileRateStruct
{
	public int RateStructId { get; set; }

	public int RateComponentRevisionId { get; set; }

	public string Type { get; set; }

	public string Code { get; set; }

	public string Description { get; set; }

	public bool? IsTaxTiered { get; set; }

	public bool IsDefault { get; set; }
}
