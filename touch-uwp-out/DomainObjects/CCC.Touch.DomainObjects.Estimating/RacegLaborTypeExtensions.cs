using CCC.Touch.Framework;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.Estimating;

public static class RacegLaborTypeExtensions
{
	public static RacegLaborType FromChar(this char racegLaborType)
	{
		if (EnumUtility.TryGetFromValue((int)racegLaborType, out RacegLaborType result))
		{
			return result;
		}
		if (racegLaborType == 'P' || racegLaborType == 'X')
		{
			return RacegLaborType.Body;
		}
		throw new CCCEnumSwitchException($"{racegLaborType}");
	}
}
