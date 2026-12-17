using System;
using CCC.Touch.DomainObjects.Parts;
using CCC.Touch.DomainObjects.Quote;
using CCC.Touch.DomainObjects.Vendor;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Shopping;

public abstract class QuotePartBase : ShoppingPartBase
{
	public MasterVendorData MasterVendor { get; private set; }

	public QuoteItemShippingLocation ShippingLocation { get; private set; }

	public string Comments { get; private set; }

	public sealed override ShoppingPartType PartType
	{
		get
		{
			return base.PartType;
		}
		protected set
		{
			base.PartType = value;
		}
	}

	public sealed override bool IsPreferredPart
	{
		get
		{
			return base.IsPreferredPart;
		}
		protected set
		{
			base.IsPreferredPart = value;
		}
	}

	public sealed override decimal Price
	{
		get
		{
			return base.Price;
		}
		protected set
		{
			base.Price = value;
		}
	}

	public sealed override int? Quantity
	{
		get
		{
			return base.Quantity;
		}
		protected set
		{
			base.Quantity = value;
		}
	}

	public sealed override int? DeliveryDays
	{
		get
		{
			return base.DeliveryDays;
		}
		protected set
		{
			base.DeliveryDays = value;
		}
	}

	public sealed override bool IsPreferredSupplier
	{
		get
		{
			return base.IsPreferredSupplier;
		}
		protected set
		{
			base.IsPreferredSupplier = value;
		}
	}

	public sealed override string Description
	{
		get
		{
			return base.Description;
		}
		protected set
		{
			base.Description = value;
		}
	}

	public sealed override string PartNumber
	{
		get
		{
			return base.PartNumber;
		}
		protected set
		{
			base.PartNumber = value;
		}
	}

	public bool IsNotConfiguredPromo { get; set; }

	public VendorQuote Quote { get; set; }

	protected QuotePartBase(PartSupplier supplier, VendorQuote quote, MasterVendorData masterVendor, QuoteItemShippingLocation shippingLocation, ShoppingPartType partType, bool isNotConfiguredPromo = false)
		: base(supplier)
	{
		Guard.RequireIsNotNull(quote, "quote");
		Guard.Require<ArgumentOutOfRangeException>(quote.Items.Count > 0, "Quote does not contain quote items.");
		Guard.Require<ArgumentOutOfRangeException>(quote.Items.Count == 1, "Quote must contain only 1 item.");
		VendorQuoteItem vendorQuoteItem = quote.Items[0];
		Quote = quote;
		IsPreferredPart = true;
		IsPreferredSupplier = true;
		Description = quote.Items[0].PartDescription.SafeTrim();
		Comments = quote.Items[0].Comments.SafeTrim();
		PartNumber = vendorQuoteItem.StockNumber;
		Quantity = vendorQuoteItem.QuoteQuantity;
		Price = vendorQuoteItem.ListPrice ?? 0m;
		ShippingLocation = shippingLocation;
		MasterVendor = masterVendor;
		IsNotConfiguredPromo = isNotConfiguredPromo;
		if (vendorQuoteItem.ExpectedDeliveryDate.HasValue)
		{
			DeliveryDays = (int)Math.Round((vendorQuoteItem.ExpectedDeliveryDate.Value - DateTime.Now).TotalDays, 0);
		}
		else
		{
			DeliveryDays = null;
		}
		Guard.Require(vendorQuoteItem.SipPartTypeId.HasValue, "quoteItem.SIPPartTypeID");
		PartType = partType;
	}
}
