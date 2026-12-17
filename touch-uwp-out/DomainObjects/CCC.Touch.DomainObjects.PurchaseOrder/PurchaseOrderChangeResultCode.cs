namespace CCC.Touch.DomainObjects.PurchaseOrder;

public enum PurchaseOrderChangeResultCode
{
	Success = 0,
	InvalidRepairOrderState = 1,
	InvalidRepairOrderItemState = 2,
	InvalidPurchaseOrderState = InvalidRepairOrderItemState
}
