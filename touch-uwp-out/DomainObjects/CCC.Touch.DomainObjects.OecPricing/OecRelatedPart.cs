using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.OecPricing;

public class OecRelatedPart
{
	[DataMember(Name = "partNumber")]
	public string Number { get; set; }

	[DataMember(Name = "description")]
	public string Description { get; set; }

	[DataMember(Name = "type", EmitDefaultValue = false)]
	public string Type { get; set; }

	[DataMember(Name = "price")]
	public decimal? Price { get; set; }
}
