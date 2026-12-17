using System;
using CCC.Touch.DomainObjects.Engine;

namespace CCC.Touch.DomainObjects.Estimating;

public static class EstimateLineTotalExtensions
{
	public static decimal ComputeExtendedPrice(this IEstimateLine estimateLine)
	{
		int num = estimateLine.PartPrice * estimateLine.PartQuantity;
		SFixedDecimal sFixedDecimal = SFixedDecimalFactory.CreateTwoZeroDecimal();
		sFixedDecimal.AssignFrom(SFixedDecimal.From(num) / SFixedDecimalFactory.HundredForTwoDecimal);
		return SFixedDecimal.ToDecimal(sFixedDecimal);
	}

	public static decimal ComputeOriginalPartPrice(this IEstimateLine estimateLine)
	{
		int num = estimateLine.OriginalPartPrice;
		if (estimateLine.PartType == EstimatePartType.Recycled)
		{
			RpsData iDBData = estimateLine.GetIDBData<RpsData>();
			if (iDBData != null)
			{
				num = iDBData.PriceEstimating;
			}
		}
		return SFixedDecimal.ToDecimal(SFixedDecimal.From((decimal)(num * estimateLine.PartQuantity) / 100.00m, 2));
	}

	public static decimal ComputeActualPartPrice(this IEstimateLine estimateLine, decimal extendedPartPrice, decimal discountPercent, decimal markupPercent)
	{
		SFixedDecimal sFixedDecimal = SFixedDecimal.From(discountPercent / 100.00m, 3);
		SFixedDecimal sFixedDecimal2 = SFixedDecimal.From(markupPercent / 100.00m, 3);
		SFixedDecimal sFixedDecimal3 = SFixedDecimal.From(extendedPartPrice, 2);
		SFixedDecimal sFixedDecimal4 = SFixedDecimalFactory.CreateHundredForTwoDecimal();
		if (markupPercent != 0m || discountPercent != 0m)
		{
			sFixedDecimal4.AssignFrom((SFixedDecimal.From(1m) + sFixedDecimal2 - sFixedDecimal) * sFixedDecimal3);
		}
		else
		{
			sFixedDecimal4 = sFixedDecimal3;
		}
		return SFixedDecimal.ToDecimal(sFixedDecimal4);
	}

	public static decimal ComputeOemPartPrice(this IEstimateLine estimateLine)
	{
		int num = 0;
		if (estimateLine.MotorData != null)
		{
			num = estimateLine.MotorData.MotorPartPrice;
		}
		int num2 = num * estimateLine.PartQuantity;
		SFixedDecimal sFixedDecimal = SFixedDecimalFactory.CreateHundredForFourDecimal();
		sFixedDecimal.AssignFrom(SFixedDecimal.From(num2) / SFixedDecimalFactory.CreateHundredForTwoDecimal());
		return SFixedDecimal.ToDecimal(sFixedDecimal);
	}

	public static decimal ComputePartAdjustmentAmount(this IEstimateLine estimateLine, decimal extendedPartPrice)
	{
		decimal decValue = 0m;
		if (estimateLine.LineData.PreAdjustmentPrice > 0m)
		{
			decValue = Math.Abs(estimateLine.LineData.PreAdjustmentPrice * (decimal)estimateLine.PartQuantity - extendedPartPrice);
		}
		return SFixedDecimal.ToDecimal(SFixedDecimal.From(decValue, 2));
	}

	public static decimal ComputeOverallMarkupAmount(this IEstimateLine estimateLine, decimal extendedPartPrice, decimal markupPercent)
	{
		SFixedDecimal sFixedDecimal = new SFixedDecimal(0L, 2);
		sFixedDecimal.AssignFrom(SFixedDecimal.From(markupPercent * extendedPartPrice) / SFixedDecimalFactory.HundredForFourDecimal);
		return SFixedDecimal.ToDecimal(sFixedDecimal);
	}

	public static decimal ComputeOverallDiscountAmount(this IEstimateLine estimateLine, decimal extendedPartPrice, decimal discountPercent)
	{
		SFixedDecimal sFixedDecimal = new SFixedDecimal(0L, 2);
		sFixedDecimal.AssignFrom(SFixedDecimal.From(discountPercent * extendedPartPrice) / SFixedDecimalFactory.HundredForFourDecimal);
		return SFixedDecimal.ToDecimal(sFixedDecimal);
	}

	public static decimal ComputeChargeAmount(this IEstimateLine estimateLine, decimal units, decimal rate)
	{
		SFixedDecimal sFixedDecimal = SFixedDecimal.From(units, 1);
		SFixedDecimal sFixedDecimal2 = SFixedDecimal.From(rate, 2);
		SFixedDecimal sFixedDecimal3 = SFixedDecimalFactory.CreateTwoZeroDecimal();
		sFixedDecimal3.AssignFrom(sFixedDecimal * sFixedDecimal2);
		return SFixedDecimal.ToDecimal(sFixedDecimal3);
	}

	public static PriceAdjustmentType ComputeChargeType(this IEstimateLine estimateLine, decimal discount, decimal markup)
	{
		if (discount != 0m)
		{
			return PriceAdjustmentType.Discount;
		}
		if (markup != 0m)
		{
			return PriceAdjustmentType.Markup;
		}
		return PriceAdjustmentType.None;
	}
}
