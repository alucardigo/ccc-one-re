using System;
using CCC.Touch.DomainObjects.Account;
using CCC.Touch.DomainObjects.Worker;

namespace CCC.Touch.DomainObjects.Labor;

public sealed class AssignedIncompleteLaborSearchResult : ILaborDashboardSearchResult
{
	public long RepairOrderID { get; set; }

	public long LaborAssignmentID { get; set; }

	public string RepairOrderNumber { get; set; }

	public bool IsLinked { get; set; }

	public LaborAccount LaborAccount { get; set; }

	public WorkfilePriority Priority { get; set; }

	public AbstractWorker AbstractWorker { get; set; }

	public string CustomerFirstName { get; set; }

	public string CustomerLastName { get; set; }

	public string CustomerCompanyName { get; set; }

	public short? VehicleYear { get; set; }

	public string VehicleMake { get; set; }

	public string VehicleModel { get; set; }

	public DateTime? VehicleIn { get; set; }

	public DateTime? VehicleOut { get; set; }

	public string HatNumber { get; set; }

	public string ServiceWriterDisplayName { get; set; }

	public DateTime AssignmentCreateDateTime { get; set; }

	public decimal TotalRepairOrderHours { get; set; }

	public decimal WorkerAssignedHours { get; set; }

	public decimal WorkerPaidHours { get; set; }
}
