namespace CCC.Touch.DomainObjects.Estimating.Advisor;

public class AdvisorReportTotals
{
	public decimal LaborHours { get; set; }

	public decimal NetAmount { get; set; }

	public decimal SupplementAmount { get; set; }

	public decimal Variance { get; set; }

	public int Score { get; set; }

	public int HighestRuleScore { get; set; }

	public int EstLines { get; set; }

	public int NumErrorLines { get; set; }

	public decimal RuleValue { get; set; }
}
