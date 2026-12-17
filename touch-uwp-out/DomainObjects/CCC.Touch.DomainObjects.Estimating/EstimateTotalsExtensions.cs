using System.Collections.Generic;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Insurance;
using CCC.Touch.DomainObjects.Loss;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.DomainObjects.Rates.Extensions;
using CCC.Touch.DomainObjects.Rules;

namespace CCC.Touch.DomainObjects.Estimating;

public static class EstimateTotalsExtensions
{
	internal enum PaintStageLimit
	{
		OneStage,
		TwoStage,
		ThreeStage,
		TwoTone
	}

	public static SFixedDecimal TwoZeroDecimal => new SFixedDecimal(0L, 2);

	public static decimal GetCapAmount(this EstimateTotals estimateTotals, Estimate estimate, EstimateRules rules, HashSet<string> selectedOptions)
	{
		if (estimate == null)
		{
			return 0.00m;
		}
		SFixedDecimal twoZeroDecimal = TwoZeroDecimal;
		SFixedDecimal source = calculatePaintMaterialCapAmount(estimate, estimateTotals, rules, selectedOptions);
		twoZeroDecimal.AssignFrom(source);
		return SFixedDecimal.ToDecimal(twoZeroDecimal);
	}

	private static SFixedDecimal calculatePaintMaterialCapAmount(Estimate estimate, EstimateTotals estimateTotals, EstimateRules rules, HashSet<string> selectedOptions)
	{
		if (estimate == null)
		{
			return TwoZeroDecimal;
		}
		PaintStageLimit paintStageLimit = PaintStageLimit.OneStage;
		if (selectedOptions.Contains("HP"))
		{
			paintStageLimit = PaintStageLimit.ThreeStage;
		}
		else if (selectedOptions.Contains("IP"))
		{
			paintStageLimit = PaintStageLimit.TwoStage;
		}
		int num = 0;
		switch (paintStageLimit)
		{
		case PaintStageLimit.OneStage:
			num = rules.RefinishRules.MaxOneStagePaintSupplies;
			break;
		case PaintStageLimit.TwoStage:
			num = rules.RefinishRules.MaxTwoStagePaintSupplies;
			break;
		case PaintStageLimit.ThreeStage:
			num = rules.RefinishRules.MaxThreeStagePaintSupplies;
			break;
		}
		if (selectedOptions.Contains("2T"))
		{
			num += rules.RefinishRules.MaxTwoTonePaintSupplies;
		}
		return new SFixedDecimal(num, 2);
	}

	public static bool canIncludeBodySupply(EstimateRules estimateRules, SFixedDecimal sDecLaborHour, EstimateOperationType operation)
	{
		if (estimateRules == null)
		{
			return false;
		}
		if (!estimateRules.TotalsRules.AllowBodySupply || sDecLaborHour == SFixedDecimalFactory.CreateOneZeroDecimal())
		{
			return false;
		}
		bool flag = true;
		bool flag2 = estimateRules.TotalsRules.IncludeRepairHours;
		switch (operation)
		{
		case EstimateOperationType.Replace:
		case EstimateOperationType.Section:
		case EstimateOperationType.RecondReplace:
		case EstimateOperationType.RecoreReplace:
			flag2 = estimateRules.TotalsRules.IncludeReplaceSectionHours;
			break;
		case EstimateOperationType.Repair:
			flag2 = estimateRules.TotalsRules.IncludeRepairHours;
			break;
		case EstimateOperationType.RI:
			flag2 = estimateRules.TotalsRules.IncludeRIHours;
			break;
		case EstimateOperationType.None:
		case EstimateOperationType.Blank:
		case EstimateOperationType.BlankOverhaul:
			flag2 = estimateRules.TotalsRules.IncludeBlankOperationHours;
			break;
		default:
			flag = false;
			break;
		}
		if (flag & flag2)
		{
			return true;
		}
		return false;
	}

	public static decimal GetAppliedDeductibleCredit(this EstimateTotals estimateTotals, Estimate estimate, RateStruct rateStruct, bool vehicleOwnerInsured, decimal? deductibleCreditAmount, short lastEstimateId, EstimateState lastEstimateState, LossType? lossType)
	{
		if (!vehicleOwnerInsured)
		{
			return 0.00m;
		}
		setApplyDeductibleCreditFlag(estimate, deductibleCreditAmount, vehicleOwnerInsured, lastEstimateId, lastEstimateState, lossType);
		if (estimate.EstimateId < 50 || !estimate.ApplyDeductibleCredit)
		{
			return 0.00m;
		}
		if (lastEstimateId == estimate.EstimateId && estimate.EstimateState == EstimateState.PRELIMINARY)
		{
			if (!deductibleCreditAmount.HasValue)
			{
				return 0m;
			}
			return deductibleCreditAmount.Value;
		}
		return rateStruct.GetRateOfHistory(RateHistoryType.AppliedDeductibleCredit, (EstimateType)estimate.EstimateId, (EstimateType)estimate.EstimateId)?.ActualRate ?? 0.00m;
	}

	public static decimal GetPolicyDeductible(this EstimateTotals estimateTotals, Estimate estimate, RateStruct rateStruct, bool vehicleOwnerInsured, decimal? policyDeductibleAmount, InsuranceDeductibleType? policyDeductibleType, short lastEstimateId, EstimateState lastEstimateState)
	{
		if (!vehicleOwnerInsured)
		{
			return 0.00m;
		}
		if (estimate.EstimateId < 50)
		{
			return 0.00m;
		}
		if (lastEstimateId == estimate.EstimateId && estimate.EstimateState == EstimateState.PRELIMINARY)
		{
			return SFixedDecimal.ToDecimal(EstimateUtility.CalculateDeductible(policyDeductibleType, policyDeductibleAmount, estimate.Totals.NetCost));
		}
		return rateStruct.GetRateOfHistory(RateHistoryType.Deductible, (EstimateType)estimate.EstimateId, (EstimateType)estimate.EstimateId)?.ActualRate ?? 0.00m;
	}

	private static void setApplyDeductibleCreditFlag(Estimate estimate, decimal? deductibleCreditAmount, bool vehicleOwnerInsured, short lastEstimateId, EstimateState lastEstimateState, LossType? lossType)
	{
		if (lastEstimateId == estimate.EstimateId && lastEstimateState == EstimateState.PRELIMINARY)
		{
			bool flag = lossType.HasValue && lossType == LossType.Collision;
			estimate.ApplyDeductibleCredit = (vehicleOwnerInsured & flag) && deductibleCreditAmount.HasValue;
		}
	}
}
