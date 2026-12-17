using CCC.Touch.DomainObjects.Contacts;

namespace CCC.Touch.DomainObjects.Insurance;

public class InsuranceCompany
{
	public string CompanyName { get; set; }

	public string CompanyCode { get; set; }

	public ContactAddress Address { get; set; }

	public ContactPhoneCollection PhoneNumbers { get; set; }

	public string Slogan { get; set; }

	public string RoutingCompanyCode { get; set; }

	public InsuranceCompany()
	{
		PhoneNumbers = new ContactPhoneCollection();
		Address = new ContactAddress
		{
			Type = ContactAddressType.None
		};
	}

	public override bool Equals(object obj)
	{
		if (!(obj is InsuranceCompany insuranceCompany))
		{
			return false;
		}
		return CompanyCode == insuranceCompany.CompanyCode;
	}

	public override int GetHashCode()
	{
		return CompanyCode.GetHashCode();
	}
}
