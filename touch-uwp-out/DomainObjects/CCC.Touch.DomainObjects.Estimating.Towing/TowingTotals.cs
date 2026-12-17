using System;

namespace CCC.Touch.DomainObjects.Estimating.Towing;

public sealed class TowingTotals
{
	private decimal _totalCharges;

	public TowItemTotalCollection TowList { get; set; }

	public decimal TotalCharges
	{
		get
		{
			return _totalCharges;
		}
		set
		{
			_totalCharges = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public TowingTotals()
	{
		TotalCharges = 0m;
		TowList = new TowItemTotalCollection();
	}
}
