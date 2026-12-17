using System.Collections.Generic;
using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.CreditMemo;
using CCC.Touch.DomainObjects.Labor;
using CCC.Touch.DomainObjects.PurchaseOrder;
using CCC.Touch.DomainObjects.Receipts;

namespace CCC.Touch.DomainObjects.Workfile;

[DataContract(Name = "wfd")]
public sealed class WorkfileDocuments
{
	[DataMember(Name = "r")]
	public List<Receipt> Receipts { get; set; }

	[DataMember(Name = "l")]
	public List<LaborAssignment> LaborAssignments { get; set; }

	[DataMember(Name = "p")]
	public List<PurchaseOrderData> PurchaseOrders { get; set; }

	[DataMember(Name = "i")]
	public List<InvoiceData> Invoices { get; set; }

	[DataMember(Name = "c")]
	public List<CreditMemoData> CreditMemos { get; set; }

	public WorkfileDocuments()
	{
		Receipts = new List<Receipt>();
		LaborAssignments = new List<LaborAssignment>();
		PurchaseOrders = new List<PurchaseOrderData>();
		Invoices = new List<InvoiceData>();
		CreditMemos = new List<CreditMemoData>();
	}
}
