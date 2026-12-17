using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.Infrastructure;

public static class InfrastructureMessageErrorCodeFactory
{
	public static string Create(string statusCode, string defaultMessage)
	{
		Guard.RequireIsNotNull(defaultMessage, "defaultMessage");
		if (string.IsNullOrWhiteSpace(statusCode))
		{
			return defaultMessage + "  (NONE)";
		}
		if (EnumUtility.TryResolveFromDisplayShortName<InfrastructureMessageErrorCode>(statusCode, out var result))
		{
			return result.GetDisplayDescription() + "  (" + statusCode + ")";
		}
		return defaultMessage + "  (" + statusCode + ")";
	}
}
