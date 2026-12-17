using CCC.Touch.DomainObjects.Worker;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class UpdateWorkerRequest
{
	public WorkerData WorkerData { get; set; }

	public AttachmentUploadRequestSync AttachmentRequest { get; set; }
}
