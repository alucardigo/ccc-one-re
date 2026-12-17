using System.Collections.Generic;
using CCC.Touch.DomainObjects.Vendor;

namespace CCC.Touch.DomainObjects.Messaging;

public sealed class GetVendorsByRepairFacilityResponse
{
	public List<ProcurementVendorData> Vendors { get; set; }

	public List<PreferredVendorEntry> PreferredVendorEntries { get; set; }

	public GetVendorsByRepairFacilityResponse()
	{
		Vendors = new List<ProcurementVendorData>();
		PreferredVendorEntries = new List<PreferredVendorEntry>();
	}
}
