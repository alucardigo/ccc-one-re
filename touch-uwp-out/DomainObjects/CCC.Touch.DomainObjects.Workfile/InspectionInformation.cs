using System;
using CCC.Touch.DomainObjects.Assignments;
using CCC.Touch.DomainObjects.Inspection;

namespace CCC.Touch.DomainObjects.Workfile;

public class InspectionInformation
{
	public InspectionFacility InspectionFacility { get; set; }

	public string TypeOfInspection { get; set; }

	public WorkfileRentalStatus RentalStatus { get; set; }

	public DateTime? InspectedDateTime { get; set; }

	public DateTime? InspectedDateTimeUtc { get; set; }

	public DateTime? AppointmentDateTime { get; set; }

	public int? DaysToRepair { get; set; }

	public InspectionSiteType InspectionSiteType { get; set; }

	public string Contact { get; set; }

	public string EmailAddress { get; set; }

	public AssignmentWorkType CurrentAssignmentType { get; set; }

	public AssignmentWorkType OriginalAssignmentType { get; set; }

	public bool? DemandEstimate { get; set; }

	public bool? ProvideReplacementLead { get; set; }

	public InspectionMethodType? InspectionMethod { get; set; }
}
