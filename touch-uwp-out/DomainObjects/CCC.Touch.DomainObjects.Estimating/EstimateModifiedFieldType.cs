using System;

namespace CCC.Touch.DomainObjects.Estimating;

[Flags]
public enum EstimateModifiedFieldType
{
	None = 0,
	Description = 1,
	PartPrice = 2,
	LaborHours = 4,
	PaintHours = 8,
	LaborCategory = 0x10,
	EstimateAllFields = Description | PartPrice | LaborHours | PaintHours | LaborCategory
}
