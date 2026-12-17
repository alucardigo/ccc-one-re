using System;
using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class AttachmentUploadRequest
{
	public string Extension { get; set; }

	public Guid Guid { get; set; }

	public long? SecurityKey { get; set; }

	public byte? CaptureSourceType { get; set; }

	[IgnoreDataMember]
	public byte[] ImageBuffer { get; set; }
}
