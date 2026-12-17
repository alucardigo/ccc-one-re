using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class CustomerVisitAttachmentUploadRequest
{
	public long WorkfileId { get; set; }

	public long CustomerVisitId { get; set; }

	public byte? CaptureSourceType { get; set; }

	public List<CustomerVisitAttachment> Attachments { get; set; }

	public CustomerVisitAttachmentUploadRequest()
	{
		Attachments = new List<CustomerVisitAttachment>();
	}
}
