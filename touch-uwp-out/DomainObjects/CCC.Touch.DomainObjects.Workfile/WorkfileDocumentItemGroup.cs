using CCC.Touch.DomainObjects.CreditMemo;
using CCC.Touch.DomainObjects.PurchaseOrder;

namespace CCC.Touch.DomainObjects.Workfile;

public sealed class WorkfileDocumentItemGroup
{
	public long? WorkfileItemId
	{
		get
		{
			if (PurchaseOrderItem != null && PurchaseOrderItem.WorkfileItemId.HasValue)
			{
				return PurchaseOrderItem.WorkfileItemId.Value;
			}
			if (InvoiceItem != null && InvoiceItem.WorkfileItemId.HasValue)
			{
				return InvoiceItem.WorkfileItemId.Value;
			}
			return null;
		}
	}

	public PurchaseOrderDataItem PurchaseOrderItem { get; set; }

	public InvoiceDataItem InvoiceItem { get; set; }

	public CreditMemoDataItem CreditMemoItem { get; set; }
}
