using System;
using CCC.Touch.DomainObjects.Engine;

namespace CCC.Touch.DomainObjects.Estimating.Utility;

public static class PriceAdjustmentExtensions
{
	public static decimal ComputeAdjustedPrice(this PriceAdjustment priceAdjustment, decimal partPrice)
	{
		decimal num = ((priceAdjustment.AdjustmentType != PriceAdjustmentType.Markup) ? 0m : priceAdjustment.Percentage);
		decimal num2 = ((priceAdjustment.AdjustmentType != PriceAdjustmentType.Discount) ? 0m : priceAdjustment.Percentage);
		SFixedDecimal sFixedDecimal = SFixedDecimal.From(num - num2 + 1.000m, 2);
		SFixedDecimal sFixedDecimal2 = SFixedDecimal.From(partPrice, 2);
		SFixedDecimal sFixedDecimal3 = new SFixedDecimal(0L, 2);
		SFixedDecimal sFixedDecimal4 = new SFixedDecimal(0L, 2);
		sFixedDecimal3 = sFixedDecimal2 * sFixedDecimal;
		sFixedDecimal4.AssignFrom(sFixedDecimal3);
		SFixedDecimal sFixedDecimal5 = new SFixedDecimal(0L, 0);
		sFixedDecimal3 = sFixedDecimal4 * SFixedDecimalFactory.HundredForTwoDecimal;
		sFixedDecimal5.AssignFrom(sFixedDecimal3);
		return (decimal)(int)SFixedDecimal.ToDecimal(sFixedDecimal5) / 100.00m;
	}

	public static decimal ComputeActualPrice(this PriceAdjustment priceAdjustment, decimal adjustedPartPrice)
	{
		decimal num = ((priceAdjustment.AdjustmentType != PriceAdjustmentType.Markup) ? 0m : priceAdjustment.Percentage);
		decimal num2 = ((priceAdjustment.AdjustmentType != PriceAdjustmentType.Discount) ? 0m : priceAdjustment.Percentage);
		SFixedDecimal sFixedDecimal = SFixedDecimal.From(num - num2 + 1.000m, 2);
		SFixedDecimal sFixedDecimal2 = SFixedDecimal.From(adjustedPartPrice, 2);
		SFixedDecimal sFixedDecimal3 = new SFixedDecimal(0L, 2);
		SFixedDecimal sFixedDecimal4 = new SFixedDecimal(0L, 2);
		sFixedDecimal3 = sFixedDecimal2 / sFixedDecimal;
		sFixedDecimal4.AssignFrom(sFixedDecimal3);
		SFixedDecimal sFixedDecimal5 = new SFixedDecimal(0L, 0);
		sFixedDecimal3 = sFixedDecimal4 * SFixedDecimalFactory.HundredForTwoDecimal;
		sFixedDecimal5.AssignFrom(sFixedDecimal3);
		return (decimal)(int)SFixedDecimal.ToDecimal(sFixedDecimal5) / 100.00m;
	}

	public static decimal ComputeNormalizedActualPrice(this PriceAdjustment priceAdjustment, decimal adjustedPartPrice, decimal? originalPartPrice)
	{
		decimal num = ((priceAdjustment.AdjustmentType != PriceAdjustmentType.Markup) ? 0m : priceAdjustment.Percentage);
		decimal num2 = ((priceAdjustment.AdjustmentType != PriceAdjustmentType.Discount) ? 0m : priceAdjustment.Percentage);
		SFixedDecimal sFixedDecimal = SFixedDecimal.From(num - num2 + 1.000m, 2);
		SFixedDecimal sFixedDecimal2 = SFixedDecimal.From(adjustedPartPrice, 2);
		SFixedDecimal sFixedDecimal3 = new SFixedDecimal(0L, 2);
		SFixedDecimal sFixedDecimal4 = new SFixedDecimal(0L, 2);
		sFixedDecimal3 = sFixedDecimal2 / sFixedDecimal;
		sFixedDecimal4.AssignFrom(sFixedDecimal3);
		SFixedDecimal sFixedDecimal5 = new SFixedDecimal(0L, 0);
		sFixedDecimal3 = sFixedDecimal4 * SFixedDecimalFactory.HundredForTwoDecimal;
		sFixedDecimal5.AssignFrom(sFixedDecimal3);
		decimal num3 = (decimal)(int)SFixedDecimal.ToDecimal(sFixedDecimal5) / 100.00m;
		if (originalPartPrice.HasValue)
		{
			if (!(Math.Abs(num3 - originalPartPrice.Value) <= 0.01m))
			{
				return num3;
			}
			return originalPartPrice.Value;
		}
		return num3;
	}

	public static bool IsBettermentApplied(this PriceAdjustment priceAdjustment)
	{
		if (!priceAdjustment.IsBettermentForPrice() && !priceAdjustment.IsBettermentForLabor())
		{
			return priceAdjustment.IsBettermentForPaint();
		}
		return true;
	}

	public static bool IsBettermentForPrice(this PriceAdjustment priceAdjustment)
	{
		if (priceAdjustment.AdjustmentType != PriceAdjustmentType.Betterment)
		{
			return false;
		}
		return (priceAdjustment.MethodType & BettermentMethodType.PartPrice) == BettermentMethodType.PartPrice;
	}

	public static bool IsBettermentForLabor(this PriceAdjustment priceAdjustment)
	{
		if (priceAdjustment.AdjustmentType != PriceAdjustmentType.Betterment)
		{
			return false;
		}
		return (priceAdjustment.MethodType & BettermentMethodType.NoPaintLabor) == BettermentMethodType.NoPaintLabor;
	}

	public static bool IsBettermentForPaint(this PriceAdjustment priceAdjustment)
	{
		if (priceAdjustment.AdjustmentType != PriceAdjustmentType.Betterment)
		{
			return false;
		}
		return (priceAdjustment.MethodType & BettermentMethodType.PaintLabor) == BettermentMethodType.PaintLabor;
	}

	public static void ResetBettermentForPrice(this PriceAdjustment priceAdjustment)
	{
		priceAdjustment.MethodType &= ~BettermentMethodType.PartPrice;
	}

	public static void ResetBettermentForLabor(this PriceAdjustment priceAdjustment)
	{
		priceAdjustment.MethodType &= ~BettermentMethodType.NoPaintLabor;
	}

	public static void ResetBettermentForRefinish(this PriceAdjustment priceAdjustment)
	{
		priceAdjustment.MethodType &= ~BettermentMethodType.PaintLabor;
	}

	public static void SetBettermentForPrice(this PriceAdjustment priceAdjustment)
	{
		priceAdjustment.MethodType |= BettermentMethodType.PartPrice;
	}

	public static void SetBettermentForLabor(this PriceAdjustment priceAdjustment)
	{
		priceAdjustment.MethodType |= BettermentMethodType.NoPaintLabor;
	}

	public static void SetBettermentForPaint(this PriceAdjustment priceAdjustment)
	{
		priceAdjustment.MethodType |= BettermentMethodType.PaintLabor;
	}
}
