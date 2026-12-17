using System;

namespace CCC.Touch.Framework.Extensions;

public static class DecimalExtensions
{
	public static int? ToEstimatingPrice(this decimal? price)
	{
		if (!price.HasValue)
		{
			return null;
		}
		if (price == (decimal?)0m)
		{
			return 0;
		}
		return (int)Math.Round(price.Value * 100.00m, 0, MidpointRounding.AwayFromZero);
	}

	public static int ToEstimatingPrice(this decimal price)
	{
		if (price == 0m)
		{
			return 0;
		}
		return (int)Math.Round(price * 100.00m, 0, MidpointRounding.AwayFromZero);
	}

	public static int? ToEstimatingHours(this decimal? hours)
	{
		if (!hours.HasValue)
		{
			return null;
		}
		if (hours == (decimal?)0m)
		{
			return 0;
		}
		return (int)Math.Round(hours.Value * 10.0m, 0, MidpointRounding.AwayFromZero);
	}

	public static int ToEstimatingHours(this decimal hours)
	{
		if (hours == 0m)
		{
			return 0;
		}
		return (int)Math.Round(hours * 10.0m, 0, MidpointRounding.AwayFromZero);
	}

	public static int? ToEstimatingPercent(this decimal? percent)
	{
		if (!percent.HasValue)
		{
			return null;
		}
		if (percent == (decimal?)0m)
		{
			return 0;
		}
		return (int)Math.Round(percent.Value * 100.0m, 0, MidpointRounding.AwayFromZero);
	}

	public static int ToEstimatingPercent(this decimal percent)
	{
		if (percent == 0m)
		{
			return 0;
		}
		return (int)Math.Round(percent * 100.0m, 0, MidpointRounding.AwayFromZero);
	}

	public static decimal? FromEstimatingPercent(this int? percent)
	{
		if (!percent.HasValue)
		{
			return null;
		}
		if ((decimal?)percent == (decimal?)0m)
		{
			return 0m;
		}
		return Math.Round((decimal)percent.Value / 100.000m, 3, MidpointRounding.AwayFromZero);
	}

	public static decimal FromEstimatingPercent(this int percent)
	{
		if ((decimal)percent == 0m)
		{
			return 0m;
		}
		return Math.Round((decimal)percent / 100.000m, 3, MidpointRounding.AwayFromZero);
	}
}
