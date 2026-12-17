using System.Collections.Generic;
using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.OecPricing;

[DataContract]
public sealed class OecPartPriceRequest
{
	[DataMember(Name = "estimateHeader")]
	public OecEstimateHeader EstimateHeader { get; set; }

	[DataMember(Name = "parts")]
	public List<OecPart> Parts { get; set; }

	public OecPartPriceRequest()
	{
		Parts = new List<OecPart>();
	}
}
