using CCC.Touch.DomainObjects.Parts;
using CCC.Touch.DomainObjects.Vendor;

namespace CCC.Touch.DomainObjects.Quote;

public class QuoteInfo
{
	public VendorQuote Quote { get; set; }

	public MasterVendorData MasterVendor { get; set; }

	public PartSupplier Supplier { get; set; }

	public QuoteItemShippingLocation ShippingLocation { get; set; }

	public bool IsNotConfiguredAroPromoPart { get; set; }
}
