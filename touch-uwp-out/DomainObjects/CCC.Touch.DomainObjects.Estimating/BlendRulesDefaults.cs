namespace CCC.Touch.DomainObjects.Estimating;

public static class BlendRulesDefaults
{
	public static BlendRules DefaultBlendRules => new BlendRules
	{
		TwoStageBlendPercentage = 0.5m,
		ThreeStageBlendPercentage = 0.7m,
		IsBlendPromptEnabled = false
	};

	public static BlendRules ErrorBlendRules => new BlendRules
	{
		CarrierCode = null,
		TwoStageBlendPercentage = 0m,
		ThreeStageBlendPercentage = 0m,
		IsBlendPromptEnabled = true
	};
}
