using CCC.Touch.DomainObjects.RepairPlan;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class UpsertCustomerVisitRepairPlanRequest
{
	public long WorkfileId { get; set; }

	public CustomerVisitRepairPlan RepairPlan { get; set; }
}
