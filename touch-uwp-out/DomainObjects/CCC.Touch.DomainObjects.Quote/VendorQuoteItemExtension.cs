using System;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.Quote;

public static class VendorQuoteItemExtension
{
	public static void SetUnknownPartPrice(this VendorQuoteItem quoteItem, IEstimateLine estimateLine, decimal vendorDiscount)
	{
		if (estimateLine != null && quoteItem.IsPriceUnknown)
		{
			decimal num = estimateLine.PartPrice.FromEstimatingPrice();
			decimal value = Math.Round((1.00m - vendorDiscount) * num * 1.00m, 2, MidpointRounding.AwayFromZero);
			quoteItem.ListPrice = num;
			quoteItem.NetPrice = value;
		}
	}
}
