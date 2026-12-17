using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Estimating;

public class BlendRules
{
	[DataMember(Name = "carrierCode")]
	public string CarrierCode { get; set; }

	[DataMember(Name = "twoStageBlendPercentage")]
	public decimal TwoStageBlendPercentage { get; set; }

	[DataMember(Name = "threeStageBlendPercentage")]
	public decimal ThreeStageBlendPercentage { get; set; }

	[DataMember(Name = "isBlendPromptEnabled")]
	public bool IsBlendPromptEnabled { get; set; }

	public BlendRules()
	{
		TwoStageBlendPercentage = 0m;
		ThreeStageBlendPercentage = 0m;
		IsBlendPromptEnabled = true;
	}
}
