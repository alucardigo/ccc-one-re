using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Parts;

[DataContract]
public sealed class SupplementalMotorPart
{
	[DataMember(Name = "p")]
	public string PartNumber { get; set; }

	[DataMember(Name = "d")]
	public string Description { get; set; }

	[DataMember(Name = "pr")]
	public decimal? Price { get; set; }
}
