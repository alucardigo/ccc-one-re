using System.Collections.Generic;
using CCC.Touch.DomainObjects.Contacts;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class SearchExistingCustomerResponse
{
	public List<Contact> SearchResults { get; set; }
}
