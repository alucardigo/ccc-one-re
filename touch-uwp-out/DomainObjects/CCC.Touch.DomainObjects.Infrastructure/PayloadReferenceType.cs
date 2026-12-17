using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Infrastructure;

public enum PayloadReferenceType
{
	[Display(Name = "Advisor", ShortName = "EstimateReviewData")]
	Advisor,
	[Display(Name = "VIS", ShortName = "VIS")]
	Vis,
	[Display(Name = "Alternate Part Service", ShortName = "APS")]
	AlternatePartService,
	[Display(Name = "Vehicle Options Report", ShortName = "VER")]
	VehicleOptionsReport,
	[Display(Name = "User", ShortName = "User")]
	User,
	[Display(Name = "Salvage Assignment", ShortName = "SA")]
	SalvageAssignment,
	[Display(Name = "Salvage Dynamic Compare", ShortName = "SDC")]
	SalvageDynamicCompare,
	[Display(Name = "Profiles", ShortName = "Profile")]
	Profiles,
	[Display(Name = "RPS", ShortName = "RPS")]
	Rps,
	[Display(Name = "DigitalImage", ShortName = "DigitalImage")]
	DigitalImage,
	[Display(Name = "Events", ShortName = "Events", GroupName = "Events")]
	Events
}
