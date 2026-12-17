using CCC.Touch.DomainObjects.Contacts;

namespace CCC.Touch.DomainObjects.Profiles;

public sealed class ProfileOfficeInformationComponent
{
	public ProfileType Type { get; set; }

	public ContactAddress Address { get; set; }

	public ContactPhoneCollection Phones { get; set; }

	public string Email { get; set; }

	public string WebSite { get; set; }

	public string ID { get; set; }

	public string VantiveCode { get; set; }

	public string Name { get; set; }

	public string CompanyId { get; set; }

	public string FederalId { get; set; }

	public string UnitCode { get; set; }

	public string Contact { get; set; }

	public string Message { get; set; }

	public bool IsAffiliate { get; set; }

	public string CCCMailboxId { get; set; }

	public ProfileOfficeInformationComponent()
	{
		Address = new ContactAddress();
		Phones = new ContactPhoneCollection();
	}
}
