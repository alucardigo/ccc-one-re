using System;
using CCC.Touch.DomainObjects.TotalLoss.Types;

namespace CCC.Touch.DomainObjects.TotalLoss;

public class TotalLossUserProfile
{
	public string UserId { get; set; }

	public string CompanyCode { get; set; }

	public string OfficeShortName { get; set; }

	public TotalLossConditionType ConditionAvailable { get; set; }

	public bool ConditionAvailableSpecified { get; set; }

	public short ConditionAvailableOrig { get; set; }

	public bool ConditionAvailableOrigSpecified { get; set; }

	public string ECACategoryType { get; set; }

	public string ECARatingType { get; set; }

	public TotalLossConditionCommentsType ConditionComments { get; set; }

	public bool ConditionCommentsSpecified { get; set; }

	public bool InputOnNewVehicles { get; set; }

	public bool InputOnNewVehiclesSpecified { get; set; }

	public bool InputOnOlderVehicles { get; set; }

	public bool InputOnOlderVehiclesSpecified { get; set; }

	public bool RefurbishmentAvailable { get; set; }

	public bool RefurbishmentAvailableSpecified { get; set; }

	public bool AllowInputOfSalvageInfo { get; set; }

	public bool AllowInputOfSalvageInfoSpecified { get; set; }

	public string ASPAPoolID { get; set; }

	public TotalLossSelection PrintVehicleHistory { get; set; }

	public bool PrintVehicleHistorySpecified { get; set; }

	public TotalLossSelection PrintVehicleRecalls { get; set; }

	public bool PrintVehicleRecallsSpecified { get; set; }

	public TotalLossSelection PrintPriceTrendsGraph { get; set; }

	public bool PrintPriceTrendsGraphSpecified { get; set; }

	public TotalLossPrePostTaxType PrePostTaxOption { get; set; }

	public bool PrePostTaxOptionSpecified { get; set; }

	public RequirementType LocatorServicePrompt { get; set; }

	public bool LocatorServicePromptSpecified { get; set; }

	public int LocatorPromptYears { get; set; }

	public bool LocatorPromptYearsSpecified { get; set; }

	public string SuperGroupCarsCode { get; set; }

	public string SuperGroupTrucksCode { get; set; }

	public int Region { get; set; }

	public bool RegionSpecified { get; set; }

	public bool ConditionDescFlag { get; set; }

	public bool ConditionDescFlagSpecified { get; set; }

	public TotalLossGenericConditionDescriptionType ConditionGenericDescFlag { get; set; }

	public bool ConditionGenericDescFlagSpecified { get; set; }

	public string UnUsed { get; set; }

	public DateTime LastUpdatedDate { get; set; }

	public bool LastUpdatedDateSpecified { get; set; }

	public bool QuickComUser { get; set; }

	public bool QuickComUserSpecified { get; set; }

	public TotalLossReturnResp ReturnResp { get; set; }

	public bool ReturnRespSpecified { get; set; }

	public int OldECARatingType { get; set; }

	public bool OldECARatingTypeSpecified { get; set; }

	public int OldECACategoryType { get; set; }

	public bool OldECACategoryTypeSpecified { get; set; }

	public TotalLossProductType ProductType { get; set; }

	public bool ProductTypeSpecified { get; set; }

	public TotalLossCalculationTaxType CalculationTaxType { get; set; }
}
