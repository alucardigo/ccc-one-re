using System;
using CCC.Touch.DomainObjects.Workfile;

namespace CCC.Touch.DomainObjects.Insurance;

public class InsuranceData
{
	public InsuranceCompany InsuranceCompany { get; set; }

	public ClaimOffice ClaimOffice { get; set; }

	public IndependentAppraiserOffice IndependentAppraiserOffice { get; set; }

	public AffiliateCompany AffiliateCompany { get; set; }

	public string ClaimNumber { get; set; }

	public string ClaimReferenceID { get; set; }

	public DateTime? DateAssigned { get; set; }

	public EstimatorNotes EstimatorNotes { get; set; }

	public string ExternalSystemIdentifier { get; set; }

	public string AssociatedNotesFilename { get; set; }

	public AssignmentType AssignmentType { get; set; }

	public string EchoField { get; set; }

	public string JobNumber { get; set; }

	public long? DRPLogNumber { get; set; }

	public bool? RepairStatusRequired { get; set; }

	public string IAFileID { get; set; }

	public decimal? InsurerPrepaidAmount { get; set; }

	public ClaimInformationEstimator Estimator { get; set; }

	public ClaimInformationAdjuster Adjuster { get; set; }

	public IndependentAppraiser IndependentAppraiser { get; set; }

	public AuthorizedToPay? AuthorizedToPay { get; set; }
}
