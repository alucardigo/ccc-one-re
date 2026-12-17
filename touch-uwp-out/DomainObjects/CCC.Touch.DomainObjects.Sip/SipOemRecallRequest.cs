using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Sip;

[DataContract]
public class SipOemRecallRequest
{
	[DataMember(Name = "vehVin")]
	public string VehicleVin { get; set; }

	[DataMember(Name = "vehMake", EmitDefaultValue = false)]
	public string VehicleMake { get; set; }

	[DataMember(Name = "insCo", EmitDefaultValue = false)]
	public string CarrierCode { get; set; }

	[DataMember(Name = "clmNum", EmitDefaultValue = false)]
	public string InsuranceClaimNumber { get; set; }

	[DataMember(Name = "licNum", EmitDefaultValue = false)]
	public string CCCLicenseNumber { get; set; }

	[DataMember(Name = "cccRefId", EmitDefaultValue = false)]
	public string CCCRefId { get; set; }

	public SipOemRecallRequest()
	{
	}

	public SipOemRecallRequest(string vin, string vehicleMake, string carrierCode, string insuranceClaimNumber, string cccLicenseNumber, string cccRefId)
	{
		VehicleVin = vin;
		VehicleMake = vehicleMake;
		CarrierCode = carrierCode;
		InsuranceClaimNumber = insuranceClaimNumber;
		CCCLicenseNumber = cccLicenseNumber;
		CCCRefId = cccRefId;
	}
}
