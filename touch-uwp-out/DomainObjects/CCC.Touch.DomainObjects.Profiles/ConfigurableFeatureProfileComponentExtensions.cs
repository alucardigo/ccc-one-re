using System.Linq;

namespace CCC.Touch.DomainObjects.Profiles;

public static class ConfigurableFeatureProfileComponentExtensions
{
	public static ConfigurableFeatureProfileElement SafeGetConfigurableFeature(this ConfigurableFeatureProfileComponent component, ConfigurableFeatureId featureId)
	{
		if (component == null)
		{
			return null;
		}
		if (!component.ConfigurableFeatures.Exists((ConfigurableFeatureProfileElement f) => f.FeatureId == (int)featureId))
		{
			return null;
		}
		return component.ConfigurableFeatures.Single((ConfigurableFeatureProfileElement f) => f.FeatureId == (int)featureId);
	}
}
