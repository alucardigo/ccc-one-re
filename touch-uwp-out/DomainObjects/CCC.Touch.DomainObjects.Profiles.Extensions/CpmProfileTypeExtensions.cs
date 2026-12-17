using System;
using CCC.Touch.Framework.Diagnostics.Tracing;

namespace CCC.Touch.DomainObjects.Profiles.Extensions;

public static class CpmProfileTypeExtensions
{
	public static ProfileType? ToLegacyProfileType(this CpmProfileType? cpmProfileType)
	{
		try
		{
			if (!cpmProfileType.HasValue)
			{
				return null;
			}
			return (ProfileType)cpmProfileType.Value;
		}
		catch (Exception ex)
		{
			Tracer.Error("Cannot cast CpmProfileType to ProfileType", ex);
		}
		return null;
	}
}
