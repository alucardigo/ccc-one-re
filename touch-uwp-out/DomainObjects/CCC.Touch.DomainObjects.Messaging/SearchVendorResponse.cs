using System.Collections.Generic;
using CCC.Touch.DomainObjects.Vendor;

namespace CCC.Touch.DomainObjects.Messaging;

public sealed class SearchVendorResponse
{
	public List<VendorSearchResult> SearchResults { get; set; }

	public SearchVendorResponse()
	{
		SearchResults = new List<VendorSearchResult>();
	}
}
