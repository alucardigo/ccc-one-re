namespace CCC.Touch.DomainObjects.Profiles;

public sealed class PredefinedEventProfileElement
{
	public string Code { get; set; }

	public string Description { get; set; }

	public short Sequence { get; set; }

	public bool Routable { get; set; }

	public bool MandatoryForCompany { get; set; }

	public bool MandatoryForLocation { get; set; }

	public bool CanOverride { get; set; }

	public bool Overridden { get; set; }
}
