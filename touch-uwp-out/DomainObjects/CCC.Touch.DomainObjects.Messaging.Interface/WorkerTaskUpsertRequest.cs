using CCC.Touch.DomainObjects.WorkerTask;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class WorkerTaskUpsertRequest
{
	public WorkerTaskData WorkerTask { get; set; }

	public long RepairOrderId { get; set; }
}
