namespace CCC.Touch.DomainObjects;

public sealed class WorkfileSearchCriteria
{
	public int RepairFacilityId { get; set; }

	public int MaxResultCount { get; set; }

	public string QuickSearchTerms { get; set; }

	public string RepairOrderNumber { get; set; }

	public string JobNumber { get; set; }

	public string CustomerLastName { get; set; }

	public string ServiceWriterName { get; set; }

	public string VehicleVin { get; set; }

	public string VehicleLicenseNumber { get; set; }

	public string VehicleMakeCode { get; set; }

	public string VehicleMakeName { get; set; }

	public string InsuranceCompanyName { get; set; }

	public WorkfileStage? SecondaryStage { get; set; }

	public int? AssignedToUserID { get; set; }

	public bool? IsEstimateRecommended { get; set; }

	public bool? IsUnassigned { get; set; }

	public long? MergeSourceID { get; set; }
}
