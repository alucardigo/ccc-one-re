using CCC.Touch.DomainObjects.Isv;

namespace CCC.Touch.DomainObjects;

public class RepairFacilityIsvAppData
{
	public int RepairFacilityIsvAppVersionID { get; set; }

	public IsvRepairFacilityAppVersionStatus IsvRepairFacilityAppVersionStatus { get; set; }

	public short IsvAppID { get; set; }

	public string IsvAppTitle { get; set; }

	public string IsvAppTypeName { get; set; }

	public string IsvCompanyDisplayName { get; set; }
}
