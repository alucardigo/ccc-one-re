using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Receipts;

public enum ReceiptDepositStatus
{
	[Display(Name = "Do Not Deposit")]
	DoNotDeposit,
	[Display(Name = "Deposited")]
	Deposited,
	[Display(Name = "Not Deposited")]
	NotDeposited
}
