namespace CCC.Touch.DomainObjects.Rules;

public sealed class EstimateRules
{
	public PartDatabaseSelectRules PartDatabaseSelectRules { get; set; }

	public RefinishRules RefinishRules { get; set; }

	public TotalLossThresholdRules TotalLossThresholdRules { get; set; }

	public PriceAdjustmentRules PriceAdjustmentRules { get; set; }

	public LaborRules LaborRules { get; set; }

	public RatesUsageRules RatesUsageRules { get; set; }

	public TotalsRules TotalsRules { get; set; }

	public ReportRules ReportRules { get; set; }
}
