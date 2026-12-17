using System.ComponentModel.DataAnnotations;

namespace CCC.Core.DomainObjects;

public enum SopRegionSortColumn
{
	[Display(Description = "none")]
	None,
	[Display(Description = "name")]
	Name,
	[Display(Description = "type")]
	TypeId
}
