using System.Collections.Generic;
using CCC.Touch.DomainObjects.Vendor;

namespace CCC.Touch.DomainObjects.Messaging;

public sealed class GetVendorsResponse
{
	public List<VendorData> Vendors { get; set; }

	public GetVendorsResponse()
	{
		Vendors = new List<VendorData>();
	}
}
