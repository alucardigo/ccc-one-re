using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects;

public enum ClientUrlType : short
{
	[Display(Name = "helpWeb")]
	HelpWeb = 1,
	[Display(Name = "trainingHelpWeb")]
	TrainingHelp = 2,
	[Display(Name = "reportProblemUrl")]
	ReportProblem = 3,
	[Display(Name = "motorSelectlineBaseUrl")]
	MotorSelectlineBase = 4,
	[Display(Name = "procurementService")]
	ProcurementService = 5,
	[Display(Name = "procurementServiceServer")]
	ProcurementServiceServer = 6,
	[Display(Name = "procurementHelpWeb")]
	ProcurementHelp = 7,
	[Display(Name = "openShopHelpWeb")]
	OpenShopHelp = 8,
	[Display(Name = "portalLandingPageUrl")]
	PortalLandingPage = 9,
	[Display(Name = "estimaticIndicatorsDashboardUrl")]
	EstimaticIndicatorsDashboard = 10,
	[Display(Name = "adpDmsCustomerSearchUrl")]
	AdpDmsCustomerSearch = 11,
	[Display(Name = "adpDmsVehicleSearchUrl")]
	AdpDmsVehicleSearch = 12,
	[Display(Name = "adpDmsCustomerVehicleSearchExtractUrl")]
	AdpDmsCustomerVehicleSearchExtract = 13,
	[Display(Name = "adpDmsServiceRepairOrderServiceUrl")]
	AdpDmsServiceRepairOrderService = 14,
	[Display(Name = "adpDmsServiceRepairOrderDetailExtractUrl")]
	AdpDmsServiceRepairOrderDetailExtract = 15,
	[Display(Name = "adpDmsVehicleSaveServiceUrl")]
	AdpDmsVehicleSaveService = 16,
	[Display(Name = "adpDmsCustomerSaveServiceUrl")]
	AdpDmsCustomerSaveService = 17,
	[Display(Name = "techSupportChatUrl")]
	TechSupportChat = 18,
	[Display(Name = "oeConnectionUrl")]
	OeConnectionUrl = 25,
	[Display(Name = "oeConnectionSipQuoteUrl")]
	OeConnectionSipQuoteUrl = 26,
	[Display(Name = "oeConnectionSipAccessTokenUrl")]
	OeConnectionSipAccessTokenUrl = 28,
	[Display(Name = "touchMotorSelectlineBaseUrl")]
	MotorSelectlineByContentBase = 33,
	[Display(Name = "oemRecallSipUrl")]
	OemRecallSipUrl = 39,
	[Display(Name = "SecureShareRFWebsiteUrl")]
	SecureShareRFWebsiteUrl = 49,
	[Display(Name = "kpiMobileViewUrl")]
	KpiMobileView = 50,
	[Display(Name = "oeConnectionGetPartPricesUrl")]
	OeConnectionGetPartPricesUrl = 60,
	[Display(Name = "oeConnectionCreateQuoteUrl")]
	OeConnectionCreateQuoteUrl = 61,
	[Display(Name = "oeConnectionGetEstimateUrl")]
	OeConnectionGetEstimateUrl = 62,
	[Display(Name = "rfAuthenticationUrl")]
	RfAuthenticationUrl = 82,
	[Display(Name = "rfProfilesUrl")]
	RfProfilesUrl = 83,
	[Display(Name = "motorUnabridgedRepairMethodsBase")]
	MotorUnabridgedRepairMethodsBase = 123,
	[Display(Name = "dmsSettingsUrl")]
	DmsSettingsUrl = 171
}
