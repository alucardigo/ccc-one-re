namespace CCC.Touch.DomainObjects.Profiles;

public sealed class ConfigurableFeatureProfileElement
{
	public int FeatureId { get; set; }

	public string Data { get; set; }

	public bool UsedByRF { get; set; }

	public bool UsedByIA { get; set; }

	public bool UsedByCO { get; set; }
}
