using System;
using CCC.Touch.DomainObjects.Rates;

namespace CCC.Touch.DomainObjects.Estimating.Totals;

public sealed class EstimateLaborChargeByOperation
{
	private string _key;

	private EstimateOperationType _operationType;

	private ChargeCategorySubType _chargeCategorySubType;

	private decimal _adjustedAmount;

	private decimal _discountRate;

	private decimal _nonAdjustedAmount;

	public EstimateOperationType OperationType
	{
		get
		{
			return _operationType;
		}
		set
		{
			_operationType = value;
			_key = null;
		}
	}

	public ChargeCategorySubType ChargeCategory
	{
		get
		{
			return _chargeCategorySubType;
		}
		set
		{
			_chargeCategorySubType = value;
			_key = null;
		}
	}

	public string Key
	{
		get
		{
			if (_key == null)
			{
				_key = ComputeKey(OperationType, ChargeCategory);
			}
			return _key;
		}
	}

	public decimal AdjustedAmount
	{
		get
		{
			return _adjustedAmount;
		}
		set
		{
			_adjustedAmount = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal NonAdjustedAmount
	{
		get
		{
			return _nonAdjustedAmount;
		}
		set
		{
			_nonAdjustedAmount = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal DiscountRate
	{
		get
		{
			return _discountRate;
		}
		set
		{
			_discountRate = Math.Round(value * 1.000m, 3, MidpointRounding.AwayFromZero);
		}
	}

	public static string ComputeKey(EstimateOperationType operationType, ChargeCategorySubType chargeCategory)
	{
		return string.Format("{0}~{1}", new object[2] { operationType, chargeCategory });
	}
}
