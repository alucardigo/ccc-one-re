using System;
using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.RepairPlan;

public sealed class CustomerVisitRepairPlan
{
	public long CustomerVisitID { get; set; }

	public long? VehicleInID { get; set; }

	public DateTime? VehicleInDateTime { get; set; }

	public bool? IsVehicleIn { get; set; }

	public long? RepairStartedID { get; set; }

	public DateTime? RepairStartedDateTime { get; set; }

	public bool? IsRepairStarted { get; set; }

	public long? RepairCompletedID { get; set; }

	public DateTime? RepairCompletedDateTime { get; set; }

	public bool? IsRepairCompleted { get; set; }

	public long? VehicleOutID { get; set; }

	public DateTime? VehicleOutDateTime { get; set; }

	public bool? IsVehicleOut { get; set; }

	public string Comments { get; set; }

	public RepairsCompletedChangeReasonType? RepairsCompletedChangeReasonType { get; set; }

	public string RepairsCompletedChangeReasonNotes { get; set; }

	public List<CustomerVisitRepairPhase> RepairPhases { get; set; }

	public CustomerVisitRepairPlan()
	{
		RepairPhases = new List<CustomerVisitRepairPhase>();
	}
}
