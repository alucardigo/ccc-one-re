using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Vehicle;

public enum Condition
{
	[Display(Name = "Excellent")]
	Excellent = 1,
	[Display(Name = "Good")]
	Good = 2,
	[Display(Name = "Fair")]
	Fair = 3,
	[Display(Name = "Poor")]
	Poor = 4,
	[Display(Name = "Unknown")]
	Unknown = 0
}
