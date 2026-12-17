using System.Collections.Generic;
using CCC.Touch.DomainObjects.Workfile;

namespace CCC.Touch.DomainObjects.Messaging.Interface.PurchaseOrder;

public sealed class CreateElectronicPurchaseOrderResponse
{
	public List<string> AggregateErrors { get; set; }

	public WorkfileDocument Workfile { get; set; }

	public CreateElectronicPurchaseOrderResponse()
	{
		AggregateErrors = new List<string>();
	}
}
