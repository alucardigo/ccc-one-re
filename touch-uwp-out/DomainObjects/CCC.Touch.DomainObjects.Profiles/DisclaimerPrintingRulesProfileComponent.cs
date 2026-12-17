using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Profiles;

public sealed class DisclaimerPrintingRulesProfileComponent
{
	public Dictionary<DisclaimerType, bool> DisclaimerOnDrpRules { get; set; }

	public Dictionary<EstimateReportType, bool> GeneralDisclaimerRules { get; set; }

	public Dictionary<EstimateReportType, bool> AlternatePartDisclaimerRules { get; set; }

	public Dictionary<EstimateReportType, bool> RecycledPartDisclaimerRules { get; set; }

	public Dictionary<EstimateReportType, bool> MotorDisclaimerRules { get; set; }

	public Dictionary<EstimateReportType, bool> PrincipalDisclaimerRules { get; set; }

	public Dictionary<EstimateReportType, bool> StateAftermarketDisclaimerRules { get; set; }

	public Dictionary<EstimateReportType, bool> StateGeneralDisclaimerRules { get; set; }

	public DisclaimerSourceType PrimaryAftermarketDisclaimerSource { get; set; }

	public DisclaimerSourceType SecondaryAftermarketDisclaimerSource { get; set; }

	public DisclaimerPrintingRulesProfileComponent()
	{
		DisclaimerOnDrpRules = new Dictionary<DisclaimerType, bool>();
		GeneralDisclaimerRules = new Dictionary<EstimateReportType, bool>();
		AlternatePartDisclaimerRules = new Dictionary<EstimateReportType, bool>();
		RecycledPartDisclaimerRules = new Dictionary<EstimateReportType, bool>();
		MotorDisclaimerRules = new Dictionary<EstimateReportType, bool>();
		PrincipalDisclaimerRules = new Dictionary<EstimateReportType, bool>();
		StateAftermarketDisclaimerRules = new Dictionary<EstimateReportType, bool>();
		StateGeneralDisclaimerRules = new Dictionary<EstimateReportType, bool>();
		PrimaryAftermarketDisclaimerSource = DisclaimerSourceType.VehicleOwnerState;
		SecondaryAftermarketDisclaimerSource = DisclaimerSourceType.RepairFacilityState;
	}
}
