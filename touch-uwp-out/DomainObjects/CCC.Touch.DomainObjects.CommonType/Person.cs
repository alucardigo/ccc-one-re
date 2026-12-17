using CCC.Touch.DomainObjects.Contacts;

namespace CCC.Touch.DomainObjects.CommonType;

public class Person
{
	public ContactAddressCollection Addresses { get; set; }

	public ContactEmailAddressCollection EmailAddresses { get; set; }

	public ContactName ContactName { get; set; }

	public ContactPhoneCollection PhoneNumbers { get; set; }

	public Person()
	{
		Addresses = new ContactAddressCollection();
		EmailAddresses = new ContactEmailAddressCollection();
		PhoneNumbers = new ContactPhoneCollection();
		ContactName = new ContactName();
	}
}
