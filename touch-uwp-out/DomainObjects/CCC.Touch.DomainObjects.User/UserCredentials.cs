using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.User;

public sealed class UserCredentials
{
	public string Username { get; private set; }

	public string Password { get; private set; }

	public UserCredentials(string username, string password)
	{
		Guard.AssertIsValidString("username", username);
		Username = username;
		Guard.AssertIsValidString("password", password);
		Password = password;
	}
}
