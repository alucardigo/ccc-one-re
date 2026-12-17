using System;

namespace CCC.Touch.DomainObjects.Estimating.Towing;

public sealed class TowStorageInformation
{
	private decimal _costPerDay;

	private decimal _adminFee;

	private decimal _impoundFee;

	private decimal _subletFee;

	private decimal _tax;

	private decimal _preservationFee;

	private decimal _notificationFee;

	private decimal _miscellaneousFee;

	private decimal _totalStorageCost;

	public DateTime? StartDate { get; set; }

	public DateTime? EndDate { get; set; }

	public int TotalDays { get; set; }

	public decimal CostPerDay
	{
		get
		{
			return _costPerDay;
		}
		set
		{
			_costPerDay = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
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

	public decimal ImpoundFee
	{
		get
		{
			return _impoundFee;
		}
		set
		{
			_impoundFee = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal SubletFee
	{
		get
		{
			return _subletFee;
		}
		set
		{
			_subletFee = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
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

	public decimal PreservationFee
	{
		get
		{
			return _preservationFee;
		}
		set
		{
			_preservationFee = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal NotificationFee
	{
		get
		{
			return _notificationFee;
		}
		set
		{
			_notificationFee = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal MiscellaneousFee
	{
		get
		{
			return _miscellaneousFee;
		}
		set
		{
			_miscellaneousFee = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal TotalStorageCost
	{
		get
		{
			return _totalStorageCost;
		}
		set
		{
			_totalStorageCost = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public TowStorageInformation()
	{
		CostPerDay = 0m;
		AdminFee = 0m;
		ImpoundFee = 0m;
		SubletFee = 0m;
		Tax = 0m;
		PreservationFee = 0m;
		NotificationFee = 0m;
		MiscellaneousFee = 0m;
		TotalStorageCost = 0m;
	}
}
