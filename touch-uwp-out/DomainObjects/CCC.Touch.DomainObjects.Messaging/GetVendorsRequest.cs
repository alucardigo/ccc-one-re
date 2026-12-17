using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Messaging;

public sealed class GetVendorsRequest
{
	public int RepairFacilityId { get; set; }

	public List<long> VendorIds { get; set; }

	public GetVendorsRequest()
	{
		VendorIds = new List<long>();
	}
}
