using CCC.Touch.DomainObjects.Contacts;
using CCC.Touch.DomainObjects.Insurance;

namespace CCC.Touch.DomainObjects;

public class RepairInformationRepairFacility
{
	public string Name { get; set; }

	public ContactAddress Address { get; set; }

	public ContactPhoneCollection PhoneList { get; set; }

	public ContactName Contact { get; set; }

	public string License { get; set; }

	public string SMSACode { get; set; }

	public string FederalID { get; set; }

	public string MailboxID { get; set; }

	public string StateEPA { get; set; }

	public string FederalEPA { get; set; }

	public WorkfileRules WorkfileRules { get; set; }

	public RepairInformationRepairFacility()
	{
		Address = new ContactAddress();
		PhoneList = new ContactPhoneCollection();
		Contact = new ContactName();
	}
}
