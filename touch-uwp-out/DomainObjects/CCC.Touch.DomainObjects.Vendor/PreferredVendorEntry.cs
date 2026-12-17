using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Vendor;

[DataContract]
public sealed class PreferredVendorEntry
{
	[DataMember(Name = "vi")]
	public long VendorId { get; set; }

	[DataMember(Name = "pa")]
	public int PartAccountId { get; set; }

	[DataMember(Name = "vm")]
	public string VehicleMakeCode { get; set; }
}
