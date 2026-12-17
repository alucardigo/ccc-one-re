using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Sip;

[DataContract]
public class SipOemRecallAffectedVehicle
{
	[DataMember(Name = "startYear")]
	public int? StartYear { get; set; }

	[DataMember(Name = "endYear")]
	public int? EndYear { get; set; }

	[DataMember(Name = "make")]
	public string VehicleMake { get; set; }

	[DataMember(Name = "model")]
	public string VehicleModel { get; set; }
}
