using System.Collections.Generic;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

public sealed class RepairFacilityVendorReferenceData : ConfigurableListBase, IKeyable<int>
{
	public int Key
	{
		get
		{
			Guard.RequireIsNotNull(Id, "ID");
			return Id.Value;
		}
	}

	public List<int> ExternalAftermarketSuppliers { get; set; }

	public List<int> ExternalReconditionedSuppliers { get; set; }

	public List<int> ExternalOptionalOemSuppliers { get; set; }

	public RepairFacilityVendorReferenceData()
	{
		ExternalAftermarketSuppliers = new List<int>();
		ExternalReconditionedSuppliers = new List<int>();
		ExternalOptionalOemSuppliers = new List<int>();
	}

	public RepairFacilityVendorReferenceData(IEnumerable<int> externalAftermarketSuppliers, IEnumerable<int> externalReconditionedSuppliers, IEnumerable<int> externalOptionalOemSuppliers)
	{
		ExternalAftermarketSuppliers = new List<int>(externalAftermarketSuppliers);
		ExternalReconditionedSuppliers = new List<int>(externalReconditionedSuppliers);
		ExternalOptionalOemSuppliers = new List<int>(externalOptionalOemSuppliers);
	}
}
