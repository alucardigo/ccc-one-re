using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.OecPricing;

[DataContract]
public sealed class OecEstimateHeader
{
	[DataMember(Name = "manufacturer")]
	public string VehicleManufactuer { get; set; }

	[DataMember(Name = "insuranceId", EmitDefaultValue = false)]
	public int? InsuranceId { get; set; }

	[DataMember(Name = "state", EmitDefaultValue = false)]
	public string OwnerAddressStateCode { get; set; }

	[DataMember(Name = "VIN", EmitDefaultValue = false)]
	public string VehicleVin { get; set; }

	[DataMember(Name = "year")]
	public int? VehicleYear { get; set; }

	[DataMember(Name = "make")]
	public string VehicleMake { get; set; }

	[DataMember(Name = "model")]
	public string VehicleModel { get; set; }

	[DataMember(Name = "mileage", EmitDefaultValue = false)]
	public int? VehicleMileage { get; set; }
}
