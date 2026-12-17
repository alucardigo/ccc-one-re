using System.Collections.Generic;
using CCC.Touch.DomainObjects.RepairFacility;

namespace CCC.Touch.DomainObjects;

public sealed class GetProfileUpdateTimeResponse
{
	public List<RepairFacilityProfileUpdate> ProfileUpdates { get; set; }

	public GetProfileUpdateTimeResponse()
	{
		ProfileUpdates = new List<RepairFacilityProfileUpdate>();
	}
}
