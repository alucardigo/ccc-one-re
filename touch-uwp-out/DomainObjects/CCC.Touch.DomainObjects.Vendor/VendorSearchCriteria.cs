using CCC.Touch.DomainObjects.Contacts;

namespace CCC.Touch.DomainObjects.Vendor;

public sealed class VendorSearchCriteria
{
	private string _vendorName;

	public string VendorName
	{
		get
		{
			return _vendorName;
		}
		set
		{
			_vendorName = value;
			if (_vendorName != null)
			{
				_vendorName = _vendorName.Trim();
			}
		}
	}

	public int? RepairFacilityID { get; set; }

	public bool? IsActive { get; set; }

	public bool? IsPartsOrSubletVendor { get; set; }

	public bool? IsRentalVendor { get; set; }

	public bool? IsTowVendor { get; set; }

	public bool? IsOtherVendor { get; set; }

	public bool? IsOptionalOemVendor { get; set; }

	public bool? IsReconditionedVendor { get; set; }

	public bool? IsAftermarketVendor { get; set; }

	public ContactAddress Address { get; set; }

	public string PhoneNumber { get; set; }
}
