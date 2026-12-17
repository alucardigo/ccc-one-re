namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class WorkerTaskUpsertResponse
{
	public long? WorkerTaskId { get; set; }

	public long? CustomerVisitId { get; set; }

	public string UpsertResultCode { get; set; }

	public string UpsertResultMessage { get; set; }
}
