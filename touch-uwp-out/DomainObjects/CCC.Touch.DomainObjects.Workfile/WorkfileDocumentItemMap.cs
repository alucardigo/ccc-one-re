using System.Collections.Generic;
using System.Linq;
using CCC.Touch.DomainObjects.CreditMemo;
using CCC.Touch.DomainObjects.PartsProcurement;
using CCC.Touch.DomainObjects.PurchaseOrder;
using CCC.Touch.DomainObjects.Vendor;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.Workfile;

public sealed class WorkfileDocumentItemMap
{
	public Dictionary<long, PurchaseOrderData> PurchaseOrderMap { get; private set; }

	public Dictionary<long, PurchaseOrderDataItem> PurchaseOrderItemMap { get; private set; }

	public List<PurchaseOrderDataItem> PurchaseOrderItems { get; private set; }

	public Dictionary<long, InvoiceData> InvoiceMap { get; private set; }

	public Dictionary<long, InvoiceDataItem> InvoiceItemMap { get; private set; }

	public List<InvoiceDataItem> InvoiceItems { get; private set; }

	public Dictionary<long, CreditMemoData> CreditMemoMap { get; private set; }

	public Dictionary<long, CreditMemoDataItem> CreditMemoItemMap { get; private set; }

	public List<WorkfileDocumentItemGroup> GroupedDocumentItems { get; private set; }

