using System;

namespace CCC.Touch.DomainObjects.Contacts;

public sealed class CustomerSearchCriteria
{
	public int? ContactId { get; set; }

	public string LastName { get; set; }

	public string FirstName { get; set; }

	public string CompanyName { get; set; }

	public string PrimaryPhone { get; set; }

	public string SecondaryPhone { get; set; }

	public bool IsEmpty
	{
		get
		{
			if (string.IsNullOrEmpty(LastName) && string.IsNullOrEmpty(FirstName) && string.IsNullOrEmpty(CompanyName) && string.IsNullOrEmpty(PrimaryPhone))
			{
				return string.IsNullOrEmpty(SecondaryPhone);
			}
			return false;
		}
	}

	public static bool operator ==(CustomerSearchCriteria c1, CustomerSearchCriteria c2)
	{
		if ((object)c1 == c2)
		{
			return true;
		}
		if ((object)c1 == null || (object)c2 == null)
		{
			return false;
		}
		if (c1.IsEmpty && c2.IsEmpty)
		{
			return true;
		}
		int? contactId = c1.ContactId;
		int? contactId2 = c2.ContactId;
		if (contactId.GetValueOrDefault() == contactId2.GetValueOrDefault() && contactId.HasValue == contactId2.HasValue && string.Compare(c1.CompanyName, c2.CompanyName, StringComparison.CurrentCultureIgnoreCase) == 0 && string.Compare(c1.FirstName, c2.FirstName, StringComparison.CurrentCultureIgnoreCase) == 0 && string.Compare(c1.LastName, c2.LastName, StringComparison.CurrentCultureIgnoreCase) == 0 && string.Compare(c1.PrimaryPhone, c2.PrimaryPhone, StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			return string.Compare(c1.SecondaryPhone, c2.SecondaryPhone, StringComparison.CurrentCultureIgnoreCase) == 0;
		}
		return false;
	}

	public static bool operator !=(CustomerSearchCriteria c1, CustomerSearchCriteria c2)
	{
		return !(c1 == c2);
	}

	public override bool Equals(object obj)
	{
		CustomerSearchCriteria customerSearchCriteria = obj as CustomerSearchCriteria;
		if (customerSearchCriteria == null)
		{
			return false;
		}
		return this == customerSearchCriteria;
	}

	public override int GetHashCode()
	{
		return (((((17 * 31 + (ContactId ?? 0).GetHashCode()) * 31 + (CompanyName ?? string.Empty).GetHashCode()) * 31 + (FirstName ?? string.Empty).GetHashCode()) * 31 + (LastName ?? string.Empty).GetHashCode()) * 31 + (PrimaryPhone ?? string.Empty).GetHashCode()) * 31 + (SecondaryPhone ?? string.Empty).GetHashCode();
	}
}
