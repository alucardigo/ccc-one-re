using CCC.Touch.DomainObjects.Parts;
using CCC.Touch.DomainObjects.Quote;
using CCC.Touch.DomainObjects.Vendor;

namespace CCC.Touch.DomainObjects.Shopping;

public sealed class RpsQuotePart : QuotePartBase
{
	private readonly PartSupplier _rpsSupplier;

	private readonly RpsPart _rpsPart;

	public RpsQuotePart(PartSupplier supplier, VendorQuote quote, MasterVendorData masterVendor, QuoteItemShippingLocation shippingLocation, ShoppingPartType partType)
		: base(supplier, quote, masterVendor, shippingLocation, partType)
	{
		VendorQuoteItem vendorQuoteItem = quote.Items[0];
		_rpsSupplier = supplier;
		_rpsPart = new RpsPart
		{
			Description = vendorQuoteItem.PartDescription.SafeSubstring(0, 39),
			DamageHours = vendorQuoteItem.DamageHours,
			Description2 = vendorQuoteItem.PartDescription.SafeSubstring(39, 41),
			Grade = vendorQuoteItem.PartGrade,
			InterchangeCode = vendorQuoteItem.InterchangeCode,
			InterchangeDescription = vendorQuoteItem.InterchangeDescription,
			PartCode = vendorQuoteItem.PartCode,
			Price = (vendorQuoteItem.NetPrice ?? 0m),
			PriceMethod = vendorQuoteItem.PriceMethod,
			PrimaryDamageLocation = vendorQuoteItem.PrimaryDamageLocation,
			PrimaryDamageType = vendorQuoteItem.PrimaryDamageType,
			PrimaryDamageUnits = (vendorQuoteItem.PrimaryDamageUnits ?? 0m),
			SecondaryDamageLocation = vendorQuoteItem.SecondaryDamageLocation,
			SecondaryDamageType = vendorQuoteItem.SecondaryDamageType,
			SecondaryDamageUnits = (vendorQuoteItem.SecondaryDamageUnits ?? 0m),
			StockNumber = vendorQuoteItem.StockNumber,
			SupplierId = supplier.SupplierID,
			UnitOfMeasure = vendorQuoteItem.UnitOfMeasure,
			VehicleEngineType = vendorQuoteItem.VehicleEngineTypeName,
			VehicleMake = vendorQuoteItem.VehicleMakeName,
			VehicleMileage = (vendorQuoteItem.VehicleMileage.HasValue ? vendorQuoteItem.VehicleMileage.Value.ToString() : string.Empty),
			VehicleModel = vendorQuoteItem.VehicleModelCode,
			VehicleModelDescription = vendorQuoteItem.VehicleModelDescription,
			VehicleVin = vendorQuoteItem.VehicleVin,
			VehicleYear = (vendorQuoteItem.VehicleYear.HasValue ? vendorQuoteItem.VehicleYear.Value.ToString() : string.Empty)
		};
	}

	public RpsShoppingPart ToRpsShoppingPart()
	{
		return new RpsShoppingPart(_rpsSupplier, _rpsPart);
	}
}
