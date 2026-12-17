using System;

namespace CCC.Touch.Framework.Extensions;

public static class ShortExtensions
{
	public static decimal? FromEstimatingPrice(this short? price)
	{
		if (!price.HasValue)
		{
			return null;
		}
		if (price == 0)
		{
			return 0m;
		}
		return Math.Round((decimal)price.Value / 100.00m, 2, MidpointRounding.AwayFromZero);
	}

	public static decimal FromEstimatingPrice(this short price)
	{
		if (price == 0)
		{
			return 0m;
		}
		return Math.Round((decimal)price / 100.00m, 2, MidpointRounding.AwayFromZero);
	}

	public static decimal? FromEstimatingHours(this short? hours)
	{
		if (!hours.HasValue)
		{
			return null;
		}
		if (hours == 0)
		{
			return 0m;
		}
		return Math.Round((decimal)hours.Value / 10.0m, 1, MidpointRounding.AwayFromZero);
	}

	public static decimal FromEstimatingHours(this short hours)
	{
		if (hours == 0)
		{
			return 0m;
		}
		return Math.Round((decimal)hours / 10.0m, 1, MidpointRounding.AwayFromZero);
	}
}
