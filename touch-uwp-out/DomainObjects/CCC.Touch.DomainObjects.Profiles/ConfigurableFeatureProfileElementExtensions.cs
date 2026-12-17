using CCC.Touch.DomainObjects.Estimating;

namespace CCC.Touch.DomainObjects.Profiles;

public static class ConfigurableFeatureProfileElementExtensions
{
	public static bool SafeIsForUnitType(this ConfigurableFeatureProfileElement element, UnitType unitType)
	{
		if (element != null)
		{
			switch (unitType)
			{
			case UnitType.RF:
				return element.UsedByRF;
			case UnitType.CO:
				return element.UsedByCO;
			case UnitType.IA:
				return element.UsedByIA;
			}
		}
		return false;
	}
}
