using System;
using System.Collections.Generic;

namespace CCC.Touch.DomainObjects;

public class RepairFacilityVendorReferenceDataCollection : ReferenceDataComponentDictionaryBase<int, RepairFacilityVendorReferenceData>
{
	public RepairFacilityVendorReferenceDataCollection()
	{
	}

	public RepairFacilityVendorReferenceDataCollection(ICollection<RepairFacilityVendorReferenceData> list, DateTime modifiedDateTime)
		: base((IEnumerable<RepairFacilityVendorReferenceData>)list, modifiedDateTime)
	{
	}
}
