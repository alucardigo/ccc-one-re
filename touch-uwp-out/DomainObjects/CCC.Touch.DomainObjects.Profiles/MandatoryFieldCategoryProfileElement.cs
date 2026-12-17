namespace CCC.Touch.DomainObjects.Profiles;

public sealed class MandatoryFieldCategoryProfileElement
{
	public string CategoryId { get; set; }

	public string DisplayName { get; set; }

	public MandatoryFieldProfileElementCollection MandatoryFields { get; set; }

	public MandatoryFieldCategoryProfileElement()
	{
		MandatoryFields = new MandatoryFieldProfileElementCollection();
	}
}
