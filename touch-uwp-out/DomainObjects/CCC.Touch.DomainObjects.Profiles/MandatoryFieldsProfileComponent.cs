namespace CCC.Touch.DomainObjects.Profiles;

public class MandatoryFieldsProfileComponent
{
	public MandatoryFieldCategoryProfileElementCollection MandatoryFieldCategories { get; set; }

	public MandatoryFieldsProfileComponent()
	{
		MandatoryFieldCategories = new MandatoryFieldCategoryProfileElementCollection();
	}
}
