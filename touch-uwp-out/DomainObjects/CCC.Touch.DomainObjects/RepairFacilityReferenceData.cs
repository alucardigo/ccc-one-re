using System;
using CCC.Touch.DomainObjects.Contacts;

namespace CCC.Touch.DomainObjects;

public sealed class RepairFacilityReferenceData : ConfigurableListBase, IKeyable<int>, IComparable<RepairFacilityReferenceData>, IActive
{
	public readonly ContactAddress Address = new ContactAddress();

	public readonly ContactPhoneCollection PhoneNumbers = new ContactPhoneCollection();

	public bool DisableCreateRepairOrder { get; set; }

	public RepairFacilityCustomerCommunication RepairFacilityCustomerCommunication { get; set; }

	public int ID { get; set; }

	public string Number { get; set; }

	public override string Name { get; set; }

	public string LicenseNumber { get; set; }

	public string PrimaryEmail { get; set; }

	public RepairOrderNumberingScheme RepairOrderNumberingScheme { get; set; }

	public string SmsaNumber { get; set; }

	public string FederalEpaNumber { get; set; }

	public string BusinessLicenseNumber { get; set; }

	public string CompanySlogan { get; set; }

	public string FederalIDNumber { get; set; }

	public string StateIDNumber { get; set; }

	public string ResaleNumber { get; set; }

	public string StateEpaNumber { get; set; }

	public string Bar { get; set; }

	public RepairOrderNumberingScheme JobNumberingScheme { get; set; }

	public bool HideAssignedHoursOnWorkOrder { get; set; }

	public bool HideSubletLinesOnWorkOrder { get; set; }

	public bool ShowLaborAsUnits { get; set; }

	public RepairFacilityEstimatics Estimatics { get; set; }

	public int TimezoneId { get; set; }

	public bool? AdpDmsEnabled { get; set; }

	public bool? AdpDmsRetrieveCustomerVehicle { get; set; }

	public bool? AdpDmsSendPartsAndLaborDetail { get; set; }

	public bool? AdpDmsRetrievePartStatus { get; set; }

	public string AdpDmsDealerID { get; set; }

	public bool OverrideCOTaxRates { get; set; }

	public override bool IsActive => true;

	public bool? DisplayWebViewUrlOnPrintouts { get; set; }

	public bool? IsShopfinderReviewsEnabled { get; set; }

	public string CarwiseShopUrl { get; set; }

	public bool? ShareWebviewViaConsumerMessages { get; set; }

	public bool DisableCheckoutClientFeature { get; set; }

	public bool SyncProfilesEnabled { get; set; }

	public int Key => ID;

	public RepairFacilityReferenceData()
	{
		Estimatics = new RepairFacilityEstimatics();
		RepairFacilityCustomerCommunication = new RepairFacilityCustomerCommunication();
	}

	public RepairFacilityReferenceData(RepairFacilityReferenceData repairFacilityReferenceData, RepairFacilityEstimatics estimatics)
	{
		populateFromRepairFacilityReferenceData(repairFacilityReferenceData);
		populateFromRepairFacilityEstimatics(estimatics);
	}

	public RepairFacilityReferenceData(LocationData repairFacility, RepairFacilityEstimatics estimatics)
	{
		populateFromRepairFacility(repairFacility);
		populateFromRepairFacilityEstimatics(estimatics);
	}

	private void populateFromRepairFacility(LocationData repairFacility)
	{
		ID = repairFacility.RepairFacilityID;
		Number = repairFacility.Number;
		Name = repairFacility.Name;
		LicenseNumber = repairFacility.LicenseNumber;
		PrimaryEmail = repairFacility.PrimaryEmail;
		RepairOrderNumberingScheme = repairFacility.RepairOrderNumberingScheme;
		SmsaNumber = repairFacility.SmsaNumber;
		FederalEpaNumber = repairFacility.FederalEpaNumber;
		BusinessLicenseNumber = repairFacility.BusinessLicenseNumber;
		CompanySlogan = repairFacility.CompanySlogan;
		FederalIDNumber = repairFacility.FederalIDNumber;
		StateIDNumber = repairFacility.StateIDNumber;
		ResaleNumber = repairFacility.ResaleNumber;
		StateEpaNumber = repairFacility.Epa;
		Bar = repairFacility.Bar;
		JobNumberingScheme = repairFacility.JobNumberingScheme;
		HideAssignedHoursOnWorkOrder = repairFacility.HideAssignedHoursOnWorkOrder;
		TimezoneId = repairFacility.TimezoneId;
		ShowLaborAsUnits = repairFacility.ShowLaborAsUnits;
		AdpDmsEnabled = repairFacility.AdpDmsEnabled;
		AdpDmsRetrieveCustomerVehicle = repairFacility.AdpDmsRetrieveCustomerVehicle;
		AdpDmsSendPartsAndLaborDetail = repairFacility.AdpDmsSendPartsAndLaborDetail;
		AdpDmsRetrievePartStatus = repairFacility.AdpDmsRetrievePartStatus;
		AdpDmsDealerID = repairFacility.AdpDmsDealerID;
		OverrideCOTaxRates = repairFacility.OverrideCOTaxRates ?? false;
		repairFacility.Address.Copy(Address);
		repairFacility.PhoneNumbers.Copy(PhoneNumbers);
	}

