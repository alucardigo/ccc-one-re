using System;

namespace CCC.Touch.DomainObjects.Vehicles.Attributes;

[AttributeUsage(AttributeTargets.All)]
public class PointOfImpactDescriptionAttribute : Attribute
{
	public string Name { get; private set; }

	public PointOfImpactDescriptionAttribute(string value)
	{
		Name = value;
	}
}
