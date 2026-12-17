using System.Collections.Generic;

namespace CCC.Touch.DomainObjects;

public sealed class MasterVendorSupplierReferenceData : ConfigurableListBase, IKeyable<int>
{
	public int Key => ID;

	public int ID { get; set; }

	public string ExternalMasterVendorID { get; set; }

	public IEnumerable<int> SupplierExternalIDs { get; set; }
}
