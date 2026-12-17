using CCC.Touch.DomainObjects.Contacts;

namespace CCC.Touch.DomainObjects.Estimating.Towing;

public sealed class TowProvider
{
	public string CompanyType { get; set; }

	public string CompanyName { get; set; }

	public ContactAddressCollection Addresses { get; set; }

	public ContactPhoneCollection PhoneNumbers { get; set; }

	public TowProvider()
	{
		CompanyType = "0";
		Addresses = new ContactAddressCollection();
		PhoneNumbers = new ContactPhoneCollection();
	}
}
