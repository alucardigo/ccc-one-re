using System;

namespace CCC.Touch.DomainObjects.Sip;

public sealed class SipAccessToken
{
	public string TokenType { get; set; }

	public string AccessToken { get; set; }

	public DateTime ExpirationDateTime { get; set; }

	public string RefreshToken { get; set; }
}
