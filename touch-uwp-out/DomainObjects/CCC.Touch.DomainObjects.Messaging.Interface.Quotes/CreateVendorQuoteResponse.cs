using System.Collections.Generic;
using CCC.Touch.DomainObjects.PurchaseOrder;
using CCC.Touch.DomainObjects.Quote;
using CCC.Touch.DomainObjects.Vendor;

namespace CCC.Touch.DomainObjects.Messaging.Interface.Quotes;

public sealed class CreateVendorQuoteResponse
{
	public List<VendorQuote> Quotes { get; set; }

	public List<VendorData> Vendors { get; set; }

	public List<PurchaseOrderFooter> Footers { get; set; }

	public CreateVendorQuoteResponse()
	{
		Quotes = new List<VendorQuote>();
		Vendors = new List<VendorData>();
		Footers = new List<PurchaseOrderFooter>();
	}
}
