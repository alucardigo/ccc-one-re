using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Vendor;

public sealed class MasterVendorData : ConfigurableListBase, IKeyable<int>
{
	public string ExternalMasterVendorId { get; set; }

	public override string Name { get; set; }

	public bool Aftermarket { get; set; }

	public bool Reconditioned { get; set; }

	public bool OptionalOEM { get; set; }

	public bool IsElectronicEnabled { get; set; }

	public bool Recycled { get; set; }

	public bool OEM { get; set; }

	int IKeyable<int>.Key
	{
		get
		{
			Guard.RequireIsNotNull(Id, "ID");
			return Id.Value;
		}
	}
}
