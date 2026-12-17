using System;

namespace CCC.Touch.DomainObjects.Attachments;

public sealed class AttachmentData
{
	public Guid Guid { get; set; }

	public DateTime CreateDate { get; set; }

	public string RelativeAttachmentPath { get; set; }

	public string RelativeThumbnailPath { get; set; }
}
