using System;
using CCC.Touch.DomainObjects.Workfile;

namespace CCC.Touch.DomainObjects.Insurance;

public class InsurancePolicy
{
	public string PolicyNumber { get; set; }

	public string PolicySuffix { get; set; }

	public decimal? DeductibleAmount { get; set; }

	public InsuranceDeductibleType? DeductibleType { get; set; }

	public decimal? DeductibleCreditAmount { get; set; }

	public bool? ReplacementCostOption { get; set; }

	public DateTime? ExpirationDate { get; set; }

	public string Endorsement { get; set; }

	public Note Note { get; set; }

	public string UnderwritingCompanyName { get; set; }

	public InsuranceAgent Agent { get; set; }

	public CoverageIndicator CoverageIndicator { get; set; }

	public InsurancePolicy()
	{
		Note = new Note();
		Agent = new InsuranceAgent();
	}
}
