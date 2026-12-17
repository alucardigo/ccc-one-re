using System;
using System.Collections.Generic;

namespace CCC.Touch.DomainObjects;

[SchemaVersion(2, 1.2)]
public class RepairFacilityReferenceDataCollection : ReferenceDataComponentDictionaryBase<int, RepairFacilityReferenceData>
{
	public RepairFacilityReferenceDataCollection()
	{
	}

	public RepairFacilityReferenceDataCollection(IEnumerable<RepairFacilityReferenceData> list, DateTime modifiedDateTime)
		: base(list, modifiedDateTime)
	{
	}
}
