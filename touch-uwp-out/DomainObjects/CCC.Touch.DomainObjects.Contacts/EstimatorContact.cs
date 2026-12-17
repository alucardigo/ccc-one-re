using CCC.Touch.DomainObjects.Insurance;
using CCC.Touch.DomainObjects.Worker;
using CCC.Touch.DomainObjects.Workfile;

namespace CCC.Touch.DomainObjects.Contacts;

public class EstimatorContact
{
	public InspectionInformation InspectionInformation { get; set; }

	public RepairInformation RepairInformation { get; set; }

	public InsuranceData InsuranceData { get; set; }

	public WorkerSimple CurrentEstimator { get; set; }
}
