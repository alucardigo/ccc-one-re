using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.Authentication;

public static class AuthenticationResultCodeMessageFactory
{
	public static string Create(AuthenticationResultCode authenticationResultCode)
	{
		return authenticationResultCode.GetDisplayDescription() + "  (" + (int)authenticationResultCode + ")";
	}
}
