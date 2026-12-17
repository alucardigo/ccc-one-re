using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Receipts;

public enum ReceiptSource
{
	[Display(Name = "Customer")]
	Customer = 1,
	[Display(Name = "Insurance")]
	Insurance
}
