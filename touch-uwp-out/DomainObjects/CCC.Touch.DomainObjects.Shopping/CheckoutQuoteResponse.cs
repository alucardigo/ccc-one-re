using System.Collections.Generic;
using CCC.Touch.DomainObjects.Quote;

namespace CCC.Touch.DomainObjects.Shopping;

public sealed class CheckoutQuoteResponse
{
	public CheckoutQuoteResponseStatus Result { get; set; }

	public List<VendorQuote> Quotes { get; set; }

	public CheckoutQuoteResponse(CheckoutQuoteResponseStatus result)
	{
		Result = result;
		Quotes = new List<VendorQuote>();
	}
}
