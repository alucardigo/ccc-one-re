using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Profiles;

[DataContract(Name = "OAuthToken")]
public class RFOAuthToken
{
	[DataMember(Name = "token_type")]
	public string TokenType { get; set; }

	[DataMember(Name = "access_token")]
	public string AccessToken { get; set; }

	[DataMember(Name = "expires_in")]
	public int ExpiresIn { get; set; }
}
