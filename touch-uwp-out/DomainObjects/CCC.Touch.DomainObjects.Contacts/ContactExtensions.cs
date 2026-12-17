using CCC.Touch.DomainObjects.Workfile;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.Contacts;

public static class ContactExtensions
{
	public static bool IsEmptyAddress(this ContactAddress address)
	{
		if (string.IsNullOrWhiteSpace(address.StreetAddress) && string.IsNullOrWhiteSpace(address.StreetAddress2) && string.IsNullOrWhiteSpace(address.City) && string.IsNullOrWhiteSpace(address.StateCode))
		{
			return string.IsNullOrWhiteSpace(address.Zip);
		}
		return false;
	}

	public static bool IsEmptyRentalCompany(this RentalContact contact)
	{
		if (contact.RentalInformation == null)
		{
			return true;
		}
		RentalInformation rentalInformation = contact.RentalInformation;
		if (rentalInformation.CompanyAddress.IsEmptyAddress() && string.IsNullOrWhiteSpace(rentalInformation.CompanyName) && rentalInformation.RentalStatus == WorkfileRentalStatus.Unknown && !rentalInformation.StartDate.HasValue && (!rentalInformation.CoverageAmount.HasValue || (rentalInformation.CoverageAmount.HasValue && rentalInformation.CoverageAmount.Value == 0m)) && !rentalInformation.CoverageDays.HasValue)
		{
			if (rentalInformation.CompanyPhoneNumbers != null)
			{
				return rentalInformation.CompanyPhoneNumbers.Count == 0;
			}
			return true;
		}
		return false;
	}

	public static void Copy(this ContactAddress fromAddress, ContactAddress toAddress)
	{
		toAddress.Type = fromAddress.Type;
		toAddress.StreetAddress = fromAddress.StreetAddress;
		toAddress.StreetAddress2 = fromAddress.StreetAddress2;
		toAddress.City = fromAddress.City;
		toAddress.StateCode = fromAddress.StateCode;
		toAddress.Zip = fromAddress.Zip;
		toAddress.ZipExtension = fromAddress.ZipExtension;
		toAddress.County = fromAddress.County;
		toAddress.CountryCode = fromAddress.CountryCode;
		toAddress.EmailAddress = fromAddress.EmailAddress;
	}

	public static void Copy(this ContactAddressCollection fromAddresses, ContactAddressCollection toAddresses)
	{
		toAddresses.Clear();
		IEnumerableExtensions.ForEach(fromAddresses, (ContactAddress x) =>
		{
			toAddresses.Add(x.Clone());
		});
	}

	public static void Copy(this ContactPhoneCollection fromPhoneNumbers, ContactPhoneCollection toPhoneNumbers)
	{
		toPhoneNumbers.Clear();
		IEnumerableExtensions.ForEach(fromPhoneNumbers, (ContactPhone x) =>
		{
			toPhoneNumbers.Add(x.Clone());
		});
	}

	public static string AsString(this ContactPhone phone)
	{
		if (phone == null)
		{
			return string.Empty;
		}
		return phone.AreaCode + phone.Prefix + phone.Number + phone.Extension;
	}
}
