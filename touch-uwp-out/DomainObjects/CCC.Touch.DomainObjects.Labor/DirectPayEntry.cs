using System;
using CCC.Touch.DomainObjects.Account;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Labor;

public sealed class DirectPayEntry
{
	private static class Constants
	{
		public const decimal MinimumPercentDecimal = 0.00m;

		public const decimal MaximumPercentDecimal = 1.00m;
	}

	private decimal? _flatRateAmount;

	private decimal? _commissionPercent;

	private decimal _assignPercent;

	public LaborAccount LaborAccount { get; set; }

	public decimal? FlatRateAmount
	{
		get
		{
			return _flatRateAmount;
		}
		set
		{
			if (!value.HasValue)
			{
				_flatRateAmount = null;
			}
			else
			{
				_flatRateAmount = Math.Round(value.Value * 1.00m, 2, MidpointRounding.AwayFromZero);
			}
		}
	}

	public decimal? CommissionPercent
	{
		get
		{
			return _commissionPercent;
		}
		set
		{
			if (!value.HasValue)
			{
				_commissionPercent = null;
				return;
			}
			Guard.AssertRange("CommissionPercent", value.Value, 0.00m, 1.00m);
			_commissionPercent = Math.Round(value.Value * 1.00m, 3, MidpointRounding.AwayFromZero);
		}
	}

	public decimal AssignPercent
	{
		get
		{
			return _assignPercent;
		}
		set
		{
			Guard.AssertRange("AssignPercent", value, 0.00m, 1.00m);
			_assignPercent = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}
}
