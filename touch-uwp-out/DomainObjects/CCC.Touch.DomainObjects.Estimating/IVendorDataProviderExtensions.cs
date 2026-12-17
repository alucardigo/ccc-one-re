using CCC.Touch.DomainObjects.Contacts;

namespace CCC.Touch.DomainObjects.Estimating;

public static class IVendorDataProviderExtensions
{
	public static string GetFormattedAddress(this IVendorDataProvider vendorDataProvider)
	{
		return ContactUtility.GetSingleLineStreetAddress(vendorDataProvider.Address1, vendorDataProvider.Address2);
	}

	public static string GetFormattedCityStateZip(this IVendorDataProvider vendorDataProvider)
	{
		return ContactUtility.GetSingleLineCityAddress(vendorDataProvider.City, vendorDataProvider.State, vendorDataProvider.Zip, string.Empty);
	}
}
