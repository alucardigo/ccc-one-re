using CCC.Touch.DomainObjects.Attachments;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class CustomerVisitAttachment
{
	public WorkfileAttachment Attachment { get; set; }

	public AttachmentUploadRequestSync AttachmentRequest { get; set; }
}
