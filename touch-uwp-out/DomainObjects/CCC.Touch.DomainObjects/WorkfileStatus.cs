using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects;

public enum WorkfileStatus
{
	[Display(Name = "Open")]
	Open = 1,
	[Display(Name = "Closed")]
	Closed,
	[Display(Name = "Auto Closed")]
	AutoClosed
}
