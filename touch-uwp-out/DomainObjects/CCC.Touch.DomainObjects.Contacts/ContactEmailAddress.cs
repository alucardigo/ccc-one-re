namespace CCC.Touch.DomainObjects.Contacts;

public class ContactEmailAddress
{
	public string EmailAddress { get; set; }

	public ContactEmailAddress()
	{
	}

	public ContactEmailAddress(string email)
	{
		EmailAddress = email;
	}
}
