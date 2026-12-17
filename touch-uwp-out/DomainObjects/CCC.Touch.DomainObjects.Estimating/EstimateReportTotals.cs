namespace CCC.Touch.DomainObjects.Estimating;

public sealed class EstimateReportTotals : EstimateTotals
{
	public decimal MiscTotalWithoutPdr { get; set; }

	public decimal PdrStandard { get; set; }

	public decimal PdrMiscTaxed { get; set; }

	public decimal PdrMiscNonTaxed { get; set; }

	public decimal PartsTotalWithoutPdr { get; set; }

	public decimal PolicyDeductibleAmount { get; set; }
}
