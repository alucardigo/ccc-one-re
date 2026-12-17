using CCC.Touch.DomainObjects.Profiles;

namespace CCC.Touch.DomainObjects.Insurance;

public class WorkfileRules
{
	public bool AllowDeletionOfNonEOR { get; set; }

	public bool SettleEqualsNetSettle { get; set; }

	public bool SendWfAtSettled { get; set; }

	public bool CreateEORSORReport { get; set; }

	public bool CreateUPDReport { get; set; }

	public bool SendUPDWithEORSOR { get; set; }

	public bool CreateClaimSummaryReport { get; set; }

	public bool SendClaimSummaryAtInspected { get; set; }

	public bool SendClaimSummaryAtSettled { get; set; }

	public bool SupportsInterfaceForSystmEvnts { get; set; }

	public bool SupportsInterfaceForPredefEvnts { get; set; }

	public bool SendWfWithoutAsgnmnt { get; set; }

	public bool ReviewEORPriorToSending { get; set; }

	public bool ReviewUPDPriorToSending { get; set; }

	public bool ReviewClaimSummaryPriorToSending { get; set; }

	public bool ImagesRequiredToLockEstimate { get; set; }

	public bool? SendImages { get; set; }

	public bool ImagesAllowedOnPrelimEstimate { get; set; }

	public bool ImagesOnNonDRPFiles { get; set; }

	public bool AllowRetrievalOfRpsData { get; set; }

	public string CompanyToAppearFirst { get; set; }

	public SalvageValueType? NetSalvageValue { get; set; }

	public DoneState? MaxDoneState { get; set; }

	public long LinesPerPageOnPrintFiles { get; set; }

	public long PrintedLinesPerPage { get; set; }

	public bool CreateRPDReport { get; set; }

	public bool SendRPDWithEORSOR { get; set; }

	public bool ReviewRPDPriorToSending { get; set; }

	public bool EnableWorkType { get; set; }

	public bool AllowWorkTypeConversion { get; set; }

	public bool EstimatesRequiredForEstimatingUnits { get; set; }

	public long MaxWorkfileSize { get; set; }

	public bool EnableReleaseWorkfile { get; set; }

	public bool GetSalvageValues { get; set; }

	public bool EnableVIS { get; set; }

	public bool CreateSalvageAssignment { get; set; }

	public string GlassVendorCode { get; set; }

	public WorkfileRules(ProfileRulesProfileComponent insProfileRulesComponent)
	{
		if (insProfileRulesComponent == null)
		{
			return;
		}
		AllowDeletionOfNonEOR = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.AllowDeletionOfNonEorWorkfile, defaultValue: false);
		SettleEqualsNetSettle = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.NegotiatedSettlementMustEqualNetSettlement, defaultValue: false);
		SendWfAtSettled = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.SendWorkfileAtSettled, defaultValue: false);
		CreateEORSORReport = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.CreateEorSorReport, defaultValue: false);
		CreateUPDReport = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.CreateUnrelatedPriorDamageReport, defaultValue: false);
		SendUPDWithEORSOR = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.SendUnrelatedPriorDamageReportWithEveryEorSor, defaultValue: false);
		CreateClaimSummaryReport = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.CreateClaimSummaryReport, defaultValue: false);
		SendClaimSummaryAtInspected = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.SendClaimSummaryReportWhenInspected, defaultValue: false);
		SendClaimSummaryAtSettled = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.SendClaimSummaryReportWhenSettled, defaultValue: false);
		SupportsInterfaceForSystmEvnts = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.SystemGeneratedEventInterfaces, defaultValue: false);
		SupportsInterfaceForPredefEvnts = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.PredefinedEventInterfaces, defaultValue: false);
		SendWfWithoutAsgnmnt = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.SendWorkfileWithoutAssignment, defaultValue: false);
		ReviewEORPriorToSending = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.ReviewEorSorReportPriorToSendingToInsuranceCompany, defaultValue: false);
		ReviewUPDPriorToSending = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.ReviewUnrelatedPriorDamageReportBeforeSendingToInsuranceCompany, defaultValue: false);
		ReviewClaimSummaryPriorToSending = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.ReviewClaimSummaryReportPriorToSendingToInsuranceCompany, defaultValue: false);
		ImagesRequiredToLockEstimate = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.ImagesRequiredForAllWorkfiles, defaultValue: false);
		SendImages = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.SendImages, defaultValue: false);
		ImagesAllowedOnPrelimEstimate = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.AllowImagesToBeSentForPreliminaryEstimates, defaultValue: false);
		ImagesOnNonDRPFiles = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.SendImagesForNonDrpFiles, defaultValue: false);
		AllowRetrievalOfRpsData = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.AllowRetrievalOfRpsData, defaultValue: false);
		string ruleValueOrDefault = insProfileRulesComponent.GetRuleValueOrDefault<string>(ProfileRules.NetSalvageValue);
		if (!string.IsNullOrWhiteSpace(ruleValueOrDefault))
		{
			if (ruleValueOrDefault.ToUpper() == "ASV")
			{
				NetSalvageValue = SalvageValueType.ASV;
			}
			else if (ruleValueOrDefault.ToUpper() == "BID")
			{
				NetSalvageValue = SalvageValueType.BID;
			}
		}
		else
		{
			NetSalvageValue = SalvageValueType.ASV;
		}
		MaxDoneState = DoneState.INSPECTED;
		CreateRPDReport = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.CreateRelatedPriorDamageReport, defaultValue: false);
		SendRPDWithEORSOR = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.SendRelatedPriorDamageReportWithEveryEorSor, defaultValue: false);
		ReviewRPDPriorToSending = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.ReviewRelatedPriorDamageReportBeforeSendingToInsuranceCompany, defaultValue: false);
		EnableWorkType = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.AssignmentTypeIndicator, defaultValue: false);
		AllowWorkTypeConversion = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.AllowAssignmentTypeConversion, defaultValue: false);
		EstimatesRequiredForEstimatingUnits = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.EstimateRequiredForEstimatingUnits, defaultValue: false);
		MaxWorkfileSize = insProfileRulesComponent.GetRuleValueOrDefaultAsLong(ProfileRules.MaximumWorkfileSize) ?? 0;
		EnableReleaseWorkfile = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.EnableReleaseWorkfile, defaultValue: false);
		GetSalvageValues = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.EnableTotalVsRepair, defaultValue: false);
		EnableVIS = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.EnableVehicleIdentitySolutions, defaultValue: false);
		CreateSalvageAssignment = insProfileRulesComponent.GetRuleValueOrDefault(ProfileRules.EnableSalvageAssignment, defaultValue: false);
		GlassVendorCode = insProfileRulesComponent.GetRuleValueOrDefault<string>(ProfileRules.GlassVendorCode);
	}

	public WorkfileRules()
	{
	}
}
