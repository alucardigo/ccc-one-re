using System.Collections.Generic;

namespace CCC.Touch.Estimating.Services;

public static class UserSettingNames
{
	public static readonly HashSet<string> UserSettings;

	public const string ProfilesRetrieved = "ProfilesRetrieved";

	public const string RfProfilesReset = "RfProfilesReset";

	public const string LastLocationId = "LastLocationId";

	public const string LocationServiceWriters = "LocationServiceWriters";

	public const string ProfilesLastUpdateCheck = "ProfilesLastUpdateCheck";

	public const string IsFirstTimeUseComplete = "IsFirstTimeUseComplete";

	public const string WhatsNewVersion = "WhatsNewVersion";

	public const string WhatsNewFeatureGuids = "WhatsNewFeatureGuids";

	public const string LastHubDashboard = "LastHubDashboard";

	public const string AllowPhotoTimestamp = "AllowPhotoTimestamp";

	public const string IsShoppingMarginVisible = "IsShoppingMarginVisible";

	public const string IsCurrentEstimatorOnlySearch = "IsCurrentEstimatorOnlySearch";

	public const string AllowRecycledShopping = "AllowRecycledShopping";

	public const string EnableFrameRateCounter = "EnableFrameRateCounter";

	public const string IsBindingTracingEnabled = "IsBindingTracingEnabled";

	public const string EnableRedrawRegions = "EnableRedrawRegions";

	public const string IsOverdrawHeatMapEnabled = "IsOverdrawHeatMapEnabled";

	public const string IsOecDebugEnabled = "IsOecDebugEnabled";

	public const string OecExcludeVinOverride = "OecExcludeVinOverride";

	public const string OecExcludeMileageOverride = "OecExcludeMileageOverride";

	public const string OecExcludeStateOverride = "OecExcludeStateOverride";

	public const string OecInsuranceCompanyCode = "OecInsuranceCompanyCode";

	public const string IsAvidDebugEnabled = "IsAvidDebugEnabled";

	public const string ProductionScheduleEstimatorFilterName = "ProductionScheduleEstimatorFilterName";

	public const string IsFirstTimeFastIdComplete = "IsFirstTimeQrCodeScanningComplete";

	public const string ShowUnabridgedRepairMethodsUrl = "ShowUnabridgedRepairMethodsUrl";

	static UserSettingNames()
	{
		UserSettings = new HashSet<string>();
		UserSettings.Add("ProfilesRetrieved");
		UserSettings.Add("RfProfilesReset");
		UserSettings.Add("LastLocationId");
		UserSettings.Add("LocationServiceWriters");
		UserSettings.Add("ProfilesLastUpdateCheck");
		UserSettings.Add("IsFirstTimeUseComplete");
		UserSettings.Add("WhatsNewVersion");
		UserSettings.Add("WhatsNewFeatureGuids");
		UserSettings.Add("LastHubDashboard");
		UserSettings.Add("AllowPhotoTimestamp");
		UserSettings.Add("IsShoppingMarginVisible");
		UserSettings.Add("IsCurrentEstimatorOnlySearch");
		UserSettings.Add("AllowRecycledShopping");
		UserSettings.Add("EnableFrameRateCounter");
		UserSettings.Add("IsBindingTracingEnabled");
		UserSettings.Add("EnableRedrawRegions");
		UserSettings.Add("IsOverdrawHeatMapEnabled");
		UserSettings.Add("IsOecDebugEnabled");
		UserSettings.Add("OecExcludeVinOverride");
		UserSettings.Add("OecExcludeMileageOverride");
		UserSettings.Add("OecExcludeStateOverride");
		UserSettings.Add("OecInsuranceCompanyCode");
		UserSettings.Add("IsAvidDebugEnabled");
		UserSettings.Add("ProductionScheduleEstimatorFilterName");
		UserSettings.Add("IsFirstTimeQrCodeScanningComplete");
		UserSettings.Add("ShowUnabridgedRepairMethodsUrl");
		UserSettings.Add("AdvisorViewCloseIndicator");
		UserSettings.Add("PhotoDetailViewCloseIndicator");
		UserSettings.Add("EstimatePropertiesViewCloseIndicator");
		UserSettings.Add("EstimateLinePropertiesViewCloseIndicator");
		UserSettings.Add("SystemLogViewCloseIndicator");
		UserSettings.Add("WorkfileDocumentViewCloseIndicator");
		UserSettings.Add("HubViewSearchIndicator");
		UserSettings.Add("ContactsOpenBottomAppBarIndicator");
		UserSettings.Add("ShowProductionScheduleHelpIndicator");
		UserSettings.Add("ShowKpiHelpIndicator");
		UserSettings.Add("VehicleOpenBottomAppBarIndicator");
		UserSettings.Add("PhotosOpenBottomAppBarIndicator");
		UserSettings.Add("TotalsOpenBottomAppBarIndicator");
		UserSettings.Add("OptionsOpenBottomAppBarIndicator");
		UserSettings.Add("EventsOpenBottomAppBarIndicator");
		UserSettings.Add("RatesOpenBottomAppBarIndicator");
		UserSettings.Add("ShopShoppingMarginHelpIndicator");
		UserSettings.Add("PriorDamageNotesCloseIndicator");
		UserSettings.Add("ImpactNotesCloseIndicator");
		UserSettings.Add("OpenTopAppBarIndicator");
		UserSettings.Add("ShowProductionScheduleSortIndicator");
	}
}
