using System.Collections.Generic;
using CCC.Touch.DomainObjects.Account;
using CCC.Touch.DomainObjects.PurchaseOrder;
using CCC.Touch.DomainObjects.Quote;
using CCC.Touch.DomainObjects.Vendor;

namespace CCC.Touch.DomainObjects.Messaging.Interface.Quotes;

public sealed class GetVendorQuotesByWorkfileResponse
{
	public List<VendorQuote> Quotes { get; set; }

	public List<VendorData> Vendors { get; set; }

	public List<VendorData> ElectronicOemVendors { get; set; }

	public List<PurchaseOrderFooter> Footers { get; set; }

	public List<PartAccount> PartAccounts { get; set; }

	public List<VendorSipSettings> VendorSipSettings { get; set; }

	public GetVendorQuotesByWorkfileResponse()
	{
		Quotes = new List<VendorQuote>();
		Vendors = new List<VendorData>();
		ElectronicOemVendors = new List<VendorData>();
		Footers = new List<PurchaseOrderFooter>();
		PartAccounts = new List<PartAccount>();
		VendorSipSettings = new List<VendorSipSettings>();
	}
}
