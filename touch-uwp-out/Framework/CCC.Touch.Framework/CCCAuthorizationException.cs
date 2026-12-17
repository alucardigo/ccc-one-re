using System;

namespace CCC.Touch.Framework;

public class CCCAuthorizationException : CCCException
{
	public CCCAuthorizationException()
		: base("Invalid session detected.")
	{
	}

	public CCCAuthorizationException(Exception ex)
		: base("Invalid session detected.", ex)
	{
	}

	public CCCAuthorizationException(int userId)
		: base("Invalid session for user: " + userId)
	{
	}

	public CCCAuthorizationException(int userId, Exception ex)
		: base("Invalid session for user: " + userId, ex)
	{
	}
}
