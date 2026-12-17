using System;

namespace CCC.Touch.DomainObjects.Estimating.Towing;

public sealed class TowItemTotal
{
	private decimal _towAmount;

	public byte TowNumber { get; set; }

	public decimal TowAmount
	{
		get
		{
			return _towAmount;
		}
		set
		{
			_towAmount = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public TowItemTotal()
	{
		TowAmount = 0m;
	}
}
