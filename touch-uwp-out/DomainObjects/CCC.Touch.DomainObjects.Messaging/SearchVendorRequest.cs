using CCC.Touch.DomainObjects.Vendor;

namespace CCC.Touch.DomainObjects.Messaging;

public sealed class SearchVendorRequest
{
	public VendorSearchCriteria SearchCriteria { get; set; }
}
