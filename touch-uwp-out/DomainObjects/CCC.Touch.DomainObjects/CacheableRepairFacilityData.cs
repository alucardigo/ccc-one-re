using System.Collections.Generic;
using CCC.Touch.DomainObjects.RepairFacility;
using CCC.Touch.DomainObjects.Vendor;
using CCC.Touch.DomainObjects.Worker;

namespace CCC.Touch.DomainObjects;

public sealed class CacheableRepairFacilityData
{
	public int RepairFacilityId { get; set; }

	public List<RepairFacilitySignatureTemplate> SignatureTemplates { get; set; }

	public List<ProcurementVendorData> Vendors { get; set; }

	public List<PreferredVendorEntry> PreferredVendorEntries { get; set; }

	public List<WorkerHeaderData> AssignableEmployees { get; set; }

	public CacheableRepairFacilityData()
	{
		SignatureTemplates = new List<RepairFacilitySignatureTemplate>();
		Vendors = new List<ProcurementVendorData>();
		PreferredVendorEntries = new List<PreferredVendorEntry>();
		AssignableEmployees = new List<WorkerHeaderData>();
	}
}
