using System;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects.Estimating.Advisor;

public class AdvisorReport : ITrackable
{
	public Guid ClientID { get; set; }

	public TrackableFlag TrackingFlag { get; set; }

	public AdvisorReportAdjuster Adjuster { get; set; }

	public AdvisorReportClaim Claim { get; set; }

	public AdvisorReportData ReportData { get; set; }

	public AdvisorReportClaimOffice ClaimOffice { get; set; }

	public AdvisorReportEstimator Estimator { get; set; }

	public AdvisorReportInspectionLocation InspectionLocation { get; set; }

	public AdvisorReportOwner Owner { get; set; }

	public AdvisorReportRepairFacility RepairFacility { get; set; }

	public AdvisorReportRules Rules { get; set; }

	public AdvisorReportTotals Totals { get; set; }

	public AdvisorReportVehicle Vehicle { get; set; }

	public AdvisorReport()
	{
		ClientID = Guid.NewGuid();
	}
}
