using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Contacts;

public class ContactPhoneCollection : List<ContactPhone>
{
	public ContactPhoneCollection()
	{
	}

	public ContactPhoneCollection(IEnumerable<ContactPhone> collection)
		: base(collection)
	{
	}
}
