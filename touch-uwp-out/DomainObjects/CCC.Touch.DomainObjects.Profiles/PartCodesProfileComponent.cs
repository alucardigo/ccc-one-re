namespace CCC.Touch.DomainObjects.Profiles;

public sealed class PartCodesProfileComponent
{
	public PartCodeProfileElementCollection PartCodes { get; set; }

	public PartCodesProfileComponent()
	{
		PartCodes = new PartCodeProfileElementCollection();
	}
}
