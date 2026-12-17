namespace CCC.Touch.DomainObjects.ProdSchedule;

public sealed class ProductionScheduleSearchCriteria
{
	public int RepairFacilityID { get; set; }

	public string RepairOrderNumber { get; set; }

	public string OwnerLastName { get; set; }

	public string InsuranceCompanyName { get; set; }

	public string ServiceWriterDisplayName { get; set; }

	public string TechnicianDisplayName { get; set; }

	public string RepairPhaseName { get; set; }

	public bool? NoRepairPlanOnly { get; set; }

	public bool? ScheduledOnly { get; set; }

	public bool? NotStartedOnly { get; set; }

	public bool? CompletedOnly { get; set; }

	public bool? InProcessOnly { get; set; }

	public bool? OnSiteOnly { get; set; }

	public bool? IsTotalLoss { get; set; }

	public bool? IsClosed { get; set; }
}
