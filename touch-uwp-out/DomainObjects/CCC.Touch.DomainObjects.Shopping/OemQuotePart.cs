using CCC.Touch.DomainObjects.Parts;
using CCC.Touch.DomainObjects.Quote;
using CCC.Touch.DomainObjects.Vendor;

namespace CCC.Touch.DomainObjects.Shopping;

public class OemQuotePart : QuotePartBase
{
	public OemQuotePart(PartSupplier supplier, VendorQuote quote, MasterVendorData masterVendor, QuoteItemShippingLocation shippingLocation, ShoppingPartType partType, bool isNotConfiguredPromo)
		: base(supplier, quote, masterVendor, shippingLocation, partType, isNotConfiguredPromo)
	{
	}
}
