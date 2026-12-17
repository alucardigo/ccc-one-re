using System;
using CCC.Touch.DomainObjects.Vehicle;

namespace CCC.Touch.DomainObjects;

public sealed class VinDecodeWorkfile
{
	public long ItemId { get; set; }

	public WorkfileStage WorkfileStage { get; set; }

	public string SourceVendorCode { get; set; }

	public decimal? EstimateAmount { get; set; }

	public string EstimateSupplementNumber { get; set; }

	public string RepairOrderNumber { get; set; }

	public string CompanyName { get; set; }

	public string FirstName { get; set; }

	public string LastName { get; set; }

	public string CarrierCode { get; set; }

	public string InsuranceCompanyName { get; set; }

	public string ClaimNumber { get; set; }

	public string Phone1 { get; set; }

	public string Phone2 { get; set; }

	public string ExteriorColor { get; set; }

	public string LicensePlate { get; set; }

	public string VehicleVin { get; set; }

	public short? VehicleYear { get; set; }

	public string VehicleMakeCode { get; set; }

	public string VehicleModelName { get; set; }

	public string VehicleModelNumber { get; set; }

	public DateTime CreateDate { get; set; }

	public string StandardVehicleID { get; set; }

	public string GetDescription()
	{
		return VehicleDataUtility.GetDescription(VehicleYear, VehicleMakeCode, VehicleModelName, string.Empty, string.Empty);
	}
}
