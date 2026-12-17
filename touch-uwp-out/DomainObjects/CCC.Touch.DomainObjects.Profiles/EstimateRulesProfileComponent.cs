using CCC.Touch.DomainObjects.Rules;

namespace CCC.Touch.DomainObjects.Profiles;

public sealed class EstimateRulesProfileComponent : IDefaultingProfileComponent<EstimateRulesProfileComponent>
{
	public PartDatabaseSelectRules PartDatabaseSelectRules { get; set; }

	public RefinishRules RefinishRules { get; set; }

	public TotalLossThresholdRules TotalLossThresholdRules { get; set; }

	public PriceAdjustmentRules PriceAdjustmentRules { get; set; }

	public LaborRules LaborRules { get; set; }

	public RatesUsageRules RatesUsageRules { get; set; }

	public TotalsRules TotalsRules { get; set; }

	public ReportRules ReportRules { get; set; }

	public EstimateRulesProfileComponent()
	{
		LaborRules = new LaborRules();
		PartDatabaseSelectRules = new PartDatabaseSelectRules();
		RefinishRules = new RefinishRules();
		TotalLossThresholdRules = new TotalLossThresholdRules();
		PriceAdjustmentRules = new PriceAdjustmentRules();
		RatesUsageRules = new RatesUsageRules();
		TotalsRules = new TotalsRules();
		ReportRules = new ReportRules();
	}

	public EstimateRulesProfileComponent SetDefaults()
	{
		if (PartDatabaseSelectRules.AftermarketPartSelectionCriteriaCollection.Count == 0)
		{
			PartDatabaseSelectRules.AftermarketPartSelectionCriteriaCollection.FillDefaults();
		}
		return this;
	}
}
