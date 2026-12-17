namespace CCC.Touch.DomainObjects.Authentication;

public class AuthenticationRequest
{
	public string Username { get; private set; }

	public string Password { get; private set; }

	public string ClientVersion { get; private set; }

	public AuthenticationRequest(string username, string password, string clientVersion)
	{
		Username = username;
		Password = password;
		ClientVersion = clientVersion;
	}
}
