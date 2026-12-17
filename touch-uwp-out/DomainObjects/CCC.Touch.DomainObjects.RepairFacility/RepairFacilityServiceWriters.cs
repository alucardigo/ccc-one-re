using System.Collections.Generic;
using CCC.Touch.DomainObjects.Worker;

namespace CCC.Touch.DomainObjects.RepairFacility;

public sealed class RepairFacilityServiceWriters
{
	public int RepairFacilityId { get; set; }

	public List<WorkerSimple> ServiceWriters { get; set; }

	public RepairFacilityServiceWriters()
	{
		ServiceWriters = new List<WorkerSimple>();
	}
}
