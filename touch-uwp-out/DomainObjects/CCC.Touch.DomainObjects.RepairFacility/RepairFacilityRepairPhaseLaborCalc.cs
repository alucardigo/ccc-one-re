using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.RepairFacility;

[DataContract(Name = "plc")]
public sealed class RepairFacilityRepairPhaseLaborCalc
{
	[DataMember(Name = "i")]
	public int? RepairPhaseId { get; set; }

	[DataMember(Name = "a")]
	public int LaborAccountId { get; set; }

	[DataMember(Name = "p")]
	public decimal AllocationPercent { get; set; }
}
