using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.CreditMemo;

public enum CreditMemoStatus
{
	[Display(Name = "Pending")]
	Pending = 1,
	[Display(Name = "Acknowledged")]
	Acknowledged,
	[Display(Name = "Voided")]
	Void,
	[Display(Name = "Voided - Split")]
	VoidedSplit
}
