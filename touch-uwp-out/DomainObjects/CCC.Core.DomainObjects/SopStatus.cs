using System.ComponentModel.DataAnnotations;

namespace CCC.Core.DomainObjects;

public enum SopStatus
{
	[Display(Description = "Draft")]
	Draft = 1,
	[Display(Description = "Inactive")]
	Inactive,
	[Display(Description = "Active")]
	Active
}
