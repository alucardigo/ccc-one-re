using System;

namespace CCC.Touch.DomainObjects.Messaging;

public sealed class RequestAuthorizationData
{
	public int CompanyId { get; set; }

	public int UserId { get; set; }

	public Guid SessionKey { get; set; }
}
