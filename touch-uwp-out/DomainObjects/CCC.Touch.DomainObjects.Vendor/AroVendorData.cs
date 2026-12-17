using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Vendor;

[DataContract(Name = "v")]
public sealed class AroVendorData : VendorData
{
	[DataMember(Name = "si")]
	public int SupplierId { get; set; }
}
