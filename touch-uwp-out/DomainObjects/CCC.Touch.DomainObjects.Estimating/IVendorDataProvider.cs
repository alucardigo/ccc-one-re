namespace CCC.Touch.DomainObjects.Estimating;

public interface IVendorDataProvider
{
	string CompanyName { get; }

	string ContactFirstName { get; }

	string ContactLastName { get; }

	string Address1 { get; }

	string Address2 { get; }

	string City { get; }

	string State { get; }

	string Zip { get; }

	string PrimaryPhone { get; }

	string SecondaryPhone { get; }

	string Fax { get; }
}
