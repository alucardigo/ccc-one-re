using System;

namespace CCC.Touch.DomainObjects.RepairMethods;

[AttributeUsage(AttributeTargets.Field, AllowMultiple = false)]
public class RepairMethodContentSectionAttribute : Attribute
{
	public RepairMethodContentSection Section { get; set; }

	public RepairMethodContentSectionAttribute(RepairMethodContentSection section)
	{
		Section = section;
	}
}
