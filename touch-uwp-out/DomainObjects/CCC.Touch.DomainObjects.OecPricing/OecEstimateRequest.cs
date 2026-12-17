using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.OecPricing;

[DataContract]
public sealed class OecEstimateRequest
{
	[DataMember(Name = "uniqueFileId")]
	public string UniqueFileId { get; set; }

	[DataMember(Name = "requestorCompanyName")]
	public string RepairFacilityName { get; set; }
}
