using System.Collections.Generic;
using CCC.Touch.DomainObjects.PurchaseOrder;

namespace CCC.Touch.DomainObjects.Messaging.Interface.PurchaseOrder;

public sealed class CreateElectronicPurchaseOrderRequest
{
	public long WorkfileId { get; set; }

	public List<PurchaseOrderData> PurchaseOrders { get; set; }

	public CreateElectronicPurchaseOrderRequest()
	{
		PurchaseOrders = new List<PurchaseOrderData>();
	}
}
