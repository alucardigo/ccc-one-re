using System.Collections.Generic;
using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.OecPricing;

[DataContract]
public sealed class OecCreateQuoteRequest
{
	[DataMember(Name = "parts")]
	public List<OecPart> Parts { get; set; }

	public OecCreateQuoteRequest()
	{
		Parts = new List<OecPart>();
	}
}
