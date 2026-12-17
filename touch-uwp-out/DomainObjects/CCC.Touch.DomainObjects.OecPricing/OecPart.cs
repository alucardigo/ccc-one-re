using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.OecPricing;

[DataContract]
public sealed class OecPart
{
	[DataMember(Name = "partNumber")]
	public string Number { get; set; }

	[DataMember(Name = "description")]
	public string Description { get; set; }

	[DataMember(Name = "price")]
	public decimal? Price { get; set; }

	[DataMember(Name = "relatedPart")]
	public OecRelatedPart RelatedPart { get; set; }

	[DataMember(Name = "quantity")]
	public int Quantity { get; set; }

	[DataMember(Name = "databaseListPrice")]
	public decimal? DatabaseListPrice { get; set; }

	[DataMember(Name = "uniqueSequenceNumber")]
	public int UniqueSequenceNumber { get; set; }
}
