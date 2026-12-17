using System;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.PurchaseOrder;

public sealed class PurchaseOrderCreateResult
{
	public PurchaseOrderChangeResultCode PurchaseOrderChangeResultCode { get; set; }

	public int? NextPurchaseOrderId { get; set; }

	public long? OrderId { get; set; }

	public int? OrderNumber { get; set; }

	public int? OriginalOrderNumber { get; set; }

	public PurchaseOrderCreateResult()
	{
	}

	public PurchaseOrderCreateResult(PurchaseOrderChangeResultCode purchaseOrderChangeResultCode)
	{
		Guard.Require<ArgumentException>(purchaseOrderChangeResultCode != PurchaseOrderChangeResultCode.Success, "Successful results must use another constructor.");
		NextPurchaseOrderId = null;
		OrderId = null;
		OrderNumber = null;
		OriginalOrderNumber = null;
		PurchaseOrderChangeResultCode = purchaseOrderChangeResultCode;
	}

	public PurchaseOrderCreateResult(int nextPurchaseOrderId, long orderId, int orderNumber, int originalOrderNumber)
	{
		NextPurchaseOrderId = nextPurchaseOrderId;
		OrderId = orderId;
		OrderNumber = orderNumber;
		OriginalOrderNumber = originalOrderNumber;
		PurchaseOrderChangeResultCode = PurchaseOrderChangeResultCode.Success;
	}
}
