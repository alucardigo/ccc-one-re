using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.VehicleOptions;

public enum VehicleOptionType
{
	[Display(Name = "Available", ShortName = "A")]
	Available,
	[Display(Name = "Standard", ShortName = "S")]
	Standard,
	[Display(Name = "Predominant", ShortName = "P")]
	Predominant,
	[Display(Name = "Unknown", ShortName = "U")]
	Unknown
}
