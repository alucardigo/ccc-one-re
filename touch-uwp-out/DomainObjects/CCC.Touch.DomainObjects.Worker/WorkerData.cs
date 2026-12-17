using System;
using System.Collections.Generic;
using CCC.Touch.DomainObjects.Contacts;
using CCC.Touch.DomainObjects.Labor;
using CCC.Touch.DomainObjects.User;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Worker;

public sealed class WorkerData
{
	public readonly ContactName Name = new ContactName();

	public readonly List<ContactPhone> PhoneNumbers = new List<ContactPhone>();

	public readonly ContactAddress Address = new ContactAddress();

	public readonly List<ContactPhone> EmergencyPhoneNumbers = new List<ContactPhone>();

	public readonly AppUser AppUser = new AppUser();

	private int? _workerID;

	private int? _payrollRepairFacilityID;

	private string _displayName;

	private bool _isActive;

	private bool _isAssignable;

	private bool _isAbleToDoUnassignedWork;

	private bool _isAbleToDoMultipleRepairOrders;

	private bool _isServiceWriter;

	private string _email;

	private string _employeeNumber;

	private string _taxPayerNumber;

	private string _estimatorLicenseNumber;

	private string _driversLicenseNumber;

	private string _driversLicenseState;

	private char? _gender;

	private DateTime? _birthDate;

	private DateTime? _hireDate;

	private DateTime? _terminationDate;

	private string _jobTitle;

	private string _emergencyContactName;

	private ContactRelationship? _emergencyContactRelationship;

	private WagePayType _wagePayType;

	private decimal? _salaryPerPayPeriodAmount;

	private decimal? _hourlyRateAmount;

	private decimal? _guaranteeAmount;

	private DateTime _createdDateTime;

	private string _timecardCode;

	private Guid? _attachmentGuid;

	private List<int> _repairFacilityIDs = new List<int>();

	private List<Team> _teams = new List<Team>();

	private List<DirectPayEntry> _directPayEntries = new List<DirectPayEntry>();

	public int? ID
	{
		get
		{
			return _workerID;
		}
		set
		{
			_workerID = value;
		}
	}

	public int? PayrollRepairFacilityID
	{
		get
		{
			return _payrollRepairFacilityID;
		}
		set
		{
			_payrollRepairFacilityID = value;
		}
	}

	public string DisplayName
	{
		get
		{
			return _displayName;
		}
		set
		{
			string text = value.SafeTrim();
			Guard.AssertIsValidString("DisplayName", text, 0, 50, isNullValid: true);
			_displayName = text;
		}
	}

	public bool IsActive
	{
		get
		{
			return _isActive;
		}
		set
		{
			_isActive = value;
		}
	}

	public bool IsAssignable
	{
		get
		{
			return _isAssignable;
		}
		set
		{
			_isAssignable = value;
		}
	}

	public bool IsAbleToDoUnassignedWork
	{
		get
		{
			return _isAbleToDoUnassignedWork;
		}
		set
		{
			_isAbleToDoUnassignedWork = value;
		}
	}

	public bool IsAbleToDoMultipleRepairOrders
	{
		get
		{
			return _isAbleToDoMultipleRepairOrders;
		}
		set
		{
			_isAbleToDoMultipleRepairOrders = value;
		}
	}

	public bool IsServiceWriter
	{
		get
		{
			return _isServiceWriter;
		}
		set
		{
			_isServiceWriter = value;
		}
	}

	public string Email
	{
		get
		{
			return _email;
		}
		set
		{
			string text = value.SafeTrim();
			Guard.AssertIsValidString("Email", text, 0, 80, isNullValid: true);
			_email = text;
		}
	}

	public string EmployeeNumber
	{
		get
		{
			return _employeeNumber;
		}
		set
		{
			string text = value.SafeTrim();
			Guard.AssertIsValidString("EmployeeNumber", text, 0, 80, isNullValid: true);
			_employeeNumber = text;
		}
	}

	public string TaxPayerNumber
	{
		get
		{
			return _taxPayerNumber;
		}
		set
		{
			if (value == null)
			{
				_taxPayerNumber = null;
				return;
			}
			_taxPayerNumber = value.Replace("-", "").Trim();
			if (_taxPayerNumber == string.Empty)
			{
				_taxPayerNumber = null;
			}
		}
	}

