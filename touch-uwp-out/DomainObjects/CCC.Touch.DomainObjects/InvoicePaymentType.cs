using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects;

public enum InvoicePaymentType
{
	[Display(Description = "On Account")]
	OnAccount = 1,
	[Display(Description = "C.O.D.")]
	COD,
	[Display(Description = "Credit Card")]
	CreditCard
}
