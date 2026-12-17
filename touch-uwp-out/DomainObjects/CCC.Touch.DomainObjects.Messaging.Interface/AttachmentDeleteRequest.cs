using System;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class AttachmentDeleteRequest
{
	public Guid AttachmentGuid { get; set; }
}
