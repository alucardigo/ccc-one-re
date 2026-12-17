using System.Collections.Generic;
using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.OecPricing;

[DataContract]
public sealed class OecPartPriceResponse
{
	[DataMember(Name = "parts")]
	public List<OecPart> Parts { get; set; }

	public OecPartPriceResponse()
	{
		Parts = new List<OecPart>();
	}
}
