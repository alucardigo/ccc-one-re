using System.Collections.Generic;
using CCC.Touch.DomainObjects.RepairPlan;

namespace CCC.Touch.DomainObjects;

public sealed class CacheableRepairerData
{
	public List<RepairPlanPhase> RepairPlanPhases { get; set; }

	public CacheableRepairerData()
	{
		RepairPlanPhases = new List<RepairPlanPhase>();
	}
}
