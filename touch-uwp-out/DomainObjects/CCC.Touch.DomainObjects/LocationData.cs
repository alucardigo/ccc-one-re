using System;
using System.Collections.Generic;
using System.Diagnostics;
using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.Contacts;
using CCC.Touch.DomainObjects.Worker;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

[DataContract(Name = "ld")]
public sealed class LocationData
{
	private string _name;

	private string _number;

	private string _licenseNumber;

	private string _dba;

	private string _webAddress;

	private string _companySlogan;

	private string _federalIDNumber;

	private string _stateIDNumber;

	private string _resaleNumber;

	private string _bar;

	private string _epa;

	private string _franchiseID;

	private string _primaryEmail;

	private string _repairOrderFooter;

	private string _finalBillFooter;

	[DataMember(Name = "id")]
	public int RepairFacilityID { get; set; }

	[DataMember(Name = "sw")]
	public List<WorkerSimple> ServiceWriters { get; set; }

	[DataMember(Name = "n")]
	public string Number
	{
		[DebuggerStepThrough]
		get
		{
			return _number;
		}
		set
		{
			Guard.AssertIsValidString("Number", value, 0, 50, isNullValid: true);
			_number = value;
		}
	}

	[DataMember(Name = "nm")]
	public string Name
	{
		[DebuggerStepThrough]
		get
		{
			return _name;
		}
		set
		{
			Guard.AssertIsValidString("Name", value, 1, 50);
			_name = value;
		}
	}

	[DataMember(Name = "pn")]
	public ContactPhoneCollection PhoneNumbers { get; set; }

	[DataMember(Name = "ad")]
	public ContactAddress Address { get; set; }

	[DataMember(Name = "ln")]
	public string LicenseNumber
	{
		[DebuggerStepThrough]
		get
		{
			return _licenseNumber;
		}
		set
		{
			Guard.AssertIsValidString("LicenseNumber", value, 1, 20);
			_licenseNumber = value;
		}
	}

	[DataMember(Name = "dba")]
	public string Dba
	{
		[DebuggerStepThrough]
		get
		{
			return _dba;
		}
		set
		{
			Guard.AssertIsValidString("Dba", value, 0, 50, isNullValid: true);
			_dba = value;
		}
	}

	[DataMember(Name = "wa")]
	public string WebAddress
	{
		[DebuggerStepThrough]
		get
		{
			return _webAddress;
		}
		set
		{
			Guard.AssertIsValidString("WebAddress", value, 0, 250, isNullValid: true);
			_webAddress = value;
		}
	}

	[DataMember(Name = "pe")]
	public string PrimaryEmail
	{
		[DebuggerStepThrough]
		get
		{
			return _primaryEmail;
		}
		set
		{
			Guard.AssertIsValidString("PrimaryEmail", value, 0, 80, isNullValid: true);
			_primaryEmail = value;
		}
	}

	[DataMember(Name = "cs")]
	public string CompanySlogan
	{
		[DebuggerStepThrough]
		get
		{
			return _companySlogan;
		}
		set
		{
			Guard.AssertIsValidString("CompanySlogan", value, 0, 200, isNullValid: true);
			_companySlogan = value;
		}
	}

	[DataMember(Name = "bft")]
	public BusinessFormType? BusinessFormType { get; set; }

	[DataMember(Name = "fid")]
	public string FederalIDNumber
	{
		[DebuggerStepThrough]
		get
		{
			return _federalIDNumber;
		}
		set
		{
			Guard.AssertIsValidString("FederalIDNumber", value, 0, 50, isNullValid: true);
			_federalIDNumber = value;
		}
	}

	[DataMember(Name = "sid")]
	public string StateIDNumber
	{
		[DebuggerStepThrough]
		get
		{
			return _stateIDNumber;
		}
		set
		{
			Guard.AssertIsValidString("StateIDNumber", value, 0, 50, isNullValid: true);
			_stateIDNumber = value;
		}
	}

	[DataMember(Name = "rn")]
	public string ResaleNumber
	{
		[DebuggerStepThrough]
		get
		{
			return _resaleNumber;
		}
		set
		{
			Guard.AssertIsValidString("ResaleNumber", value, 0, 50, isNullValid: true);
			_resaleNumber = value;
		}
	}

	[DataMember(Name = "bar")]
	public string Bar
	{
		[DebuggerStepThrough]
		get
		{
			return _bar;
		}
		set
		{
			Guard.AssertIsValidString("Bar", value, 0, 50, isNullValid: true);
			_bar = value;
		}
	}

	[DataMember(Name = "epa")]
	public string Epa
	{
		[DebuggerStepThrough]
		get
		{
			return _epa;
		}
		set
		{
			Guard.AssertIsValidString("Epa", value, 0, 50, isNullValid: true);
			_epa = value;
		}
	}

