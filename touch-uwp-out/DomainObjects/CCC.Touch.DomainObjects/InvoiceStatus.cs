using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects;

public enum InvoiceStatus
{
	[Display(Name = "Draft")]
	Draft = 1,
	[Display(Name = "Completed")]
	Completed,
	[Display(Name = "Voided")]
	Void
}
