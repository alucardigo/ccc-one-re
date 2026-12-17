namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class GetWorkfileWithRepairPlansRequest
{
	public int? RepairFacilityId { get; set; }

	public long WorkfileId { get; set; }
}
