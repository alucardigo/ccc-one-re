using System;
using System.Collections.Generic;
using CCC.Touch.Framework.Patterns;

namespace CCC.Touch.DomainObjects.Estimating;

public sealed class EstimateLineTotal : ICloneable<EstimateLineTotal>
{
	private decimal _bodySupplyHours;

	private decimal _paintSupplyHours;

	public int? ParentLineNumber { get; set; }

	public IEnumerable<int> AssociatedLineNumbers { get; set; }

	public decimal OriginalPrice { get; set; }

	public decimal ActualPrice { get; set; }

	public decimal DisplayPrice { get; set; }

	public decimal OemPrice { get; set; }

	public decimal AdjustmentAmount { get; set; }

	public decimal BettermentAmount { get; set; }

	public decimal OverallMarkupPercentage { get; set; }

	public decimal OverallMarkupAmount { get; set; }

	public decimal OverallDiscountPercentage { get; set; }

	public decimal OverallDiscountAmount { get; set; }

	public decimal? LaborAmount { get; set; }

	public PriceAdjustmentType LaborAdjustmentType { get; set; }

	public decimal PaintLaborAmount { get; set; }

	public PriceAdjustmentType PaintLaborAdjustmentType { get; set; }

	public decimal BodySupplyHours
	{
		get
		{
			return _bodySupplyHours;
		}
		set
		{
			_bodySupplyHours = Math.Round(value * 1.0m, 1, MidpointRounding.AwayFromZero);
		}
	}

	public decimal BodySupplyAmount { get; set; }

	public decimal PaintSupplyHours
	{
		get
		{
			return _paintSupplyHours;
		}
		set
		{
			_paintSupplyHours = Math.Round(value * 1.0m, 1, MidpointRounding.AwayFromZero);
		}
	}

	public decimal PaintSupplyAmount { get; set; }

	public bool IsPartGlass { get; set; }

	public bool IsPartTaxed { get; set; }

	public bool IsBettermentTaxed { get; set; }

	public bool IsLaborCategoryTaxed { get; set; }

	public EstimateLineTotal()
	{
		AssociatedLineNumbers = new List<int>();
	}

	public EstimateLineTotal Clone()
	{
		return new EstimateLineTotal
		{
			ParentLineNumber = ParentLineNumber,
			AssociatedLineNumbers = new List<int>(AssociatedLineNumbers),
			OriginalPrice = OriginalPrice,
			ActualPrice = ActualPrice,
			DisplayPrice = DisplayPrice,
			OemPrice = OemPrice,
			AdjustmentAmount = AdjustmentAmount,
			BettermentAmount = BettermentAmount,
			OverallMarkupPercentage = OverallMarkupPercentage,
			OverallMarkupAmount = OverallMarkupAmount,
			OverallDiscountPercentage = OverallDiscountPercentage,
			OverallDiscountAmount = OverallDiscountAmount,
			LaborAmount = LaborAmount,
			LaborAdjustmentType = LaborAdjustmentType,
			PaintLaborAmount = PaintLaborAmount,
			PaintLaborAdjustmentType = PaintLaborAdjustmentType,
			BodySupplyHours = BodySupplyHours,
			BodySupplyAmount = BodySupplyAmount,
			PaintSupplyHours = PaintSupplyHours,
			PaintSupplyAmount = PaintSupplyAmount,
			IsPartGlass = IsPartGlass,
			IsPartTaxed = IsPartTaxed,
			IsBettermentTaxed = IsBettermentTaxed,
			IsLaborCategoryTaxed = IsLaborCategoryTaxed
		};
	}
}
