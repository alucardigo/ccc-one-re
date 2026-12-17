using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Workfile;

[DataContract]
public sealed class VehicleInformation
{
	[DataMember(Name = "i")]
	public string Id { get; set; }

	[DataMember(Name = "y")]
	public int? Year { get; set; }

	[DataMember(Name = "ma")]
	public string MakeName { get; set; }

	[DataMember(Name = "mo")]
	public string ModelName { get; set; }

	[DataMember(Name = "mn")]
	public string ModelNumber { get; set; }

	[DataMember(Name = "en")]
	public string EngineName { get; set; }

	[DataMember(Name = "bs")]
	public string BodyStyleName { get; set; }
}
