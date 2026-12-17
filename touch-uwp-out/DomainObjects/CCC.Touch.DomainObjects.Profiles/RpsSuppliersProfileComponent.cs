using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Profiles;

public sealed class RpsSuppliersProfileComponent
{
	public List<int> SupplierIds { get; set; }

	public bool ByVendor { get; set; }

	public bool ByVendorByRadius { get; set; }

	public string StartingZipCodeRange { get; set; }

	public string EndingZipCodeRange { get; set; }

	public string ByVendorsZipCode { get; set; }

	public short ByVendorsRadiusMiles { get; set; }

	public string ByRadiusZipCode { get; set; }

	public short ByRadiusRadiusMiles { get; set; }

	public bool AutomaticallyRetrieveData { get; set; }

	public short DaysToExpireData { get; set; }

	public RpsSuppliersProfileComponent()
	{
		SupplierIds = new List<int>();
		DaysToExpireData = 4;
		ByVendorsRadiusMiles = 75;
		ByRadiusRadiusMiles = 75;
	}

	public RpsSuppliersProfileComponent Clone()
	{
		RpsSuppliersProfileComponent rpsSuppliersProfileComponent = (RpsSuppliersProfileComponent)MemberwiseClone();
		rpsSuppliersProfileComponent.SupplierIds = new List<int>(SupplierIds);
		return rpsSuppliersProfileComponent;
	}
}
