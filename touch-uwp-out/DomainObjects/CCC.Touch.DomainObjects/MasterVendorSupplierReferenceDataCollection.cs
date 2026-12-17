using System;
using System.Collections.Generic;

namespace CCC.Touch.DomainObjects;

public sealed class MasterVendorSupplierReferenceDataCollection : ReferenceDataComponentDictionaryBase<int, MasterVendorSupplierReferenceData>
{
	public MasterVendorSupplierReferenceDataCollection()
	{
	}

	public MasterVendorSupplierReferenceDataCollection(IEnumerable<MasterVendorSupplierReferenceData> list, DateTime modifiedDateTime)
		: base(list, modifiedDateTime)
	{
	}
}
