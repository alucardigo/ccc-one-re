using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Isv;

public enum IsvRepairFacilityAppVersionStatus : byte
{
	[Display(Description = "Pending")]
	Pending = 1,
	[Display(Description = "Approved")]
	Approved,
	[Display(Description = "Rejected")]
	Rejected,
	[Display(Description = "Opt Out")]
	OptOut
}
