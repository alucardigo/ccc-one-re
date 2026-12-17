using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Contacts;

public class ContactEmailAddressCollection : List<ContactEmailAddress>
{
	public ContactEmailAddressCollection()
	{
	}

	public ContactEmailAddressCollection(IEnumerable<ContactEmailAddress> collection)
		: base(collection)
	{
	}
}
