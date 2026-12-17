using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Profiles;

public enum CpmProfileType
{
	[Display(Description = "Insurance Company")]
	InsuranceCompany = 0,
	[Display(Description = "Claim Office")]
	ClaimOffice = 1,
	[Display(Description = "Repair Facility")]
	RepairFacility = 2,
	[Display(Description = "Inspection Facility")]
	InspectionFacility = 3,
	[Display(Description = "Salvage Yard")]
	Salvage = 4,
	[Display(Description = "Miscellaneous")]
	Misc = 5,
	[Display(Description = "Contract Customer")]
	Contract = 6,
	[Display(Description = "Independent Appraiser Office")]
	IAOffice = 7,
	[Display(Description = "Independent Appraiser Company")]
	IndependentAppraiserCompany = 8,
	[Display(Description = "Repairer")]
	MSORepairer = 9,
	[Display(Description = "IA Facility")]
	IAFacility = 19,
	[Display(Description = "IA Location/Office")]
	IALocationOrOffice = 99
}
