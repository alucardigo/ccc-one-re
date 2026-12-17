using System;

namespace CCC.Touch.DomainObjects.RepairFacility;

public sealed class RepairFacilityProfileUpdate
{
	public int RepairFacilityId { get; set; }

	public DateTime LastUpdatedDateTime { get; set; }
}
