using CCC.Touch.DomainObjects.Worker;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class GetWorkerResponse
{
	public WorkerData WorkerData { get; set; }
}
