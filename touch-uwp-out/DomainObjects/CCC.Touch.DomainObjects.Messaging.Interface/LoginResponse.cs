using CCC.Touch.DomainObjects.Authentication;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class LoginResponse
{
	public AuthenticationResultCode ResultCode { get; set; }

	public AuthenticationEnrichment AuthenticationEnrichment { get; set; }

	public bool IsApplicationOutdated { get; set; }
}
