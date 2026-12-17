using System.Collections.Generic;
using CCC.Touch.DomainObjects.Parts;
using CCC.Touch.DomainObjects.Quote;
using CCC.Touch.DomainObjects.Vendor;

namespace CCC.Touch.DomainObjects.Shopping;

public class AftermarketQuotePart : QuotePartBase, IStatusSerializationDescription
{
	public string StatusSerializationDescription { get; private set; }

	public List<string> DisplayDesignations { get; private set; }

	public AftermarketQuotePart(PartSupplier supplier, VendorQuote quote, MasterVendorData masterVendor, QuoteItemShippingLocation shippingLocation, ShoppingPartType partType, List<string> displayDesignations, string serializationDescription, bool isNotConfiguredPromo)
		: base(supplier, quote, masterVendor, shippingLocation, partType, isNotConfiguredPromo)
	{
		DisplayDesignations = displayDesignations;
		StatusSerializationDescription = serializationDescription;
	}
}
