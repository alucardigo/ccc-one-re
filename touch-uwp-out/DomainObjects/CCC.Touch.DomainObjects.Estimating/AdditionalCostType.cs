using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Estimating;

public enum AdditionalCostType
{
	[Display(Name = "Additional Cost")]
	OTAC = 1,
	[Display(Name = "Sublet")]
	OTSL,
	[Display(Name = "Storage")]
	OTST,
	[Display(Name = "Towing")]
	OTTW,
	[Display(Name = "Appearance Allowance")]
	OTAA,
	[Display(Name = "Hazardous Waste Disposal")]
	MAHW
}
