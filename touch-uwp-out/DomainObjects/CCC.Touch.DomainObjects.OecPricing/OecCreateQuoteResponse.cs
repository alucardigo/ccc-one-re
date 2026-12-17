using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.OecPricing;

[DataContract]
public sealed class OecCreateQuoteResponse
{
	[DataMember(Name = "quoteId")]
	public long QuoteId { get; set; }
}
