using System.Threading.Tasks;
using CCC.Touch.DomainObjects.Profiles;
using CCC.Touch.DomainObjects.Rules;

namespace CCC.Touch.Estimating.Views.Workfile.Services.EstimatingService;

public static class EstimateRulesProfileComponentExtensions
{
	public static async Task<EstimateRules> AsEstimateRules(this EstimateRulesProfileComponent estimateRulesProfileComponent)
	{
		EstimateRules estimateRules = new EstimateRules();
		EstimateRules estimateRules2 = estimateRules;
		estimateRules2.PartDatabaseSelectRules = await estimateRulesProfileComponent.PartDatabaseSelectRules.CloneAsync();
		estimateRules.RefinishRules = estimateRulesProfileComponent.RefinishRules.Clone();
		EstimateRules estimateRules3 = estimateRules;
		estimateRules3.TotalLossThresholdRules = await estimateRulesProfileComponent.TotalLossThresholdRules.CloneAsync();
		estimateRules.PriceAdjustmentRules = estimateRulesProfileComponent.PriceAdjustmentRules.Clone();
		estimateRules.LaborRules = estimateRulesProfileComponent.LaborRules.Clone();
		estimateRules.RatesUsageRules = estimateRulesProfileComponent.RatesUsageRules.Clone();
		estimateRules.TotalsRules = estimateRulesProfileComponent.TotalsRules.Clone();
		estimateRules.ReportRules = estimateRulesProfileComponent.ReportRules.Clone();
		return estimateRules;
	}
}
