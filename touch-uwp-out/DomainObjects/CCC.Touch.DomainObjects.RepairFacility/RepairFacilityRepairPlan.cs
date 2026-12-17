using System;
using System.Collections.Generic;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.RepairFacility;

public sealed class RepairFacilityRepairPlan
{
	private string _name;

	private string _description;

	private decimal _avgProductionHoursPerDay;

	private decimal? _repairsStartedHours;

	private decimal? _vehicleOutHours;

	public int? Id { get; set; }

	public int RepairFacilityId { get; set; }

	public string Name
	{
		get
		{
			return _name;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("Name", trimmedString, 0, 50, isNullValid: true);
			_name = trimmedString;
		}
	}

	public string Description
	{
		get
		{
			return _description;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("Description", trimmedString, 0, 500, isNullValid: true);
			_description = trimmedString;
		}
	}

	public decimal AvgProductionHoursPerDay
	{
		get
		{
			return _avgProductionHoursPerDay;
		}
		set
		{
			_avgProductionHoursPerDay = Math.Round(value * 1.0m, 1, MidpointRounding.AwayFromZero);
		}
	}

	public bool? SetRepairsStartedDate { get; set; }

	public decimal? RepairsStartedHours
	{
		get
		{
			return _repairsStartedHours;
		}
		set
		{
			_repairsStartedHours = (value.HasValue ? new decimal?(Math.Round(value.Value * 1.0m, 1, MidpointRounding.AwayFromZero)) : ((decimal?)null));
		}
	}

	public bool? SetVehicleOutDate { get; set; }

	public decimal? VehicleOutHours
	{
		get
		{
			return _vehicleOutHours;
		}
		set
		{
			_vehicleOutHours = (value.HasValue ? new decimal?(Math.Round(value.Value * 1.0m, 1, MidpointRounding.AwayFromZero)) : ((decimal?)null));
		}
	}

	public bool IsDefault { get; set; }

	public List<RepairFacilityRepairPhase> RepairPhases { get; set; }

	public RepairFacilityRepairPlan()
	{
		RepairPhases = new List<RepairFacilityRepairPhase>();
	}
}
