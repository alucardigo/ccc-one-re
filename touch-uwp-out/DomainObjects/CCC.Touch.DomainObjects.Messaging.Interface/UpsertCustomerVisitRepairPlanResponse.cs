using CCC.Touch.DomainObjects.ProdSchedule;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class UpsertCustomerVisitRepairPlanResponse
{
	public WorkFileRepairTimeline WorkfileRepairTimeline { get; set; }

	public string ResultCode { get; set; }

	public string ResultMessage { get; set; }
}
