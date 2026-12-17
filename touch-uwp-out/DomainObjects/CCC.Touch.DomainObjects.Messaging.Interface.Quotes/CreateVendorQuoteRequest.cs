using CCC.Touch.DomainObjects.Quote;

namespace CCC.Touch.DomainObjects.Messaging.Interface.Quotes;

public sealed class CreateVendorQuoteRequest
{
	public int RepairFacilityId { get; set; }

	public long WorkfileId { get; set; }

	public VendorQuote Quote { get; set; }
}
