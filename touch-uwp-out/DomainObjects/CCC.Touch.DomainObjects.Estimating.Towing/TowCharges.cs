using System;

namespace CCC.Touch.DomainObjects.Estimating.Towing;

public sealed class TowCharges
{
	private decimal _tow;

	private decimal _winch;

	private decimal _hook;

	private decimal _dolly;

	private decimal _tireChange;

	private decimal _driveLineRemoval;

	private decimal _cityFiling;

	private decimal _extraPerson;

	private decimal _specialEquipment;

	private decimal _tax;

	private decimal _cleanUp;

	private decimal _fuelCharge;

	private decimal _mileageCharges;

	private decimal _adminFee;

	private decimal _flatbed;

	private decimal _hazardousMaterial;

	private decimal _serviceCall;

	private decimal _standby;

	private decimal _miscellaneous;

	private decimal _totalTowDetailCost;

	public decimal Tow
	{
		get
		{
			return _tow;
		}
		set
		{
			_tow = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal Winch
	{
		get
		{
			return _winch;
		}
		set
		{
			_winch = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal Hook
	{
		get
		{
			return _hook;
		}
		set
		{
			_hook = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal Dolly
	{
		get
		{
			return _dolly;
		}
		set
		{
			_dolly = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal TireChange
	{
		get
		{
			return _tireChange;
		}
		set
		{
			_tireChange = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal DriveLineRemoval
	{
		get
		{
			return _driveLineRemoval;
		}
		set
		{
			_driveLineRemoval = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal CityFiling
	{
		get
		{
			return _cityFiling;
		}
		set
		{
			_cityFiling = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal ExtraPerson
	{
		get
		{
			return _extraPerson;
		}
		set
		{
			_extraPerson = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal SpecialEquipment
	{
		get
		{
			return _specialEquipment;
		}
		set
		{
			_specialEquipment = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal Tax
	{
		get
		{
			return _tax;
		}
		set
		{
			_tax = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal CleanUp
	{
		get
		{
			return _cleanUp;
		}
		set
		{
			_cleanUp = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal FuelCharge
	{
		get
		{
			return _fuelCharge;
		}
		set
		{
			_fuelCharge = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal MileageCharge
	{
		get
		{
			return _mileageCharges;
		}
		set
		{
			_mileageCharges = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal AdminFee
	{
		get
		{
			return _adminFee;
		}
		set
		{
			_adminFee = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal FlatBed
	{
		get
		{
			return _flatbed;
		}
		set
		{
			_flatbed = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal HazardousMaterial
	{
		get
		{
			return _hazardousMaterial;
		}
		set
		{
			_hazardousMaterial = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal ServiceCall
	{
		get
		{
			return _serviceCall;
		}
		set
		{
			_serviceCall = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal StandBy
	{
		get
		{
			return _standby;
		}
		set
		{
			_standby = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal Miscellaneous
	{
		get
		{
			return _miscellaneous;
		}
		set
		{
			_miscellaneous = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal TotalCost
	{
		get
		{
			return _totalTowDetailCost;
		}
		set
		{
			_totalTowDetailCost = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public TowCharges()
	{
		Tow = 0m;
		Winch = 0m;
		Hook = 0m;
		Dolly = 0m;
		TireChange = 0m;
		DriveLineRemoval = 0m;
		CityFiling = 0m;
		ExtraPerson = 0m;
		SpecialEquipment = 0m;
		Tax = 0m;
		CleanUp = 0m;
		FuelCharge = 0m;
		MileageCharge = 0m;
		AdminFee = 0m;
		FlatBed = 0m;
		HazardousMaterial = 0m;
		ServiceCall = 0m;
		StandBy = 0m;
		Miscellaneous = 0m;
		TotalCost = 0m;
	}
}
