using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Workfile;

public enum WorkfileInsuranceReviewStatus : byte
{
	[Display(Name = "Insurance Review")]
	Review = 1,
	[Display(Name = "Insurance Accepted")]
	Accepted,
	[Display(Name = "Insurance Declined")]
	Declined,
	[Display(Name = "Estimate Locked")]
	Locked
}
