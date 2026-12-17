using System;
using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

[DataContract]
public sealed class AttachmentUploadRequestSync
{
	[DataMember(Name = "e")]
	public string Extension { get; set; }

	[DataMember(Name = "g")]
	public Guid Guid { get; set; }

	[DataMember(Name = "c")]
	public byte? CaptureSourceType { get; set; }

	[DataMember(Name = "ib")]
	public byte[] ImageBuffer { get; set; }

	[DataMember(Name = "tb")]
	public byte[] ThumbnailBuffer { get; set; }
}
