using CCC.Touch.DomainObjects.Contacts;

namespace CCC.Touch.DomainObjects.Vendor;

public class VendorSimple
{
	public string Name { get; set; }

	public ContactPhone PrimaryPhone { get; set; }

	public ContactPhone AlternatePhone { get; set; }

	public ContactAddress Address { get; set; }
}