	public string DriversLicenseNumber
	{
		get
		{
			return _driversLicenseNumber;
		}
		set
		{
			string text = value.SafeTrim();
			Guard.AssertIsValidString("DriversLicenseNumber", text, 0, 50, isNullValid: true);
			_driversLicenseNumber = text;
		}
	}

	public string DriversLicenseState
	{
		get
		{
			return _driversLicenseState;
		}
		set
		{
			_driversLicenseState = value;
		}
	}

	public string EstimatorLicenseNumber
	{
		get
		{
			return _estimatorLicenseNumber;
		}
		set
		{
			string text = value.SafeTrim();
			Guard.AssertIsValidString("EstimatorLicenseNumber", text, 0, 15, isNullValid: true);
			_estimatorLicenseNumber = text;
		}
	}

	public char? Gender
	{
		get
		{
			return _gender;
		}
		set
		{
			_gender = value;
		}
	}

	public DateTime? BirthDate
	{
		get
		{
			return _birthDate;
		}
		set
		{
			_birthDate = value;
		}
	}

	public DateTime? HireDate
	{
		get
		{
			return _hireDate;
		}
		set
		{
			_hireDate = value;
		}
	}

	public DateTime? TerminationDate
	{
		get
		{
			return _terminationDate;
		}
		set
		{
			_terminationDate = value;
		}
	}

	public string JobTitle
	{
		get
		{
			return _jobTitle;
		}
		set
		{
			string text = value.SafeTrim();
			Guard.AssertIsValidString("JobTitle", text, 0, 100, isNullValid: true);
			_jobTitle = text;
		}
	}

	public string EmergencyContactName
	{
		get
		{
			return _emergencyContactName;
		}
		set
		{
			string text = value.SafeTrim();
			Guard.AssertIsValidString("EmergencyContactName", text, 0, 50, isNullValid: true);
			_emergencyContactName = text;
		}
	}

	public ContactRelationship? EmergencyContactRelationship
	{
		get
		{
			return _emergencyContactRelationship;
		}
		set
		{
			_emergencyContactRelationship = value;
		}
	}

	public WagePayType WagePayType
	{
		get
		{
			return _wagePayType;
		}
		set
		{
			_wagePayType = value;
		}
	}

	public decimal? SalaryPerPayPeriodAmount
	{
		get
		{
			return _salaryPerPayPeriodAmount;
		}
		set
		{
			_salaryPerPayPeriodAmount = value;
			if (_salaryPerPayPeriodAmount.HasValue)
			{
				_salaryPerPayPeriodAmount = Math.Round(value.Value * 1.00m, 2, MidpointRounding.AwayFromZero);
			}
		}
	}

	public decimal? HourlyRateAmount
	{
		get
		{
			return _hourlyRateAmount;
		}
		set
		{
			_hourlyRateAmount = value;
			if (_hourlyRateAmount.HasValue)
			{
				_hourlyRateAmount = Math.Round(value.Value * 1.00m, 2, MidpointRounding.AwayFromZero);
			}
		}
	}

	public decimal? GuaranteeAmount
	{
		get
		{
			return _guaranteeAmount;
		}
		set
		{
			_guaranteeAmount = value;
			if (_guaranteeAmount.HasValue)
			{
				_guaranteeAmount = Math.Round(value.Value * 1.00m, 2, MidpointRounding.AwayFromZero);
			}
		}
	}

	public DateTime CreatedDateTime
	{
		get
		{
			return _createdDateTime;
		}
		set
		{
			_createdDateTime = value;
		}
	}

	public string TimecardCode
	{
		get
		{
			return _timecardCode;
		}
		set
		{
			_timecardCode = value;
		}
	}

	public Guid? AttachmentGuid
	{
		get
		{
			return _attachmentGuid;
		}
		set
		{
			_attachmentGuid = value;
		}
	}

	public List<int> RepairFacilityIDs
	{
		get
		{
			return _repairFacilityIDs;
		}
		set
		{
			_repairFacilityIDs = value;
		}
	}

	public List<Team> Teams
	{
		get
		{
			return _teams;
		}
		set
		{
			_teams = value;
		}
	}

	public List<DirectPayEntry> DirectPayEntries
	{
		get
		{
			return _directPayEntries;
		}
		set
		{
			_directPayEntries = value;
		}
	}
}
