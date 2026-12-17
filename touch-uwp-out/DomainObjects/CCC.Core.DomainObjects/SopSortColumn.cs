using System.ComponentModel.DataAnnotations;

namespace CCC.Core.DomainObjects;

public enum SopSortColumn : byte
{
	[Display(Description = "none")]
	None,
	[Display(Description = "version")]
	Version,
	[Display(Description = "status")]
	SopStatusId,
	[Display(Description = "published")]
	PublishedDateTime
}
