namespace CCC.Touch.DomainObjects.Estimating.Advisor;

public class AdvisorReportRule
{
	public string Description { get; set; }

	public int Score { get; set; }

	public int EstimateLineNumber { get; set; }

	public int EstimateEntryNo { get; set; }

	public decimal RuleValue { get; set; }

	public string Actual { get; set; }

	public string Allowable { get; set; }

	public string Variance { get; set; }

	public AdvisorReportPartsInfo AdvisorReportPartsInfo { get; set; }
}