	public WorkfileDocumentItemMap(WorkfileDocuments workfileDocuments)
	{
		Guard.RequireIsNotNull(workfileDocuments, "workfileDocuments");
		PurchaseOrderItems = workfileDocuments.PurchaseOrders.Where((PurchaseOrderData purchaseOrder) => purchaseOrder.Status != PurchaseOrderStatus.Void || (purchaseOrder.ProcurementStatus.HasValue && purchaseOrder.ProcurementStatus.Value != ProcurementStatus.Failed)).SelectMany((PurchaseOrderData purchaseOrder) => purchaseOrder.Items).ToList();
		PurchaseOrderMap = new Dictionary<long, PurchaseOrderData>();
		PurchaseOrderItemMap = new Dictionary<long, PurchaseOrderDataItem>();
		workfileDocuments.PurchaseOrders.Where((PurchaseOrderData purchaseOrder) => purchaseOrder.Status != PurchaseOrderStatus.Void).ForEach((PurchaseOrderData purchaseOrder) =>
		{
			IEnumerableExtensions.ForEach(purchaseOrder.Items, (PurchaseOrderDataItem purchaseOrderItem) =>
			{
				PurchaseOrderMap.Add(purchaseOrderItem.Id.Value, purchaseOrder);
			});
			IEnumerableExtensions.ForEach(purchaseOrder.Items, (PurchaseOrderDataItem purchaseOrderItem) =>
			{
				PurchaseOrderItemMap.Add(purchaseOrderItem.Id.Value, purchaseOrderItem);
			});
		});
		InvoiceItems = workfileDocuments.Invoices.Where((InvoiceData invoice) => invoice.Status == InvoiceStatus.Completed).SelectMany((InvoiceData invoice) => invoice.Items).ToList();
		InvoiceMap = new Dictionary<long, InvoiceData>();
		InvoiceItemMap = new Dictionary<long, InvoiceDataItem>();
		workfileDocuments.Invoices.Where((InvoiceData invoice) => invoice.Status == InvoiceStatus.Completed).ForEach((InvoiceData invoice) =>
		{
			IEnumerableExtensions.ForEach(invoice.Items, (InvoiceDataItem invoiceItem) =>
			{
				InvoiceMap.Add(invoiceItem.Id.Value, invoice);
			});
			IEnumerableExtensions.ForEach(invoice.Items, (InvoiceDataItem invoiceItem) =>
			{
				InvoiceItemMap.Add(invoiceItem.Id.Value, invoiceItem);
			});
		});
		CreditMemoMap = new Dictionary<long, CreditMemoData>();
		CreditMemoItemMap = new Dictionary<long, CreditMemoDataItem>();
		workfileDocuments.CreditMemos.Where((CreditMemoData creditMemo) => creditMemo.Status == CreditMemoStatus.Pending || creditMemo.Status == CreditMemoStatus.Acknowledged).ForEach((CreditMemoData creditMemo) =>
		{
			IEnumerableExtensions.ForEach(creditMemo.Items, (CreditMemoDataItem creditMemoItem) =>
			{
				CreditMemoMap.Add(creditMemoItem.Id.Value, creditMemo);
			});
			IEnumerableExtensions.ForEach(creditMemo.Items, (CreditMemoDataItem creditMemoItem) =>
			{
				CreditMemoItemMap.Add(creditMemoItem.Id.Value, creditMemoItem);
			});
		});
		GroupedDocumentItems = new List<WorkfileDocumentItemGroup>();
		workfileDocuments.CreditMemos.Where((CreditMemoData creditMemo) => creditMemo.Status == CreditMemoStatus.Acknowledged || creditMemo.Status == CreditMemoStatus.Pending).ForEach((CreditMemoData creditMemo) =>
		{
			IEnumerableExtensions.ForEach(creditMemo.Items, (CreditMemoDataItem creditMemoItem) =>
			{
				GroupedDocumentItems.Add(new WorkfileDocumentItemGroup
				{
					InvoiceItem = InvoiceItemMap[creditMemoItem.InvoiceItemId],
					CreditMemoItem = creditMemoItem
				});
			});
		});
		InvoiceItems.Where((InvoiceDataItem invoiceItem) => GroupedDocumentItems.FirstOrDefault((WorkfileDocumentItemGroup x) => x.InvoiceItem != null && x.InvoiceItem.Id == invoiceItem.Id) == null).ForEach((InvoiceDataItem invoiceItem) =>
		{
			GroupedDocumentItems.Add(new WorkfileDocumentItemGroup
			{
				InvoiceItem = invoiceItem
			});
		});
		PurchaseOrderItems.Where((PurchaseOrderDataItem purchaseOrderItem) => GroupedDocumentItems.FirstOrDefault((WorkfileDocumentItemGroup x) => x.InvoiceItem != null && x.InvoiceItem.PurchaseOrderItemId == purchaseOrderItem.Id) != null).ForEach((PurchaseOrderDataItem purchaseOrderItem) =>
		{
			GroupedDocumentItems.First((WorkfileDocumentItemGroup x) => x.InvoiceItem != null && x.InvoiceItem.PurchaseOrderItemId == purchaseOrderItem.Id).PurchaseOrderItem = purchaseOrderItem;
		});
		foreach (WorkfileDocumentItemGroup item in from groupedDocumentItem in GroupedDocumentItems
			where groupedDocumentItem.InvoiceItem != null
			where !groupedDocumentItem.InvoiceItem.PurchaseOrderItemId.HasValue
			where groupedDocumentItem.WorkfileItemId.HasValue
			select groupedDocumentItem)
		{
			VendorData vendor = InvoiceMap[item.InvoiceItem.Id.Value].Vendor;
			foreach (PurchaseOrderDataItem item2 in PurchaseOrderItems.Where((PurchaseOrderDataItem purchaseOrderItem) => GroupedDocumentItems.FirstOrDefault((WorkfileDocumentItemGroup x) => x.PurchaseOrderItem != null && x.PurchaseOrderItem.Id == purchaseOrderItem.Id) == null))
			{
				long? workfileItemId = item2.WorkfileItemId;
				long? workfileItemId2 = item.WorkfileItemId;
				if (workfileItemId.GetValueOrDefault() == workfileItemId2.GetValueOrDefault() && workfileItemId.HasValue == workfileItemId2.HasValue && PurchaseOrderMap[item2.Id.Value].Vendor.ID == vendor.ID)
				{
					item.PurchaseOrderItem = item2;
				}
			}
		}
		PurchaseOrderItems.Where((PurchaseOrderDataItem purchaseOrderItem) => GroupedDocumentItems.FirstOrDefault((WorkfileDocumentItemGroup x) => x.PurchaseOrderItem != null && x.PurchaseOrderItem.Id == purchaseOrderItem.Id) == null).ForEach((PurchaseOrderDataItem purchaseOrderItem) =>
		{
			GroupedDocumentItems.Add(new WorkfileDocumentItemGroup
			{
				PurchaseOrderItem = purchaseOrderItem
			});
		});
	}
}
