using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Vehicle;

public enum Drivability
{
	[Display(Name = "Excellent")]
	Unknown,
	[Display(Name = "Drivable")]
	Yes,
	[Display(Name = "Non-Drivable")]
	No
}
