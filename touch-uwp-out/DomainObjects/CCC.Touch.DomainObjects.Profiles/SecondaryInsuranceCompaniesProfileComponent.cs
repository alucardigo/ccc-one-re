namespace CCC.Touch.DomainObjects.Profiles;

public sealed class SecondaryInsuranceCompaniesProfileComponent
{
	public SecondaryInsuranceCompanyProfileElementCollection SecondaryCompanies { get; set; }

	public SecondaryInsuranceCompaniesProfileComponent()
	{
		SecondaryCompanies = new SecondaryInsuranceCompanyProfileElementCollection();
	}
}
