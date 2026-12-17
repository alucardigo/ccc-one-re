using CCC.Touch.DomainObjects.Contacts;

namespace CCC.Touch.DomainObjects.Workfile;

public class InspectionFacility
{
	public string Name { get; set; }

	public ContactAddress Address { get; set; }

	public ContactPhoneCollection PhoneList { get; set; }

	public InspectionFacility()
	{
		Address = new ContactAddress();
		PhoneList = new ContactPhoneCollection();
	}
}
