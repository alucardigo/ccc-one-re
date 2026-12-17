namespace CCC.Touch.DomainObjects.Profiles;

public sealed class MandatoryFieldProfileElement
{
	public bool RequiredByRF { get; set; }

	public bool RequiredByCO { get; set; }

	public bool RequiredByIA { get; set; }

	public string FieldId { get; set; }
}
