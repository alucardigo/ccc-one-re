using System.Collections.Generic;
using CCC.Touch.DomainObjects.Estimating;

namespace CCC.Touch.DomainObjects;

public sealed class RepairFacilityEstimatics
{
	public int RepairFacilityID { get; set; }

	public EstimateLaborPromptType AddForEdging { get; set; }

	public EstimateLaborPromptType AddForUnderside { get; set; }

	public EstimateLaborPromptType AddForInside { get; set; }

	public EstimateLaborPromptType BumperRefinish { get; set; }

	public EstimateLaborPromptType AimHeadlamps { get; set; }

	public EstimateLaborPromptType EvacuateAndRecharge { get; set; }

	public bool EnableAutoCompare { get; set; }

	public bool EnableAutoFillOnCompare { get; set; }

	public bool DisplayTotalLossThresholdWarnings { get; set; }

	public bool DisplayFrameSheet { get; set; }

	public bool RestrictPdrCoinSize { get; set; }

	public bool IncludeLaborHoursOnEstimateReport { get; set; }

	public bool UseEstimateHoursOnWorkOrderReport { get; set; }

	public EstimateSequenceType? EstimateSequence { get; set; }

	public List<BlendRules> BlendRules { get; set; } = new List<BlendRules>();

	public RepairFacilityEstimatics()
	{
		AddForEdging = EstimateLaborPromptType.AlwaysPrompt;
		AddForUnderside = EstimateLaborPromptType.AlwaysPrompt;
		AddForInside = EstimateLaborPromptType.AlwaysPrompt;
		BumperRefinish = EstimateLaborPromptType.YesDefault;
		AimHeadlamps = EstimateLaborPromptType.AlwaysPrompt;
		EvacuateAndRecharge = EstimateLaborPromptType.AlwaysPrompt;
		EstimateSequence = null;
	}

	public RepairFacilityEstimatics Clone()
	{
		return (RepairFacilityEstimatics)MemberwiseClone();
	}
}
