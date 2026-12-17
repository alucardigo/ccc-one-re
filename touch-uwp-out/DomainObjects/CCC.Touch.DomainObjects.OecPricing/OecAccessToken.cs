using System;

namespace CCC.Touch.DomainObjects.OecPricing;

public sealed class OecAccessToken
{
	public string TokenType { get; set; }

	public string AccessToken { get; set; }

	public DateTime ExpirationDateTime { get; set; }

	public string RefreshToken { get; set; }
}
