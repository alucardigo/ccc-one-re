namespace CCC.Touch.DomainObjects.Estimating;

public class ReportEstimateTotals
{
	public EstimateCalculation EstimateCalculation { get; private set; }

	public EstimateReportTotals EstimateTotals { get; private set; }

	public ReportEstimateTotals(EstimateReportTotals estimateTotals, EstimateCalculation estimateCalculation)
	{
		EstimateTotals = estimateTotals;
		EstimateCalculation = estimateCalculation;
	}
}
