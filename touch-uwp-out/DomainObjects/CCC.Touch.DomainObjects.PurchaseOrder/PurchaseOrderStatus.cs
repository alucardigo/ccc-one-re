using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.PurchaseOrder;

public enum PurchaseOrderStatus
{
	[Display(Name = "Completed")]
	Complete = 1,
	[Display(Name = "Voided")]
	Void
}
