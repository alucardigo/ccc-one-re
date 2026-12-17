using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Rules;

public enum CalculateClearCoatMaterial
{
	[Display(Name = "Actual Hours")]
	ActualHours,
	[Display(Name = "Maximum Hours")]
	MaxHours
}
