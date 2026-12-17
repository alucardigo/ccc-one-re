using System;
using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Quote;

public class VendorQuote
{
	public readonly List<VendorQuoteItem> Items = new List<VendorQuoteItem>();

	public long? Id { get; set; }

	public long SipQuoteId { get; set; }

	public long WorkfileId { get; set; }

	public string VendorName { get; set; }

	public long VendorId { get; set; }

	public int CreatedByUserId { get; set; }

	public DateTime? CreatedDateTime { get; set; }

	public string CarrierCode { get; set; }

	public VendorQuoteSource? QuoteSource { get; set; }
}
