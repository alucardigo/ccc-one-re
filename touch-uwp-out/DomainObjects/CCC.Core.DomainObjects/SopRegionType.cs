using System.ComponentModel.DataAnnotations;

namespace CCC.Core.DomainObjects;

public enum SopRegionType
{
	[Display(Description = "Shop")]
	Shop = 1,
	[Display(Description = "State")]
	State
}
