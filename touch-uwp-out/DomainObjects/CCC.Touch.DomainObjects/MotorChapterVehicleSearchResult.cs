using System.Runtime.Serialization;
using CCC.APD.Estimating.DomainObjects;

namespace CCC.Touch.DomainObjects;

public sealed class MotorChapterVehicleSearchResult : MotorVehicle
{
	[DataMember(Name = "id")]
	public string MotorChapterId { get; set; }

	[DataMember(Name = "sid")]
	public string MotorSubId { get; set; }

	[DataMember(Name = "sy")]
	public short? StartYear { get; set; }

	[DataMember(Name = "ey")]
	public short? EndYear { get; set; }

	[DataMember(Name = "man")]
	public string MakeName { get; set; }

	[DataMember(Name = "mn")]
	public string ModelName { get; set; }

	[DataMember(Name = "bsn")]
	public string BodyStyleName { get; set; }

	[DataMember(Name = "en")]
	public string EngineName { get; set; }

	[DataMember(Name = "vtc")]
	public string VehicleTypeCode { get; set; }
}
