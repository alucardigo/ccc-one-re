using System.Collections.Generic;
using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.RepairFacility;
using CCC.Touch.DomainObjects.Workfile;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

[DataContract(Name = "gwr")]
public sealed class GetWorkfileWithRepairPlansResponse
{
	[DataMember(Name = "d")]
	public WorkfileDocument Document { get; set; }

	[DataMember(Name = "rp")]
	public List<RepairFacilityRepairPlan> RepairPlans { get; set; }
}
