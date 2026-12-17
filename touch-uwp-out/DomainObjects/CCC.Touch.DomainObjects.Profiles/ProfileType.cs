using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Profiles;

public enum ProfileType
{
	[Display(Description = "Insurance Company")]
	InsuranceCompany,
	[Display(Description = "Claim Office")]
	ClaimOffice,
	[Display(Description = "Repair Facility")]
	RepairFacility,
	[Display(Description = "Inspection Facility")]
	InspectionFacility,
	[Display(Description = "Salvage Yard")]
	Salvage,
	[Display(Description = "Miscellaneous")]
	Misc,
	[Display(Description = "Contract Customer")]
	Contract,
	[Display(Description = "Independent Appraiser Office")]
	IAOffice,
	[Display(Description = "Independent Appraiser Company")]
	IndependentAppraiserCompany,
	[Display(Description = "Repairer")]
	MSORepairer
}
