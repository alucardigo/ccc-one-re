using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.OecPricing;

[DataContract]
public sealed class OecGetEstimateResponse
{
	[DataMember(Name = "estimateId")]
	public string EstimateId { get; set; }
}