	private void populateFromRepairFacilityReferenceData(RepairFacilityReferenceData repairFacilityReferenceData)
	{
		ID = repairFacilityReferenceData.ID;
		Number = repairFacilityReferenceData.Number;
		Name = repairFacilityReferenceData.Name;
		LicenseNumber = repairFacilityReferenceData.LicenseNumber;
		PrimaryEmail = repairFacilityReferenceData.PrimaryEmail;
		RepairOrderNumberingScheme = repairFacilityReferenceData.RepairOrderNumberingScheme;
		SmsaNumber = repairFacilityReferenceData.SmsaNumber;
		FederalEpaNumber = repairFacilityReferenceData.FederalEpaNumber;
		BusinessLicenseNumber = repairFacilityReferenceData.BusinessLicenseNumber;
		CompanySlogan = repairFacilityReferenceData.CompanySlogan;
		FederalIDNumber = repairFacilityReferenceData.FederalIDNumber;
		StateIDNumber = repairFacilityReferenceData.StateIDNumber;
		ResaleNumber = repairFacilityReferenceData.ResaleNumber;
		StateEpaNumber = repairFacilityReferenceData.StateEpaNumber;
		Bar = repairFacilityReferenceData.Bar;
		JobNumberingScheme = repairFacilityReferenceData.JobNumberingScheme;
		HideAssignedHoursOnWorkOrder = repairFacilityReferenceData.HideAssignedHoursOnWorkOrder;
		TimezoneId = repairFacilityReferenceData.TimezoneId;
		ShowLaborAsUnits = repairFacilityReferenceData.ShowLaborAsUnits;
		AdpDmsEnabled = repairFacilityReferenceData.AdpDmsEnabled;
		AdpDmsRetrieveCustomerVehicle = repairFacilityReferenceData.AdpDmsRetrieveCustomerVehicle;
		AdpDmsSendPartsAndLaborDetail = repairFacilityReferenceData.AdpDmsSendPartsAndLaborDetail;
		AdpDmsRetrievePartStatus = repairFacilityReferenceData.AdpDmsRetrievePartStatus;
		AdpDmsDealerID = repairFacilityReferenceData.AdpDmsDealerID;
		DisableCreateRepairOrder = repairFacilityReferenceData.DisableCreateRepairOrder;
		CarwiseShopUrl = repairFacilityReferenceData.CarwiseShopUrl;
		DisplayWebViewUrlOnPrintouts = repairFacilityReferenceData.DisplayWebViewUrlOnPrintouts;
		IsShopfinderReviewsEnabled = repairFacilityReferenceData.IsShopfinderReviewsEnabled;
		ShareWebviewViaConsumerMessages = repairFacilityReferenceData.ShareWebviewViaConsumerMessages;
		repairFacilityReferenceData.Address.Copy(Address);
		repairFacilityReferenceData.PhoneNumbers.Copy(PhoneNumbers);
	}

	private void populateFromRepairFacilityEstimatics(RepairFacilityEstimatics repairFacilityEstimatics)
	{
		Estimatics = new RepairFacilityEstimatics();
		if (repairFacilityEstimatics != null)
		{
			Estimatics.RepairFacilityID = repairFacilityEstimatics.RepairFacilityID;
			Estimatics.AddForEdging = repairFacilityEstimatics.AddForEdging;
			Estimatics.AddForUnderside = repairFacilityEstimatics.AddForUnderside;
			Estimatics.AddForInside = repairFacilityEstimatics.AddForInside;
			Estimatics.BumperRefinish = repairFacilityEstimatics.BumperRefinish;
			Estimatics.AimHeadlamps = repairFacilityEstimatics.AimHeadlamps;
			Estimatics.EvacuateAndRecharge = repairFacilityEstimatics.EvacuateAndRecharge;
			Estimatics.EnableAutoCompare = repairFacilityEstimatics.EnableAutoCompare;
			Estimatics.EnableAutoFillOnCompare = repairFacilityEstimatics.EnableAutoFillOnCompare;
			Estimatics.DisplayTotalLossThresholdWarnings = repairFacilityEstimatics.DisplayTotalLossThresholdWarnings;
			Estimatics.DisplayFrameSheet = repairFacilityEstimatics.DisplayFrameSheet;
			Estimatics.RestrictPdrCoinSize = repairFacilityEstimatics.RestrictPdrCoinSize;
			Estimatics.IncludeLaborHoursOnEstimateReport = repairFacilityEstimatics.IncludeLaborHoursOnEstimateReport;
			Estimatics.UseEstimateHoursOnWorkOrderReport = repairFacilityEstimatics.UseEstimateHoursOnWorkOrderReport;
			Estimatics.EstimateSequence = repairFacilityEstimatics.EstimateSequence;
			if (repairFacilityEstimatics.BlendRules != null)
			{
				Estimatics.BlendRules.AddRange(repairFacilityEstimatics.BlendRules);
			}
		}
	}

	public int CompareTo(RepairFacilityReferenceData other)
	{
		return ID.CompareTo(other.ID);
	}
}
