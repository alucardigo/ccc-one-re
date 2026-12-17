using CCC.Touch.DomainObjects.Contacts;

namespace CCC.Touch.DomainObjects.Insurance;

public class Office
{
	public string OfficeName { get; set; }

	public string ClaimOfficeID { get; set; }

	public string MailBoxID { get; set; }

	public string FederalID { get; set; }

	public string UnitID { get; set; }

	public ContactAddressCollection AddressList { get; set; }

	public ContactPhoneCollection PhoneList { get; set; }

	public WorkfileRules WorkfileRules { get; set; }

	public Office()
	{
		AddressList = new ContactAddressCollection();
		PhoneList = new ContactPhoneCollection();
	}
}
