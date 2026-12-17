using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.PartsProcurement;

public enum ProcurementStatus : byte
{
	[Display(Name = "Pending")]
	Pending = 1,
	[Display(Name = "Confirmed")]
	Confirmed,
	[Display(Name = "Failed")]
	Failed
}
