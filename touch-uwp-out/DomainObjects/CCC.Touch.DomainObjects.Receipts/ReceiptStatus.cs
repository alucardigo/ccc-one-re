using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Receipts;

public enum ReceiptStatus
{
	[Display(Name = "Complete")]
	Complete = 1,
	[Display(Name = "Voided")]
	Void
}
