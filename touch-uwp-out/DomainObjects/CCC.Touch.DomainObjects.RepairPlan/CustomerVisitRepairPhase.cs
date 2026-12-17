using System;

namespace CCC.Touch.DomainObjects.RepairPlan;

public sealed class CustomerVisitRepairPhase
{
	public long? ID { get; set; }

	public int? RepairPhaseID { get; set; }

	public string Name { get; set; }

	public decimal DurationHours { get; set; }

	public decimal? RepairOrderLaborHours { get; set; }

	public decimal? BurnRate { get; set; }

	public DateTime OriginalStartDateTime { get; set; }

	public bool IsComplete { get; set; }

	public DateTime? OriginalEndDateTime { get; set; }

	public DateTime? FinalEndDateTime { get; set; }

	public DateTime? FinalStartDateTime { get; set; }
}
