using System.Collections.Generic;
using CCC.Touch.DomainObjects.ProdSchedule;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class GetProductionScheduleResponse
{
	public List<WorkFileRepairTimeline> RepairTimelines { get; set; }
}
