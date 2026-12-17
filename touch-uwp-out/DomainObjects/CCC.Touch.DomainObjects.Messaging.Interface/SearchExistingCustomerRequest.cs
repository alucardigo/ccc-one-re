using CCC.Touch.DomainObjects.Contacts;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class SearchExistingCustomerRequest
{
	public int RepairFacilityId { get; set; }

	public CustomerSearchCriteria CustomerSearchCriteria { get; set; }
}