	[DataMember(Name = "frid")]
	public string FranchiseId
	{
		[DebuggerStepThrough]
		get
		{
			return _franchiseID;
		}
		set
		{
			Guard.AssertIsValidString("FranchiseID", value, 0, 20, isNullValid: true);
			_franchiseID = value;
		}
	}

	[DataMember(Name = "rns")]
	public RepairOrderNumberingScheme RepairOrderNumberingScheme { get; set; }

	[DataMember(Name = "nis")]
	public long? RepairOrderNumberingInitialSeed { get; set; }

	[DataMember(Name = "rag")]
	public Guid? AttachmentGuid { get; set; }

	[DataMember(Name = "rfa")]
	public bool AutoAckCreditMemo { get; set; }

	[DataMember(Name = "lud")]
	public bool IsLaborUnitsDisplayed { get; set; }

	[DataMember(Name = "te")]
	public bool IsRepairPlanTimecardEditable { get; set; }

	[DataMember(Name = "fidd")]
	public bool IsFederalIdNumberDisplayed { get; set; }

	[DataMember(Name = "sidd")]
	public bool IsStateIdNumberDisplayed { get; set; }

	[DataMember(Name = "rnd")]
	public bool IsResaleNumberDisplayed { get; set; }

	[DataMember(Name = "bd")]
	public bool IsBarDisplayed { get; set; }

	[DataMember(Name = "epad")]
	public bool IsEpaDisplayed { get; set; }

	[DataMember(Name = "rof")]
	public string RepairOrderFooter
	{
		[DebuggerStepThrough]
		get
		{
			return _repairOrderFooter;
		}
		set
		{
			_repairOrderFooter = value.SafeTrim();
		}
	}

	[DataMember(Name = "fbf")]
	public string FinalBillFooter
	{
		[DebuggerStepThrough]
		get
		{
			return _finalBillFooter;
		}
		set
		{
			_finalBillFooter = value.SafeTrim();
		}
	}

	[DataMember(Name = "sn")]
	public string SmsaNumber { get; set; }

	[DataMember(Name = "fen")]
	public string FederalEpaNumber { get; set; }

	[DataMember(Name = "bln")]
	public string BusinessLicenseNumber { get; set; }

	[DataMember(Name = "fepad")]
	public bool IsFederalEpaDisplayed { get; set; }

	[DataMember(Name = "bld")]
	public bool IsBusinessLicenseDisplayed { get; set; }

	[DataMember(Name = "jns")]
	public RepairOrderNumberingScheme JobNumberingScheme { get; set; }

	[DataMember(Name = "hah")]
	public bool HideAssignedHoursOnWorkOrder { get; set; }

	[DataMember(Name = "hs")]
	public bool HideSubletLinesOnWorkOrder { get; set; }

	[DataMember(Name = "lu")]
	public bool ShowLaborAsUnits { get; set; }

	[DataMember(Name = "ecss")]
	public bool EnableCustomerWebsite { get; set; }

	[DataMember(Name = "tz")]
	public int TimezoneId { get; set; }

	[DataMember(Name = "ade")]
	public bool? AdpDmsEnabled { get; set; }

	[DataMember(Name = "adrc")]
	public bool? AdpDmsRetrieveCustomerVehicle { get; set; }

	[DataMember(Name = "adsp")]
	public bool? AdpDmsSendPartsAndLaborDetail { get; set; }

	[DataMember(Name = "adrp")]
	public bool? AdpDmsRetrievePartStatus { get; set; }

	[DataMember(Name = "add")]
	public string AdpDmsDealerID { get; set; }

	[DataMember(Name = "ple")]
	public bool? PrintLogoEstSuppOfRecord { get; set; }

	[DataMember(Name = "plu")]
	public bool? PrintLogoRelUnrelPriorDmg { get; set; }

	[DataMember(Name = "plr")]
	public bool? PrintLogoEstRepairFinalBill { get; set; }

	[DataMember(Name = "hf")]
	public bool HasFooters { get; set; }

	[DataMember(Name = "otr")]
	public bool? OverrideCOTaxRates { get; set; }

	[DataMember(Name = "pln")]
	public bool? PrintEstimateLineNotes { get; set; }

	[DataMember(Name = "srp")]
	public bool? SyncRepairPlanEnabled { get; set; }

	[DataMember(Name = "hvo")]
	public bool? HideVehicleOwnerOnPrintout { get; set; }

	[DataMember(Name = "pnm")]
	public string PrintName { get; set; }

	[DataMember(Name = "dfs")]
	public byte? DisclaimerTextFontSize { get; set; }

	public LocationData()
	{
		ServiceWriters = new List<WorkerSimple>();
		Address = new ContactAddress();
		PhoneNumbers = new ContactPhoneCollection();
	}
}
