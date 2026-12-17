using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.CreditMemo;

public enum CreditMemoType : byte
{
	[Display(Name = "Parts Return")]
	PartsReturn = 1,
	[Display(Name = "Partial Credit")]
	PartialCredit
}
