using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.RepairFacility;

[DataContract(Name = "lfr")]
public sealed class RepairFacilityRepairPhaseLaborFlagRule
{
	[DataMember(Name = "i")]
	public int? RepairPhaseId { get; set; }

	[DataMember(Name = "a")]
	public int LaborAccountId { get; set; }

	[DataMember(Name = "p")]
	public decimal PayPercent { get; set; }
}
