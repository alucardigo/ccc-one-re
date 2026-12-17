using System.Collections.Generic;
using CCC.Touch.DomainObjects.RepairPlan;
using CCC.Touch.DomainObjects.WorkerTask;

namespace CCC.Touch.DomainObjects.ProdSchedule;

public class WorkFileRepairTimeline
{
	public readonly List<TechnicianRepairInfo> Technicians;

	public readonly List<CustomerVisitRepairPhase> RepairPhases;

	public readonly List<WorkerTaskData> Tasks;

	public long RepairOrderID { get; set; }

	public long CustomerVisitID { get; set; }

	public long? RecommendedEstimateID { get; set; }

	public bool IsLinked { get; set; }

	public bool IsTotalLoss { get; set; }

	public string RepairOrderNumber { get; set; }

	public WorkfilePriority Priority { get; set; }

	public string InsuranceCompany { get; set; }

	public string OwnerFirstName { get; set; }

	public string OwnerLastName { get; set; }

	public string OwnerCompanyName { get; set; }

	public string HatNumber { get; set; }

	public short? VehicleYear { get; set; }

	public string VehicleMake { get; set; }

	public string VehicleModel { get; set; }

	public string VehicleColor { get; set; }

	public string VehicleVin { get; set; }

	public string VehicleLicenseNumber { get; set; }

	public string ServiceWriterDisplayName { get; set; }

	public decimal? EstimateAmount { get; set; }

	public string EstimateSourceVendorCode { get; set; }

	public int? VisualWorkflowItemID { get; set; }

	public int PartsReceivedPercent { get; set; }

	public bool PartsExistOnRepairOrder { get; set; }

	public decimal LaborHours { get; set; }

	public int LaborAssignedPercent { get; set; }

	public bool LaborExistsOnRepairOrder { get; set; }

	public string Comments { get; set; }

	public decimal? SubletAmount { get; set; }

	public WorkfileStatus FileStatus { get; set; }

	public bool IsCancelled { get; set; }

	public bool? IsEstimateLocked { get; set; }

	public long? EstimateID { get; set; }

	public bool IsExternal { get; set; }

	public bool LinesExist { get; set; }

	public AssignmentType? AssignmentType { get; set; }

	public WorkFileRepairTimeline()
	{
		Technicians = new List<TechnicianRepairInfo>();
		RepairPhases = new List<CustomerVisitRepairPhase>();
		Tasks = new List<WorkerTaskData>();
	}
}
