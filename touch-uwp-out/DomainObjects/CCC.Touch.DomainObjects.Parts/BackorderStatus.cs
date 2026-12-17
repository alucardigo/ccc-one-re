using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Parts;

public enum BackorderStatus
{
	[Display(Name = "Not Backordered")]
	NotBackordered = 1,
	[Display(Name = "Backordered")]
	Backordered,
	[Display(Name = "Previously Backordered")]
	PreviouslyBackordered
}
