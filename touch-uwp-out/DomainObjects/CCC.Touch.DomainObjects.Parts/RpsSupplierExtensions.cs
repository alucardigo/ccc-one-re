namespace CCC.Touch.DomainObjects.Parts;

public static class RpsSupplierExtensions
{
	public static PartSupplier AsPartSupplier(this RpsSupplier supplier)
	{
		PartSupplier partSupplier = new PartSupplier();
		partSupplier.SupplierID = (int)supplier.Id;
		if (!string.IsNullOrEmpty(supplier.Address1))
		{
			partSupplier.SupplierAddress1 = supplier.Address1;
		}
		if (!string.IsNullOrEmpty(supplier.Address2))
		{
			partSupplier.SupplierAddress2 = supplier.Address2;
		}
		if (!string.IsNullOrEmpty(supplier.Name))
		{
			partSupplier.SupplierName = supplier.Name;
		}
		if (!string.IsNullOrEmpty(supplier.City))
		{
			partSupplier.SupplierCity = supplier.City;
		}
		if (!string.IsNullOrEmpty(supplier.PrimaryPhone))
		{
			partSupplier.SupplierPhone1 = supplier.PrimaryPhone;
		}
		if (!string.IsNullOrEmpty(supplier.State))
		{
			partSupplier.SupplierStateCode = supplier.State;
		}
		if (!string.IsNullOrEmpty(supplier.Zip))
		{
			partSupplier.SupplierZipCode = supplier.Zip;
		}
		if (!string.IsNullOrEmpty(supplier.ContactFirstName))
		{
			partSupplier.ContactFirstName = supplier.ContactFirstName;
		}
		if (!string.IsNullOrEmpty(supplier.ContactLastName))
		{
			partSupplier.ContactLastName = supplier.ContactLastName;
		}
		return partSupplier;
	}
}
