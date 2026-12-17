using CCC.Touch.DomainObjects.Aftermarket;

namespace CCC.Touch.DomainObjects.Parts;

public static class AftermarketSupplierExtensions
{
	public static PartSupplier AsPartSupplier(this AftermarketSupplier aftermarketSupplier)
	{
		return new PartSupplier
		{
			DealerID = aftermarketSupplier.DealerID,
			SupplierID = aftermarketSupplier.SupplierID,
			SupplierCode = aftermarketSupplier.SupplierCode,
			SupplierName = aftermarketSupplier.SupplierName,
			SupplierAddress1 = aftermarketSupplier.SupplierAddress,
			SupplierCity = aftermarketSupplier.SupplierCity,
			SupplierStateCode = aftermarketSupplier.SupplierStateCode,
			SupplierZipCode = aftermarketSupplier.SupplierZipCode,
			SupplierPhone1 = aftermarketSupplier.SupplierPhone1,
			SupplierPhone2 = aftermarketSupplier.SupplierPhone2
		};
	}
}
