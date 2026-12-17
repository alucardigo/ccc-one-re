using System.Collections.Generic;
using System.Linq;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Insurance;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.DomainObjects.Rates.Extensions;

namespace CCC.Touch.DomainObjects.Estimating;

public static class EstimateUtility
{
	public static decimal GetInsurerPrepaidAmount(Estimate estimate, IEnumerable<Estimate> estimates, RateStruct rateStruct, decimal currentPrepaidAmount)
	{
		if (estimate != null)
		{
			Estimate lastEstimate = getLastEstimate(estimates);
			if (lastEstimate.EstimateId == estimate.EstimateId && lastEstimate.EstimateState == EstimateState.PRELIMINARY)
			{
				return currentPrepaidAmount;
			}
			RateItem rateOfHistory = rateStruct.GetRateOfHistory(RateHistoryType.InsuredPrepaid, (EstimateType)estimate.EstimateId, (EstimateType)estimate.EstimateId);
			if (rateOfHistory != null)
			{
				return rateOfHistory.ActualRate;
			}
		}
		return 0.0m;
	}

	private static Estimate getLastEstimate(IEnumerable<Estimate> estimates)
	{
		Estimate estimate = null;
		foreach (Estimate estimate2 in estimates)
		{
			if (estimate == null)
			{
				estimate = estimate2;
			}
			else if (estimate.EstimateId < estimate2.EstimateId)
			{
				estimate = estimate2;
			}
		}
		return estimate;
	}

	public static IEstimateLine FindParentPartLineOrDefault(Estimate estimate, IEstimateLine estimateLine, IEstimateLine defaultLine = null)
	{
		if (estimateLine.GenericLineSource == GenericLineSourceType.Manual)
		{
			return estimateLine;
		}
		if (estimateLine.GenericLineSource == GenericLineSourceType.Database)
		{
			switch (estimateLine.MotorData.LineSource)
			{
			case EstimateLineSourceType.DatabasePart:
			case EstimateLineSourceType.DatabaseOperation:
			case EstimateLineSourceType.DatabaseAdd:
				return estimateLine;
			}
		}
		foreach (IEstimateLine item in estimate.Lines.ToList())
		{
			if (item.LineBlockID == estimateLine.LineBlockID)
			{
				if (item.GenericLineSource == GenericLineSourceType.Manual)
				{
					return item;
				}
				if (item.GenericLineSource == GenericLineSourceType.Database && item.MotorData != null && item.MotorData.LineSource == EstimateLineSourceType.DatabasePart)
				{
					return item;
				}
			}
		}
		return defaultLine;
	}

	public static int GetDefaultQuantityByOperation(EstimateOperationType operationType)
	{
		switch (operationType)
		{
		case EstimateOperationType.Repair:
		case EstimateOperationType.Refinish:
		case EstimateOperationType.RefinishBlend:
		case EstimateOperationType.RI:
		case EstimateOperationType.Align:
			return 0;
		default:
			return 1;
		}
	}

	public static SFixedDecimal CalculateDeductible(InsuranceDeductibleType? deductibleType, decimal? deductibleAmount, decimal netCost)
	{
		decimal num = 0.00m;
		if (deductibleType.HasValue && deductibleAmount.HasValue)
		{
			switch (deductibleType)
			{
			case InsuranceDeductibleType.Amount:
				num = deductibleAmount.Value;
				break;
			case InsuranceDeductibleType.Percent:
				num = deductibleAmount.Value * netCost;
				break;
			}
			if (num < 0m)
			{
				return SFixedDecimalFactory.CreateTwoZeroDecimal();
			}
		}
		return SFixedDecimal.From(num);
	}
}
