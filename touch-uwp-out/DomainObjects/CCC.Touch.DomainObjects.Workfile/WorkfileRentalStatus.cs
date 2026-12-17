using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Workfile;

public enum WorkfileRentalStatus
{
	[Display(Name = "In Use")]
	InUse = 1,
	[Display(Name = "Not In Use")]
	NotInUse,
	[Display(Name = "Unknown")]
	Unknown
}
