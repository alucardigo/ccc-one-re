using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.OecPricing;

[DataContract]
public sealed class OecAccessTokenResponse
{
	[DataMember(Name = "access_token")]
	public string AccessToken { get; set; }

	[DataMember(Name = "token_type")]
	public string TokenType { get; set; }

	[DataMember(Name = "expires_in")]
	public int ExpirationSeconds { get; set; }

	[DataMember(Name = "refresh_token")]
	public string RefreshToken { get; set; }
}
