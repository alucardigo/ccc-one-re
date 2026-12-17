using CCC.Touch.DomainObjects.Estimating;

namespace CCC.Touch.DomainObjects.Parts;

public sealed class OemSupplier : IVendorDataProvider
{
	public string CompanyName { get; set; }

	public string ContactFirstName { get; set; }

	public string ContactLastName { get; set; }

	public string Address1 { get; set; }

	public string Address2 { get; set; }

	public string City { get; set; }

	public string State { get; set; }

	public string Zip { get; set; }

	public string PrimaryPhone { get; set; }

	public string SecondaryPhone { get; set; }

	public string Fax { get; set; }
}
