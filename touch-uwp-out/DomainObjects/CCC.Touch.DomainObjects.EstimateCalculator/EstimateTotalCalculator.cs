using System;
using System.Collections.Generic;
using System.Linq;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.EstimateCalculator.Utility;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Estimating.Totals;
using CCC.Touch.DomainObjects.Estimating.Utility;
using CCC.Touch.DomainObjects.Loss;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.DomainObjects.Rates.Extensions;
using CCC.Touch.DomainObjects.Rules;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.EstimateCalculator;

public class EstimateTotalCalculator
{
	public class EstimateLaborChargeByOperationComparer : IComparer<EstimateLaborChargeByOperation>
	{
		public int Compare(EstimateLaborChargeByOperation x, EstimateLaborChargeByOperation y)
		{
			if (x.OperationType != y.OperationType)
			{
				if (x.OperationType <= y.OperationType)
				{
					return -1;
				}
				return 1;
			}
			if (x.ChargeCategory != y.ChargeCategory)
			{
				if ((int)x.ChargeCategory <= (int)y.ChargeCategory)
				{
					return -1;
				}
				return 1;
			}
			return 0;
		}
	}

	private EstimateType _effectiveStage;

	private SFixedDecimal _glassDiscountAmount = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _partDiscountAmount = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _partGlass = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _partGlassNoAdjustment = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _partMarkupAmount = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _partMisc = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _partMiscNonTaxed = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _partMiscNonTaxedGlassNoAdjustment = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _partMiscTaxedGlassNoAdjustment = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _partOther = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _partStandard = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _partStdGlassNoAdjustment = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _bettermentTotal = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _laborSubtotal = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _materialsSubtotal = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _miscSubtotal = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _netCost = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _partsSubtotal = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _pretaxDiscount = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _subtotal = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _taxesSubtotal = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _totalRepairCost = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _totalLossThresholdAmount = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _paintMaterialCapAmount = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _miscTotalWithoutPdr = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _partsTotalWithoutPdr = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _pdrMiscNonTaxed = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _pdrMiscTaxed = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _pdrStandard = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _netCostWithoutSubletGlass = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _subletGlass = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _subletGlassBeforeTax = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _subletGlassGlassDiscount = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _subletGlassMiscNonTaxedNoAdjustment = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _subletGlassMiscTaxedNoAdjustment = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _subletGlassNoAdjustment = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _subletGlassPretaxDiscount = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _subletGlassStdNoAdjustment = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _subletGlassSubtotal = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _subletGlassTaxAdjustment = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _withoutSubletGlassTaxSubtotal = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private EstimateChargeCategoryTotalCollection _chargeCategoryTotalCollection;

	private EstimateChargeCategoryTotalCollection _subletGlassChargeCategoryTotalCollection;

	private EstimateTaxTotalCollection _taxTotalCollection;

	private EstimateTaxTotalCollection _withoutSubletGlassTaxTotalCollection;

	private SFixedDecimal _preTaxAmount = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _deductibleAmount = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _policyDeductible = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _netPaintSupplyAmount = SFixedDecimalFactory.CreateTwoZeroDecimalNullState();

	private SFixedDecimal _netPaintSupplyDiscountAmount = SFixedDecimalFactory.CreateTwoZeroDecimalNullState();

	private SFixedDecimal _otherDiscounts = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _netRepairCost = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _xmsReplacementCost = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private SFixedDecimal _tmsReplacementCost = SFixedDecimalFactory.CreateTwoZeroDecimal();

	private EstimateCalculationPrintImage _estimateCalculationPrintImage;

	private bool _isPaintSupplySet;

	protected EstimateTotalCalculatorMetadata Metadata { get; set; }

	private EstimateReportTotals EstimateTotals { get; set; }

	private EstimateCalculation EstimateCalculations { get; set; }

	private void computeLaborChargeCollection()
	{
		Estimate estimate = Metadata.Estimate;
		RateStruct rateStruct = Metadata.RateStruct;
		EstimateLaborChargeByOperationCollection estimateLaborChargeByOperationCollection = new EstimateLaborChargeByOperationCollection();
		foreach (ChargeCategorySubType value in Enum.GetValues(typeof(ChargeCategorySubType)))
		{
			decimal discountRate = 0.0m;
			ChargeCategory chargeCategory = rateStruct.FindChargeCategoryBySubType(value);
			if (chargeCategory != null)
			{
				discountRate = chargeCategory.GetDiscountSafe(estimate.EstimateType, estimate.EstimateType);
			}
			foreach (EstimateOperationType value2 in Enum.GetValues(typeof(EstimateOperationType)))
			{
				estimateLaborChargeByOperationCollection.Add(new EstimateLaborChargeByOperation
				{
					OperationType = value2,
					ChargeCategory = value,
					DiscountRate = discountRate
				});
			}
		}
		Dictionary<string, EstimateLaborChargeByOperation> dictionary = estimateLaborChargeByOperationCollection.ToDictionary((EstimateLaborChargeByOperation x) => x.Key);
		foreach (IEstimateLine item in estimate.Lines.ToList())
		{
			EstimateOperationType lineOperation = item.LineOperation;
			if (item.GenericLineSource == GenericLineSourceType.ManualAdd)
			{
				lineOperation = EstimateUtility.FindParentPartLineOrDefault(estimate, item, item).LineOperation;
			}
			else if (item.MotorData != null && item.MotorData.LineSource == EstimateLineSourceType.Automated)
			{
				lineOperation = EstimateUtility.FindParentPartLineOrDefault(estimate, item, item).LineOperation;
			}
			decimal num = calculateLaborChargeCollectionCost(Metadata.RateStruct, item.LaborChargeCategorySubType, item.LaborHours, estimate.EstimateType, (EstimateType)item.OriginalEstID);
			decimal num2 = calculateLaborChargeCollectionCost(Metadata.RateStruct, ChargeCategorySubType.LbrPaint, item.PaintHours, estimate.EstimateType, (EstimateType)item.OriginalEstID);
			if (!item.IsLaborIncluded)
			{
				string key = EstimateLaborChargeByOperation.ComputeKey(lineOperation, item.LaborChargeCategorySubType);
				dictionary[key].NonAdjustedAmount += num;
			}
			if (!item.IsPaintIncluded)
			{
				string key2 = EstimateLaborChargeByOperation.ComputeKey(lineOperation, ChargeCategorySubType.LbrPaint);
				dictionary[key2].NonAdjustedAmount += num2;
			}
		}
		foreach (EstimateLaborChargeByOperation item2 in estimateLaborChargeByOperationCollection)
		{
			calculateLaborChargeCollectionAdjustment(item2);
		}
		estimateLaborChargeByOperationCollection.RemoveAll((EstimateLaborChargeByOperation x) => x.OperationType == EstimateOperationType.Sublet);
		estimateLaborChargeByOperationCollection.RemoveAll((EstimateLaborChargeByOperation x) => x.OperationType == EstimateOperationType.Header);
		estimateLaborChargeByOperationCollection.RemoveAll((EstimateLaborChargeByOperation x) => x.OperationType == EstimateOperationType.GroupHeader);
		estimateLaborChargeByOperationCollection.RemoveAll((EstimateLaborChargeByOperation x) => x.OperationType == EstimateOperationType.RecondReplace);
		estimateLaborChargeByOperationCollection.RemoveAll((EstimateLaborChargeByOperation x) => x.OperationType == EstimateOperationType.RecoreReplace);
		estimateLaborChargeByOperationCollection.RemoveAll((EstimateLaborChargeByOperation x) => x.OperationType == EstimateOperationType.BlankOverhaul);
		estimateLaborChargeByOperationCollection.RemoveAll((EstimateLaborChargeByOperation x) => x.ChargeCategory == ChargeCategorySubType.NoChrg);
		estimateLaborChargeByOperationCollection.RemoveAll((EstimateLaborChargeByOperation x) => x.ChargeCategory.GetGroupName() != "Labor");
		estimateLaborChargeByOperationCollection.Sort(new EstimateLaborChargeByOperationComparer());
		estimate.OperationLaborCharges = estimateLaborChargeByOperationCollection;
	}

	private decimal calculateLaborChargeCollectionCost(RateStruct rateStruct, ChargeCategorySubType chargeType, int hour, EstimateType estimateStageId, EstimateType originalStageId)
	{
		SFixedDecimal sFixedDecimal = new SFixedDecimal(0L, 2);
		ChargeCategory chargeCategory = rateStruct.FindChargeCategoryBySubType(chargeType);
		if (chargeCategory != null)
		{
			SFixedDecimal source = SFixedDecimal.From(chargeCategory.GetRate(estimateStageId, originalStageId));
			source *= new SFixedDecimal(hour, 1);
			sFixedDecimal.AssignFrom(source);
		}
		return SFixedDecimal.ToDecimal(sFixedDecimal);
	}

	private void calculateLaborChargeCollectionAdjustment(EstimateLaborChargeByOperation laborCharge)
	{
		SFixedDecimal source = SFixedDecimal.From(laborCharge.DiscountRate);
		SFixedDecimal sFixedDecimal = new SFixedDecimal(0L, 2);
		sFixedDecimal.AssignFrom(source);
		SFixedDecimal sFixedDecimal2 = new SFixedDecimal(0L, 2);
		source = SFixedDecimal.From(laborCharge.NonAdjustedAmount);
		sFixedDecimal2.AssignFrom(source);
		SFixedDecimal sFixedDecimal3 = new SFixedDecimal(0L, 2);
		source = sFixedDecimal2 * sFixedDecimal / new SFixedDecimal(100L, 0);
		sFixedDecimal3.AssignFrom(source);
		source = sFixedDecimal2 - sFixedDecimal3;
		sFixedDecimal3.AssignFrom(source);
		laborCharge.AdjustedAmount = SFixedDecimal.ToDecimal(sFixedDecimal3);
	}

	private void setEstimateTotals()
	{
		EstimateTotals.ChargeCategoryTotalCollection = _chargeCategoryTotalCollection;
		EstimateTotals.TaxTotalCollection = _taxTotalCollection;
		EstimateTotals.SubletGlassChargeCategoryTotalCollection = _subletGlassChargeCategoryTotalCollection;
		EstimateTotals.WithoutSubletGlassTaxTotalCollection = _withoutSubletGlassTaxTotalCollection;
		EstimateTotals.GlassDiscountAmount = SFixedDecimal.ToDecimal(_glassDiscountAmount);
		EstimateTotals.PartDiscountAmount = SFixedDecimal.ToDecimal(_partDiscountAmount);
		EstimateTotals.PartGlass = SFixedDecimal.ToDecimal(_partGlass);
		EstimateTotals.PartGlassNoAdjustment = SFixedDecimal.ToDecimal(_partGlassNoAdjustment);
		EstimateTotals.PartMarkupAmount = SFixedDecimal.ToDecimal(_partMarkupAmount);
		EstimateTotals.PartMisc = SFixedDecimal.ToDecimal(_partMisc);
		EstimateTotals.PartMiscNonTaxed = SFixedDecimal.ToDecimal(_partMiscNonTaxed);
		EstimateTotals.PartMiscNonTaxedGlassNoAdjustment = SFixedDecimal.ToDecimal(_partMiscNonTaxedGlassNoAdjustment);
		EstimateTotals.PartMiscTaxedGlassNoAdjustment = SFixedDecimal.ToDecimal(_partMiscTaxedGlassNoAdjustment);
		EstimateTotals.PartOther = SFixedDecimal.ToDecimal(_partOther);
		EstimateTotals.PartStandard = SFixedDecimal.ToDecimal(_partStandard);
		EstimateTotals.PartStdGlassNoAdjustment = SFixedDecimal.ToDecimal(_partStdGlassNoAdjustment);
		EstimateTotals.PartsTotalWithoutPdr = SFixedDecimal.ToDecimal(_partStandard + _partGlass - _pdrStandard);
		EstimateTotals.MiscTotalWithoutPdr = SFixedDecimal.ToDecimal(_partMisc + _partMiscNonTaxed - _pdrMiscTaxed - _pdrMiscNonTaxed);
		EstimateTotals.PdrStandard = SFixedDecimal.ToDecimal(_pdrStandard);
		EstimateTotals.PdrMiscTaxed = SFixedDecimal.ToDecimal(_pdrMiscTaxed);
		EstimateTotals.PdrMiscNonTaxed = SFixedDecimal.ToDecimal(_pdrMiscNonTaxed);
		EstimateTotals.BettermentTotal = SFixedDecimal.ToDecimal(_bettermentTotal);
		EstimateTotals.LaborSubtotal = SFixedDecimal.ToDecimal(_laborSubtotal);
		EstimateTotals.MaterialsSubtotal = SFixedDecimal.ToDecimal(_materialsSubtotal);
		EstimateTotals.MiscSubtotal = SFixedDecimal.ToDecimal(_miscSubtotal);
		EstimateTotals.NetCost = SFixedDecimal.ToDecimal(_netCost);
		EstimateTotals.PartsSubtotal = SFixedDecimal.ToDecimal(_partsSubtotal);
		EstimateTotals.PretaxDiscount = SFixedDecimal.ToDecimal(_pretaxDiscount);
		EstimateTotals.SubTotal = SFixedDecimal.ToDecimal(_subtotal);
		EstimateTotals.TaxesSubtotal = SFixedDecimal.ToDecimal(_taxesSubtotal);
		EstimateTotals.RepairCostTotal = SFixedDecimal.ToDecimal(_totalRepairCost);
		EstimateTotals.TotalLossThresholdAmount = SFixedDecimal.ToDecimal(_totalLossThresholdAmount);
		EstimateTotals.PolicyDeductibleAmount = SFixedDecimal.ToDecimal(_policyDeductible);
		EstimateTotals.SubletGlassBeforeTax = SFixedDecimal.ToDecimal(_subletGlassBeforeTax);
		EstimateTotals.SubletGlassTaxAdjustment = SFixedDecimal.ToDecimal(_subletGlassTaxAdjustment);
		EstimateTotals.NetCost = SFixedDecimal.ToDecimal(_netCost);
		EstimateTotals.EffectiveStage = _effectiveStage;
	}

	private void calculateMiscReplaceCosts()
	{
		Estimate estimate = Metadata.Estimate;
		SFixedDecimal source = SFixedDecimalFactory.CreateTwoZeroDecimal();
		SFixedDecimal source2 = SFixedDecimalFactory.CreateTwoZeroDecimal();
		if (estimate.Lines != null)
		{
			foreach (IEstimateLine item in estimate.Lines.ToList())
			{
				if (item == null || (item.PartType != EstimatePartType.Blank && item.PartType != EstimatePartType.None))
				{
					continue;
				}
				ChargeCategorySubType partChargeCategory = item.LineData.PartChargeCategory;
				decimal decValue = (decimal)item.PartPrice / 100.00m * (decimal)item.PartQuantity;
				switch (partChargeCategory)
				{
				case ChargeCategorySubType.PartMiscUntaxed:
					source += SFixedDecimal.From(decValue);
					break;
				case ChargeCategorySubType.PartMiscTaxed:
					source2 += SFixedDecimal.From(decValue);
					break;
				case ChargeCategorySubType.PartStd:
					if (isTaxed(partChargeCategory, (EstimateType)estimate.EstimateId))
					{
						source2 += SFixedDecimal.From(decValue);
					}
					else
					{
						source += SFixedDecimal.From(decValue);
					}
					break;
				}
			}
		}
		foreach (EstimateOtherCharge item2 in from othercharge in estimate.OtherCharges.ToList()
			where othercharge.ChargeType == ChargeCategorySubType.MiscTLoss || othercharge.ChargeType == ChargeCategorySubType.MiscUser1 || othercharge.ChargeType == ChargeCategorySubType.MiscUser2 || othercharge.ChargeType == ChargeCategorySubType.MiscUser3 || othercharge.ChargeType == ChargeCategorySubType.MiscUser4
			select othercharge)
		{
			decimal amount = item2.Amount;
			if (isTaxed(item2.ChargeType, (EstimateType)estimate.EstimateId))
			{
				source2 += SFixedDecimal.From(amount);
			}
			else
			{
				source += SFixedDecimal.From(amount);
			}
		}
		_xmsReplacementCost.AssignFrom(source);
		_tmsReplacementCost.AssignFrom(source2);
	}

	private bool isTaxed(ChargeCategorySubType chargecat, EstimateType estid)
	{
		bool flag = false;
		if (Metadata.RateStruct != null)
		{
			ChargeCategory chargeCategory = Metadata.RateStruct.FindChargeCategoryBySubType(chargecat);
			if (chargeCategory != null)
			{
				foreach (TaxType item in chargeCategory.ApplicableTax.ToTaxTypeList())
				{
					RateItem taxRateByType = Metadata.RateStruct.GetTaxRateByType(item, estid, estid);
					flag = taxRateByType != null && taxRateByType.ActualRate > 0m;
					if (flag)
					{
						break;
					}
				}
			}
		}
		return flag;
	}

	private void calculateNetRepairCost()
	{
		Estimate estimate = Metadata.Estimate;
		short lastEstimateId = Metadata.Estimates.Max((Estimate x) => x.EstimateId);
		EstimateState estimateState = Metadata.Estimates.First((Estimate x) => x.EstimateId == lastEstimateId).EstimateState;
		SFixedDecimal sFixedDecimal = SFixedDecimalFactory.CreateTwoZeroDecimal();
		SFixedDecimal sFixedDecimal2 = SFixedDecimal.From(estimate.Properties.AppearanceAllowance);
		SFixedDecimal sFixedDecimal3 = SFixedDecimal.From(estimate.Properties.AppliedRpdAmount);
		SFixedDecimal bettermentTotal = getBettermentTotal(estimate, Metadata.IsVehicleOwnerInsured, lastEstimateId, estimateState, Metadata.LossType, Metadata.ReplacementCostOption);
		sFixedDecimal = _netCost + sFixedDecimal2 - sFixedDecimal3 - bettermentTotal - _deductibleAmount;
		_netRepairCost.AssignFrom(sFixedDecimal);
	}

	private void setApplyBettermentCreditFlag(Estimate estimate, bool vehicleOwnerInsured, short lastEstimateId, EstimateState lastEstimateState, LossType? lossType, bool? replacementCostOption)
	{
		if (lastEstimateId == estimate.EstimateId && lastEstimateState == EstimateState.PRELIMINARY)
		{
			bool flag = lossType.HasValue && lossType == LossType.Collision;
			bool flag2 = lossType.HasValue && lossType == LossType.Comprehensive;
			estimate.ApplyBettermentCredit = vehicleOwnerInsured && (flag | flag2) && replacementCostOption.HasValue && replacementCostOption.Value;
		}
	}

	private SFixedDecimal getBettermentTotal(Estimate estimate, bool vehicleOwnerInsured, short lastEstimateId, EstimateState lastEstimateState, LossType? lossType, bool? replacementCostOption)
	{
		setApplyBettermentCreditFlag(estimate, vehicleOwnerInsured, lastEstimateId, lastEstimateState, lossType, replacementCostOption);
		if (estimate.EstimateId > 50 && !estimate.ApplyBettermentCredit)
		{
			return SFixedDecimal.From(estimate.Totals.BettermentTotal);
		}
		return SFixedDecimalFactory.CreateTwoZeroDecimal();
	}

	private void computePrintImage()
	{
		Estimate estimate = Metadata.Estimate;
		List<Estimate> list = Metadata.Estimates.ToList();
		RateStruct rateStruct = Metadata.RateStruct;
		short num = 100;
		short num2 = 200;
		short num3 = 50;
		if (estimate.EstimateId <= num || estimate.EstimateId >= num2)
		{
			_estimateCalculationPrintImage = null;
			return;
		}
		_estimateCalculationPrintImage = new EstimateCalculationPrintImage();
		short previousEstimateId = (short)((estimate.EstimateId == num + 1) ? (num3 + 1) : (estimate.EstimateId - 1));
		Estimate estimate2 = list.Find((Estimate x) => x.EstimateId == previousEstimateId);
		Guard.RequireIsNotNull(estimate2, "previousEstimate");
		EstimateTotals estimateTotals = EstimateTotals - estimate2.Totals;
		_estimateCalculationPrintImage.TotalSupplementAmount = estimateTotals.RepairCostTotal;
		SFixedDecimal sFixedDecimal = new SFixedDecimal(0L, 2);
		SFixedDecimal suppAdjustment = getSuppAdjustment(estimate, estimate2, rateStruct);
		sFixedDecimal.AssignFrom(suppAdjustment);
		_estimateCalculationPrintImage.SupplementAdjustment = SFixedDecimal.ToDecimal(sFixedDecimal);
		SFixedDecimal source = SFixedDecimal.From(estimateTotals.RepairCostTotal - _estimateCalculationPrintImage.SupplementAdjustment);
		sFixedDecimal.AssignFrom(source);
		_estimateCalculationPrintImage.NetSupplementCost = SFixedDecimal.ToDecimal(sFixedDecimal);
		_estimateCalculationPrintImage.Supplements = getPrintSupplements(estimate, list);
	}

	private SFixedDecimal getSuppAdjustment(Estimate estimate, Estimate previousEstimate, RateStruct rateStruct)
	{
		short lastEstimateId = Metadata.Estimates.Max((Estimate x) => x.EstimateId);
		EstimateState estimateState = Metadata.Estimates.First((Estimate x) => x.EstimateId == lastEstimateId).EstimateState;
		SFixedDecimal bettermentTotal = getBettermentTotal(estimate, Metadata.IsVehicleOwnerInsured, lastEstimateId, estimateState, Metadata.LossType, Metadata.ReplacementCostOption);
		SFixedDecimal bettermentTotal2 = getBettermentTotal(previousEstimate, Metadata.IsVehicleOwnerInsured, lastEstimateId, estimateState, Metadata.LossType, Metadata.ReplacementCostOption);
		SFixedDecimal deductible = GetDeductible(estimate, rateStruct, Metadata.IsVehicleOwnerInsured, Metadata.DeductibleCreditAmount, lastEstimateId, estimateState, Metadata.LossType);
		SFixedDecimal deductible2 = GetDeductible(previousEstimate, rateStruct, Metadata.IsVehicleOwnerInsured, Metadata.DeductibleCreditAmount, lastEstimateId, estimateState, Metadata.LossType);
		SFixedDecimal sFixedDecimal = bettermentTotal - bettermentTotal2;
		SFixedDecimal sFixedDecimal2 = deductible - deductible2;
		SFixedDecimal sFixedDecimal3 = SFixedDecimal.From(estimate.Properties.AppearanceAllowance) - SFixedDecimal.From(previousEstimate.Properties.AppearanceAllowance);
		SFixedDecimal sFixedDecimal4 = SFixedDecimal.From(estimate.Properties.AppliedRpdAmount) - SFixedDecimal.From(previousEstimate.Properties.AppliedRpdAmount);
		return sFixedDecimal + sFixedDecimal2 + sFixedDecimal4 - sFixedDecimal3;
	}

	private EstimateCalulationPrintSupplementCollection getPrintSupplements(Estimate estimate, List<Estimate> estimates)
	{
		EstimateCalulationPrintSupplementCollection estimateCalulationPrintSupplementCollection = new EstimateCalulationPrintSupplementCollection();
		short num = 100;
		short num2 = 50;
		int estimateId;
		for (estimateId = num + 1; estimateId <= estimate.EstimateId; estimateId++)
		{
			EstimateCalculationPrintSupplement estimateCalculationPrintSupplement = new EstimateCalculationPrintSupplement();
			estimateCalculationPrintSupplement.SupplementId = estimateId;
			short prevEstimateId = (short)((estimateId == num + 1) ? (num2 + 1) : (estimateId - 1));
			Estimate estimate2 = estimates.Find((Estimate x) => x.EstimateId == estimateId);
			Estimate estimate3 = estimates.Find((Estimate x) => x.EstimateId == prevEstimateId);
			Guard.RequireIsNotNull(estimate3, "prevEstimate");
			EstimateTotals estimateTotals = ((estimateId != estimate.EstimateId) ? estimate2.Totals : EstimateTotals) - estimate3.Totals;
			estimateCalculationPrintSupplement.SupplementRepairCost = estimateTotals.RepairCostTotal;
			estimateCalulationPrintSupplementCollection.Add(estimateCalculationPrintSupplement);
		}
		return estimateCalulationPrintSupplementCollection;
	}

	protected EstimateTotalCalculator(EstimateTotalCalculatorMetadata metadata)
	{
		Guard.RequireIsNotNull(metadata, "metadata");
		Metadata = metadata;
	}

	public static EstimateComputations Calculate(EstimateTotalCalculatorMetadata metadata)
	{
		EstimateTotalCalculator estimateTotalCalculator = new EstimateTotalCalculator(metadata);
		EstimateReportTotals estimateReportTotals = estimateTotalCalculator.calculateTotals();
		EstimateCalculation estimateCalculations = estimateTotalCalculator.calculateComputations();
		estimateTotalCalculator.setEstimateRootTotals();
		return new EstimateComputations
		{
			EstimateReportTotals = estimateReportTotals,
			EstimateCalculations = estimateCalculations
		};
	}

	protected EstimateReportTotals calculateTotals()
	{
		EstimateTotals = new EstimateReportTotals();
		bool flag = Metadata.Estimate.EstimateType == EstimateType.TotalLoss;
		EstimateType estimateType = (EstimateType)Metadata.Estimates.Max((Estimate x) => x.EstimateId);
		_effectiveStage = (flag ? estimateType : Metadata.Estimate.EstimateType);
		reset();
		calculateLineCharges();
		calculateOtherCharges();
		foreach (EstimateChargeCategoryTotal item in _chargeCategoryTotalCollection)
		{
			item.Combine(Metadata.RateStruct);
		}
		applyPaintMatCapRule();
		calculatePartsMarkupsDiscounts();
		calculateSubtotals();
		calculatePretaxDiscount();
		calculateTaxes();
		calculateNetCost();
		EstimateTotals.PaintMaterialOverCap = shouldUsePaintCap();
		EstimateTotals.PaintMaterialCapAmount = SFixedDecimal.ToDecimal(calculatePaintMaterialCapAmount());
		return EstimateTotals;
	}

	protected EstimateCalculation calculateComputations()
	{
		EstimateCalculations = new EstimateCalculation();
		EstimateCalculations.PrintImage = new EstimateCalculationPrintImage();
		calculatePreTaxAmount();
		calculateOtherChargesAndDiscounts();
		calculateAppliedDeductibleWithCredit();
		calculateMiscReplaceCosts();
		calculateNetPaintSupply();
		calculateNetRepairCost();
		setEstimateTotals();
		computePrintImage();
		computeLaborChargeCollection();
		return EstimateCalculations;
	}

	private void reset()
	{
		EstimateTotals.ChargeCategoryTotalCollection.Clear();
		_chargeCategoryTotalCollection = EstimateTotals.ChargeCategoryTotalCollection;
		EstimateTotals.TaxTotalCollection.Clear();
		_taxTotalCollection = EstimateTotals.TaxTotalCollection;
		EstimateTotals.SubletGlassChargeCategoryTotalCollection.Clear();
		_subletGlassChargeCategoryTotalCollection = EstimateTotals.SubletGlassChargeCategoryTotalCollection;
		EstimateTotals.WithoutSubletGlassTaxTotalCollection.Clear();
		_withoutSubletGlassTaxTotalCollection = EstimateTotals.WithoutSubletGlassTaxTotalCollection;
		EstimateChargeCategoryTotal estimateChargeCategoryTotal = new EstimateChargeCategoryTotal();
		estimateChargeCategoryTotal.ChargeSubType = ChargeCategorySubType.LbrBody;
		estimateChargeCategoryTotal.EffectiveStage = _effectiveStage;
		EstimateTotals.ChargeCategoryTotalCollection.Add(estimateChargeCategoryTotal);
		estimateChargeCategoryTotal = new EstimateChargeCategoryTotal();
		estimateChargeCategoryTotal.ChargeSubType = ChargeCategorySubType.LbrGlass;
		estimateChargeCategoryTotal.EffectiveStage = _effectiveStage;
		EstimateTotals.ChargeCategoryTotalCollection.Add(estimateChargeCategoryTotal);
		estimateChargeCategoryTotal = new EstimateChargeCategoryTotal();
		estimateChargeCategoryTotal.ChargeSubType = ChargeCategorySubType.MiscEpc;
		estimateChargeCategoryTotal.EffectiveStage = _effectiveStage;
		EstimateTotals.ChargeCategoryTotalCollection.Add(estimateChargeCategoryTotal);
		estimateChargeCategoryTotal = new EstimateChargeCategoryTotal();
		estimateChargeCategoryTotal.ChargeSubType = ChargeCategorySubType.MiscTowing;
		estimateChargeCategoryTotal.EffectiveStage = _effectiveStage;
		EstimateTotals.ChargeCategoryTotalCollection.Add(estimateChargeCategoryTotal);
		estimateChargeCategoryTotal = new EstimateChargeCategoryTotal();
		estimateChargeCategoryTotal.ChargeSubType = ChargeCategorySubType.MiscStorage;
		estimateChargeCategoryTotal.EffectiveStage = _effectiveStage;
		EstimateTotals.ChargeCategoryTotalCollection.Add(estimateChargeCategoryTotal);
		EstimateTotals.Reset();
	}

	private static bool canIncludeBodySupply(EstimateRules estimateRules, SFixedDecimal sDecLaborHour, EstimateOperationType operation)
	{
		if (!estimateRules.TotalsRules.AllowBodySupply || sDecLaborHour == SFixedDecimalFactory.OneZeroDecimal)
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
		return flag & flag2;
	}

	private bool shouldUsePaintCap()
	{
		EstimateChargeCategoryTotal estimateChargeCategoryTotal = _chargeCategoryTotalCollection.FindByType(ChargeCategorySubType.MatPaint);
		if (estimateChargeCategoryTotal == null)
		{
			return false;
		}
		SFixedDecimal sFixedDecimal = SFixedDecimalFactory.CreateTwoZeroDecimal();
		SFixedDecimal source = SFixedDecimal.From(estimateChargeCategoryTotal.Amount);
		sFixedDecimal.AssignFrom(source);
		SFixedDecimal sFixedDecimal2 = SFixedDecimalFactory.CreateTwoZeroDecimal();
		source = calculatePaintMaterialCapAmount();
		sFixedDecimal2.AssignFrom(source);
		return sFixedDecimal >= sFixedDecimal2;
	}

	private void setPaintSupplyAmountAndHours(IEstimateLine estimateLine)
	{
		estimateLine.Total.PaintSupplyAmount = 0m;
		estimateLine.Total.PaintSupplyHours = 0m;
		decimal num = (decimal)estimateLine.PaintHours / 10.0m;
		if (estimateLine.MotorData != null && estimateLine.MotorData.IsTypeClearCoatCap && Metadata.EstimateRules.RefinishRules.ClearCoatMaterials == CalculateClearCoatMaterial.ActualHours)
		{
			num = Metadata.Estimate.ClearCoatTotal;
		}
		ChargeCategory chargeCategory = Metadata.RateStruct.FindChargeCategoryBySubType(ChargeCategorySubType.MatPaint);
		if (chargeCategory != null)
		{
			decimal rate = chargeCategory.GetRate(_effectiveStage, (EstimateType)estimateLine.OriginalEstID);
			estimateLine.Total.PaintSupplyHours = num;
			estimateLine.Total.PaintSupplyAmount = estimateLine.ComputeChargeAmount(num, rate);
		}
	}

	private void setLaborAmountAndAdjustmentType(IEstimateLine estimateLine)
	{
		estimateLine.Total.LaborAmount = 0m;
		estimateLine.Total.LaborAdjustmentType = PriceAdjustmentType.None;
		if (estimateLine.LaborHours == 0)
		{
			estimateLine.Total.LaborAmount = 0m;
		}
		ChargeCategory chargeCategory = Metadata.RateStruct.FindChargeCategoryBySubType(estimateLine.LaborChargeCategorySubType);
		if (chargeCategory != null)
		{
			decimal rate = chargeCategory.GetRate(_effectiveStage, (EstimateType)estimateLine.OriginalEstID);
			decimal discountSafe = chargeCategory.GetDiscountSafe(_effectiveStage, _effectiveStage);
			decimal markupSafe = chargeCategory.GetMarkupSafe(_effectiveStage, _effectiveStage);
			decimal units = (decimal)estimateLine.LaborHours / 10.0m;
			estimateLine.Total.LaborAmount = estimateLine.ComputeChargeAmount(units, rate);
			estimateLine.Total.LaborAdjustmentType = estimateLine.ComputeChargeType(discountSafe, markupSafe);
		}
	}

	private void setPaintLaborAmountAndAdjustmentType(IEstimateLine estimateLine)
	{
		estimateLine.Total.PaintLaborAmount = 0m;
		estimateLine.Total.PaintLaborAdjustmentType = PriceAdjustmentType.None;
		ChargeCategory chargeCategory = Metadata.RateStruct.FindChargeCategoryBySubType(ChargeCategorySubType.LbrPaint);
		if (chargeCategory != null)
		{
			decimal rate = chargeCategory.GetRate(_effectiveStage, (EstimateType)estimateLine.OriginalEstID);
			decimal discountSafe = chargeCategory.GetDiscountSafe(_effectiveStage, _effectiveStage);
			decimal markupSafe = chargeCategory.GetMarkupSafe(_effectiveStage, _effectiveStage);
			decimal units = (decimal)estimateLine.PaintHours / 10.0m;
			estimateLine.Total.PaintLaborAmount = estimateLine.ComputeChargeAmount(units, rate);
			estimateLine.Total.PaintLaborAdjustmentType = estimateLine.ComputeChargeType(discountSafe, markupSafe);
		}
	}

	protected void setParentAndRelatedLines(IEstimateLine estimateLine)
	{
		if (estimateLine.GenericLineSource == GenericLineSourceType.Database || estimateLine.GenericLineSource == GenericLineSourceType.ManualAdd)
		{
			IEstimateLine estimateLine2 = Metadata.EstimateLogic.FindParentLineOrDefault(estimateLine);
			if (estimateLine2 != null)
			{
				estimateLine.Total.ParentLineNumber = Metadata.EstimateLogic.FindPosition(estimateLine2) + 1;
			}
		}
		if (!estimateLine.Total.ParentLineNumber.HasValue)
		{
			IEnumerable<IEstimateLine> source = Metadata.EstimateLogic.FindRelatedLines(estimateLine);
			estimateLine.Total.AssociatedLineNumbers = source.Select((IEstimateLine x) => x.LineNumber);
		}
	}

	private static void correctRoundingError(EstimateChargeCategoryTotalCollection ccTotalList, SFixedDecimal sDecDiscount, SFixedDecimal sDecSumedDiscount)
	{
		if (ccTotalList == null)
		{
			return;
		}
		SFixedDecimal sFixedDecimal = SFixedDecimalFactory.CreateTwoZeroDecimal();
		SFixedDecimal source = sDecDiscount - sDecSumedDiscount;
		sFixedDecimal.AssignFrom(source);
		if (sFixedDecimal == SFixedDecimalFactory.TwoZeroDecimal)
		{
			return;
		}
		SFixedDecimal sFixedDecimal2 = ((!(sFixedDecimal < SFixedDecimalFactory.TwoZeroDecimal)) ? new SFixedDecimal(1L, 2) : new SFixedDecimal(-1L, 2));
		foreach (EstimateChargeCategoryTotal ccTotal in ccTotalList)
		{
			if (ccTotal != null)
			{
				if (sFixedDecimal == SFixedDecimalFactory.TwoZeroDecimal)
				{
					break;
				}
				SFixedDecimal sFixedDecimal3 = new SFixedDecimal(1L, 2);
				source = SFixedDecimal.From(ccTotal.Aux);
				if (!(source <= sFixedDecimal3))
				{
					decimal num = SFixedDecimal.ToDecimal(sFixedDecimal2);
					ccTotal.Aux += num;
					source = sFixedDecimal - sFixedDecimal2;
					sFixedDecimal.AssignFrom(source);
				}
			}
		}
	}

	private void calculateLineCharges()
	{
		Estimate estimate = Metadata.Estimate;
		EstimateRules estimateRules = Metadata.EstimateRules;
		bool isCustomerPayOnly = Metadata.IsCustomerPayOnly;
		EstimateType originalStage = EstimateType.Default;
		bool flag = estimate.EstimateId == 40;
		foreach (IEstimateLine item in estimate.Lines.ToList())
		{
			bool isCustomerPay = item.LineData.IsCustomerPay;
			if (!isCustomerPayOnly || isCustomerPay)
			{
				processPartPrice(item);
				processLaborHour(estimateRules, item);
				processPaintHour(item);
				processBetterment(item);
				originalStage = (flag ? _effectiveStage : ((EstimateType)item.OriginalEstID));
				calculateLineTotal(item);
			}
		}
		if (estimateRules.RefinishRules.ClearCoatMaterials == CalculateClearCoatMaterial.ActualHours)
		{
			SFixedDecimal sFixedDecimal = SFixedDecimalFactory.CreateOneZeroDecimal();
			int num = estimate.ClearCoatTotal.ToEstimatingHours();
			SFixedDecimal source = SFixedDecimal.From(Convert.ToDecimal(num));
			sFixedDecimal.AssignFrom(source);
			source = sFixedDecimal / SFixedDecimalFactory.TenForOneDecimal;
			sFixedDecimal.AssignFrom(source);
			SFixedDecimal sFixedDecimal2 = SFixedDecimalFactory.CreateOneZeroDecimal();
			short maxClearCoatHours = estimateRules.RefinishRules.MaxClearCoatHours;
			source = SFixedDecimal.From(Convert.ToDecimal(maxClearCoatHours));
			sFixedDecimal2.AssignFrom(source);
			source = sFixedDecimal2 / SFixedDecimalFactory.TenForOneDecimal;
			sFixedDecimal2.AssignFrom(source);
			if (num >= maxClearCoatHours)
			{
				SFixedDecimal sFixedDecimal3 = SFixedDecimalFactory.CreateOneZeroDecimal();
				source = sFixedDecimal - sFixedDecimal2;
				sFixedDecimal3.AssignFrom(source);
				_chargeCategoryTotalCollection.IncCategoryHours(ChargeCategorySubType.MatPaint, sFixedDecimal3, originalStage, _effectiveStage);
			}
		}
	}

	private void calculateLineTotal(IEstimateLine estimateLine)
	{
		decimal overallDiscountPercent = 0m;
		decimal overallMarkupPercent = 0m;
		decimal estimateGlassPartDiscountPercent = 0m;
		decimal rateHistoryMarkupPercent = 0m;
		bool isPartGlass = estimateLine.IsGlassPart ?? false;
		RateItem taxRateByType = Metadata.RateStruct.GetTaxRateByType(TaxType.Sales, _effectiveStage, _effectiveStage);
		getDiscountAndMarkupPercent(estimateLine, out overallDiscountPercent, out overallMarkupPercent, out estimateGlassPartDiscountPercent, out rateHistoryMarkupPercent);
		setParentAndRelatedLines(estimateLine);
		estimateLine.Total.DisplayPrice = estimateLine.ComputeExtendedPrice();
		estimateLine.Total.OriginalPrice = estimateLine.ComputeOriginalPartPrice();
		estimateLine.Total.ActualPrice = estimateLine.ComputeActualPartPrice(estimateLine.Total.DisplayPrice, overallDiscountPercent, overallMarkupPercent);
		estimateLine.Total.OemPrice = estimateLine.ComputeOemPartPrice();
		estimateLine.Total.AdjustmentAmount = estimateLine.ComputePartAdjustmentAmount(estimateLine.Total.DisplayPrice);
		estimateLine.Total.OverallMarkupPercentage = rateHistoryMarkupPercent;
		estimateLine.Total.OverallMarkupAmount = estimateLine.ComputeOverallMarkupAmount(estimateLine.Total.DisplayPrice, overallMarkupPercent);
		estimateLine.Total.OverallDiscountPercentage = estimateGlassPartDiscountPercent;
		estimateLine.Total.OverallDiscountAmount = estimateLine.ComputeOverallDiscountAmount(estimateLine.Total.DisplayPrice, overallDiscountPercent);
		setLaborAmountAndAdjustmentType(estimateLine);
		setPaintLaborAmountAndAdjustmentType(estimateLine);
		ChargeCategory chargeCategory = Metadata.RateStruct.FindChargeCategoryBySubType(ChargeCategorySubType.MatBodySupplies);
		if (chargeCategory != null && estimateLine.LaborHours > 0 && estimateLine.LaborHours > 0 && !estimateLine.IsLaborIncluded && canIncludeBodySupply(Metadata.EstimateRules, SFixedDecimal.From(Convert.ToDecimal(estimateLine.LaborHours)), estimateLine.LineOperation))
		{
			decimal rate = chargeCategory.GetRate(_effectiveStage, (EstimateType)estimateLine.OriginalEstID);
			decimal num = (decimal)estimateLine.LaborHours / 10.0m;
			estimateLine.Total.BodySupplyAmount = estimateLine.ComputeChargeAmount(num, rate);
			estimateLine.Total.BodySupplyHours = num;
		}
		setPaintSupplyAmountAndHours(estimateLine);
		estimateLine.Total.IsPartGlass = isPartGlass;
		estimateLine.Total.IsPartTaxed = false;
		if (Metadata.RateStruct.FindChargeCategoryBySubType(estimateLine.LineData.PartChargeCategory).IsTaxed(TaxType.Sales) && taxRateByType != null)
		{
			estimateLine.Total.IsPartTaxed = true;
		}
		estimateLine.Total.IsLaborCategoryTaxed = false;
		if (Metadata.RateStruct.FindChargeCategoryBySubType(estimateLine.LaborChargeCategorySubType).IsTaxed(TaxType.Sales) && taxRateByType != null)
		{
			estimateLine.Total.IsLaborCategoryTaxed = true;
		}
		estimateLine.Total.BettermentAmount = getLineBetterment(estimateLine);
		estimateLine.Total.IsBettermentTaxed = isBettermentTaxed(estimateLine, taxRateByType);
	}

	private void getDiscountAndMarkupPercent(IEstimateLine estimateLine, out decimal overallDiscountPercent, out decimal overallMarkupPercent, out decimal estimateGlassPartDiscountPercent, out decimal rateHistoryMarkupPercent)
	{
		overallDiscountPercent = 0m;
		overallMarkupPercent = 0m;
		rateHistoryMarkupPercent = 0m;
		bool flag = estimateLine.LineData.PriceAdjustment.AdjustmentType == PriceAdjustmentType.Discount;
		bool flag2 = estimateLine.LineData.PriceAdjustment.AdjustmentType == PriceAdjustmentType.Markup;
		bool flag3 = estimateLine.IsGlassPart ?? false;
		bool flag4 = estimateLine.PartType == EstimatePartType.Oem && !flag3;
		SFixedDecimal estimateDicountPercent = getEstimateDicountPercent(flag3);
		estimateGlassPartDiscountPercent = SFixedDecimal.ToDecimal(estimateDicountPercent);
		decimal? rateOfHistory = getRateOfHistory(RateHistoryType.PartsMarkup);
		SFixedDecimal dec = SFixedDecimalFactory.CreateTwoZeroDecimal();
		if (rateOfHistory.HasValue)
		{
			rateHistoryMarkupPercent = rateOfHistory.Value;
			dec = SFixedDecimal.From(rateOfHistory.Value);
		}
		if ((!flag && !flag2) & flag4)
		{
			overallDiscountPercent = SFixedDecimal.ToDecimal(estimateDicountPercent);
		}
		if ((!flag && !flag2) & flag3)
		{
			overallDiscountPercent = SFixedDecimal.ToDecimal(estimateDicountPercent);
		}
		if ((!flag && !flag2) & flag4)
		{
			overallMarkupPercent = SFixedDecimal.ToDecimal(dec);
		}
	}

	private SFixedDecimal getEstimateDicountPercent(bool isGlassPart)
	{
		SFixedDecimal sFixedDecimal = SFixedDecimalFactory.CreateTwoZeroDecimal();
		if (!isGlassPart)
		{
			RateHistoryType? rateHistoryType = null;
			if (Metadata.ChapterOrigin == MotorChapterOrigin.Domestic)
			{
				rateHistoryType = RateHistoryType.DomesticPartDiscount;
			}
			else if (Metadata.ChapterOrigin == MotorChapterOrigin.Import)
			{
				rateHistoryType = RateHistoryType.ForeignPartDiscount;
			}
			if (rateHistoryType.HasValue)
			{
				decimal? rateOfHistory = getRateOfHistory(rateHistoryType.Value);
				if (rateOfHistory.HasValue)
				{
					sFixedDecimal.AssignFrom(SFixedDecimal.From(rateOfHistory.Value));
				}
			}
		}
		else
		{
			decimal? rateOfHistory2 = getRateOfHistory(RateHistoryType.GlassPartDiscount);
			if (rateOfHistory2.HasValue)
			{
				SFixedDecimal source = SFixedDecimal.From(rateOfHistory2.Value);
				sFixedDecimal.AssignFrom(source);
			}
		}
		return sFixedDecimal;
	}

	private decimal? getRateOfHistory(RateHistoryType rateHistoryType)
	{
		return Metadata.RateStruct.GetRateOfHistory(rateHistoryType, _effectiveStage, _effectiveStage)?.ActualRate;
	}

	private bool isBettermentTaxed(IEstimateLine estimateLine, RateItem salesTaxRate)
	{
		ChargeCategory chargeCategory = Metadata.RateStruct.FindChargeCategoryBySubType(ChargeCategorySubType.LbrPaint);
		if (estimateLine.LineData.Betterment.AdjustmentType != PriceAdjustmentType.None)
		{
			bool flag = false;
			bool flag2 = estimateLine.LineData.Betterment.IsBettermentForPrice();
			bool flag3 = estimateLine.LineData.Betterment.IsBettermentForLabor();
			bool flag4 = estimateLine.LineData.Betterment.IsBettermentForPaint();
			if (flag2)
			{
				flag = estimateLine.Total.IsPartTaxed;
			}
			if (!flag & flag3)
			{
				flag = estimateLine.Total.IsLaborCategoryTaxed;
			}
			if ((!flag & flag4) && chargeCategory.IsTaxed(TaxType.Sales) && salesTaxRate != null)
			{
				flag = true;
			}
			return flag;
		}
		return false;
	}

	private void processPartPrice(IEstimateLine estimateLine)
	{
		SFixedDecimal sFixedDecimal = SFixedDecimalFactory.CreateTwoZeroDecimal();
		if (estimateLine.IsPriceIncluded || (decimal)estimateLine.PartPrice == 0m)
		{
			return;
		}
		SFixedDecimal source = SFixedDecimal.From(estimateLine.PartQuantity * estimateLine.PartPrice);
		sFixedDecimal.AssignFrom(source);
		source = sFixedDecimal / SFixedDecimalFactory.HundredForTwoDecimal;
		sFixedDecimal.AssignFrom(source);
		bool flag = estimateLine.IsGlassPart ?? false;
		bool isSubletGlassLine = estimateLine.LineData.IsSubletGlassLine;
		bool flag2 = estimateLine.LineData.PriceAdjustment != null && estimateLine.LineData.PriceAdjustment.AdjustmentType != PriceAdjustmentType.None;
		if (flag)
		{
			source = _partGlass + sFixedDecimal;
			_partGlass.AssignFrom(source);
			if (isSubletGlassLine)
			{
				source = _subletGlass + sFixedDecimal;
				_subletGlassNoAdjustment.AssignFrom(source);
			}
			if (!flag2)
			{
				source = _partGlassNoAdjustment + sFixedDecimal;
				_partGlassNoAdjustment.AssignFrom(source);
				if (isSubletGlassLine)
				{
					source = _subletGlassNoAdjustment + sFixedDecimal;
					_subletGlassNoAdjustment.AssignFrom(source);
				}
			}
			flag = true;
		}
		if (!flag && !flag2 && estimateLine.PartType == EstimatePartType.Oem)
		{
			source = _partOther + sFixedDecimal;
			_partOther.AssignFrom(source);
		}
		EstimatePartType partType = estimateLine.PartType;
		EstimateOperationType lineOperation = estimateLine.LineOperation;
		switch (estimateLine.LineData.PartChargeCategory)
		{
		case ChargeCategorySubType.PartStd:
			_chargeCategoryTotalCollection.IncAmount(ChargeCategorySubType.PartStd, sFixedDecimal, _effectiveStage);
			if (isSubletGlassLine)
			{
				_subletGlassChargeCategoryTotalCollection.IncAmount(ChargeCategorySubType.PartStd, sFixedDecimal, _effectiveStage);
			}
			if (!flag)
			{
				source = _partStandard + sFixedDecimal;
				_partStandard.AssignFrom(source);
			}
			else if (!flag2)
			{
				source = _partStdGlassNoAdjustment + sFixedDecimal;
				_partStdGlassNoAdjustment.AssignFrom(source);
				if (isSubletGlassLine)
				{
					source = _subletGlassStdNoAdjustment + sFixedDecimal;
					_subletGlassStdNoAdjustment.AssignFrom(source);
				}
			}
			if (!flag && !flag2 && partType == EstimatePartType.Oem)
			{
				_chargeCategoryTotalCollection.IncAuxAmount(ChargeCategorySubType.PartStd, sFixedDecimal, _effectiveStage);
			}
			if (lineOperation == EstimateOperationType.Pdr)
			{
				source = _pdrStandard + sFixedDecimal;
				_pdrStandard.AssignFrom(source);
			}
			break;
		case ChargeCategorySubType.PartMiscTaxed:
			_chargeCategoryTotalCollection.IncAmount(ChargeCategorySubType.PartMiscTaxed, sFixedDecimal, _effectiveStage);
			if (isSubletGlassLine)
			{
				_subletGlassChargeCategoryTotalCollection.IncAmount(ChargeCategorySubType.PartMiscTaxed, sFixedDecimal, _effectiveStage);
			}
			if (!flag)
			{
				source = _partMisc + sFixedDecimal;
				_partMisc.AssignFrom(source);
			}
			else if (!flag2)
			{
				source = _partMiscTaxedGlassNoAdjustment + sFixedDecimal;
				_partMiscTaxedGlassNoAdjustment.AssignFrom(source);
				if (isSubletGlassLine)
				{
					source = _subletGlassMiscTaxedNoAdjustment + sFixedDecimal;
					_subletGlassMiscTaxedNoAdjustment.AssignFrom(source);
				}
			}
			if (!flag && !flag2 && partType == EstimatePartType.Oem)
			{
				_chargeCategoryTotalCollection.IncAuxAmount(ChargeCategorySubType.PartMiscTaxed, sFixedDecimal, _effectiveStage);
			}
			if (lineOperation == EstimateOperationType.Pdr)
			{
				source = _pdrMiscTaxed + sFixedDecimal;
				_pdrMiscTaxed.AssignFrom(source);
			}
			break;
		case ChargeCategorySubType.PartMiscUntaxed:
			_chargeCategoryTotalCollection.IncAmount(ChargeCategorySubType.PartMiscUntaxed, sFixedDecimal, _effectiveStage);
			if (isSubletGlassLine)
			{
				_subletGlassChargeCategoryTotalCollection.IncAmount(ChargeCategorySubType.PartMiscUntaxed, sFixedDecimal, _effectiveStage);
			}
			if (!flag)
			{
				source = _partMiscNonTaxed + sFixedDecimal;
				_partMiscNonTaxed.AssignFrom(source);
			}
			else if (!flag2)
			{
				source = _partMiscNonTaxedGlassNoAdjustment + sFixedDecimal;
				_partMiscNonTaxedGlassNoAdjustment.AssignFrom(source);
				if (isSubletGlassLine)
				{
					source = _subletGlassMiscNonTaxedNoAdjustment + sFixedDecimal;
					_subletGlassMiscNonTaxedNoAdjustment.AssignFrom(source);
				}
			}
			if (!flag && !flag2 && partType == EstimatePartType.Oem)
			{
				_chargeCategoryTotalCollection.IncAuxAmount(ChargeCategorySubType.PartMiscUntaxed, sFixedDecimal, _effectiveStage);
			}
			if (lineOperation == EstimateOperationType.Pdr)
			{
				source = _pdrMiscNonTaxed + sFixedDecimal;
				_pdrMiscNonTaxed.AssignFrom(source);
			}
			break;
		}
	}

	private void processLaborHour(EstimateRules estimateRules, IEstimateLine estimateLine)
	{
		EstimateType originalStage = EnumUtility.FromValue<EstimateType>(estimateLine.OriginalEstID);
		if (Metadata.Estimate.EstimateType == EstimateType.UnrelatedPriorDamage || Metadata.Estimate.EstimateType == EstimateType.RelatedPriorDamage || Metadata.Estimate.EstimateType == EstimateType.TotalLoss || Metadata.Estimate.EstimateType >= EstimateType.CentralReviewRedline)
		{
			originalStage = _effectiveStage;
		}
		if (!estimateLine.IsLaborIncluded)
		{
			EstimateOperationType lineOperation = estimateLine.LineOperation;
			SFixedDecimal sFixedDecimal = SFixedDecimalFactory.CreateOneZeroDecimal();
			SFixedDecimal source = SFixedDecimal.From(Convert.ToDecimal(estimateLine.LaborHours));
			sFixedDecimal.AssignFrom(source);
			source = sFixedDecimal / SFixedDecimalFactory.TenForOneDecimal;
			sFixedDecimal.AssignFrom(source);
			if (sFixedDecimal != SFixedDecimalFactory.OneZeroDecimal)
			{
				_chargeCategoryTotalCollection.IncCategoryHours(estimateLine.LaborChargeCategorySubType, sFixedDecimal, originalStage, _effectiveStage);
			}
			if (canIncludeBodySupply(estimateRules, sFixedDecimal, lineOperation))
			{
				_chargeCategoryTotalCollection.IncCategoryHours(ChargeCategorySubType.MatBodySupplies, sFixedDecimal, originalStage, _effectiveStage);
			}
		}
	}

	private void processPaintHour(IEstimateLine estimateLine)
	{
		EstimateType originalStage = EnumUtility.FromValue<EstimateType>(estimateLine.OriginalEstID);
		if (Metadata.Estimate.EstimateType == EstimateType.UnrelatedPriorDamage || Metadata.Estimate.EstimateType == EstimateType.RelatedPriorDamage || Metadata.Estimate.EstimateType == EstimateType.TotalLoss)
		{
			originalStage = _effectiveStage;
		}
		if (!estimateLine.IsPaintIncluded)
		{
			SFixedDecimal sFixedDecimal = SFixedDecimalFactory.CreateOneZeroDecimal();
			SFixedDecimal source = SFixedDecimal.From(Convert.ToDecimal(estimateLine.PaintHours));
			sFixedDecimal.AssignFrom(source);
			source = sFixedDecimal / SFixedDecimalFactory.TenForOneDecimal;
			sFixedDecimal.AssignFrom(source);
			if (sFixedDecimal != SFixedDecimalFactory.OneZeroDecimal)
			{
				_chargeCategoryTotalCollection.IncCategoryHours(ChargeCategorySubType.LbrPaint, sFixedDecimal, originalStage, _effectiveStage);
				_chargeCategoryTotalCollection.IncCategoryHours(ChargeCategorySubType.MatPaint, sFixedDecimal, originalStage, _effectiveStage);
			}
		}
	}

	private void calculateOtherCharges()
	{
		Estimate estimate = Metadata.Estimate;
		RateStruct rateStruct = Metadata.RateStruct;
		SFixedDecimal sFixedDecimal = SFixedDecimalFactory.CreateTwoZeroDecimal();
		foreach (EstimateOtherCharge item in estimate.OtherCharges.ToList())
		{
			ChargeCategorySubType chargeType = item.ChargeType;
			SFixedDecimal sFixedDecimal2 = SFixedDecimal.From(Convert.ToDecimal(item.Quantity));
			SFixedDecimal sFixedDecimal3 = SFixedDecimal.From(Convert.ToDecimal(item.UnitPrice));
			sFixedDecimal = sFixedDecimal2 * sFixedDecimal3;
			SFixedDecimal sFixedDecimal4 = SFixedDecimalFactory.CreateTwoZeroDecimal();
			sFixedDecimal4.AssignFrom(sFixedDecimal);
			if (!(sFixedDecimal4 == SFixedDecimalFactory.TwoZeroDecimal))
			{
				_chargeCategoryTotalCollection.IncAmount(chargeType, sFixedDecimal4, _effectiveStage);
				ChargeCategory chargeCategory = rateStruct.FindChargeCategoryBySubType(chargeType);
				if (chargeCategory != null)
				{
					sFixedDecimal = SFixedDecimal.From(chargeCategory.GetDiscount(_effectiveStage, _effectiveStage));
					SFixedDecimal sFixedDecimal5 = new SFixedDecimal(0L, 3);
					sFixedDecimal5.AssignFrom(sFixedDecimal);
					sFixedDecimal = sFixedDecimal5 / SFixedDecimalFactory.HundredForTwoDecimal;
					sFixedDecimal5.AssignFrom(sFixedDecimal);
					SFixedDecimal sFixedDecimal6 = SFixedDecimalFactory.CreateTwoZeroDecimal();
					sFixedDecimal = sFixedDecimal4 * sFixedDecimal5;
					sFixedDecimal6.AssignFrom(sFixedDecimal);
					decimal num = SFixedDecimal.ToDecimal(sFixedDecimal6);
					_chargeCategoryTotalCollection.IncDiscount(chargeType, num, _effectiveStage);
					_chargeCategoryTotalCollection.IncAmount(chargeType, -num, _effectiveStage);
				}
			}
		}
	}

	private void applyPaintMatCapRule()
	{
		EstimateChargeCategoryTotal estimateChargeCategoryTotal = _chargeCategoryTotalCollection.FirstOrDefault((EstimateChargeCategoryTotal x) => x.ChargeSubType == ChargeCategorySubType.MatPaint);
		if (estimateChargeCategoryTotal != null)
		{
			SFixedDecimal sFixedDecimal = calculatePaintMaterialCapAmount();
			decimal amount = estimateChargeCategoryTotal.Amount;
			SFixedDecimal sFixedDecimal2 = SFixedDecimal.From(amount);
			if (sFixedDecimal2 > sFixedDecimal)
			{
				sFixedDecimal2 = sFixedDecimal - sFixedDecimal2;
				amount = SFixedDecimal.ToDecimal(sFixedDecimal2);
				_chargeCategoryTotalCollection.IncAmount(ChargeCategorySubType.MatPaint, amount, _effectiveStage);
			}
		}
	}

	private SFixedDecimal calculatePaintMaterialCapAmount()
	{
		int num;
		if (Metadata.IsThreeStagePaint)
		{
			num = Metadata.EstimateRules.RefinishRules.MaxThreeStagePaintSupplies;
		}
		else
		{
			num = ((!Metadata.IsTwoStagePaint) ? Metadata.EstimateRules.RefinishRules.MaxOneStagePaintSupplies : Metadata.EstimateRules.RefinishRules.MaxTwoStagePaintSupplies);
		}
		if (Metadata.IsTwoTonePaint)
		{
			num += Metadata.EstimateRules.RefinishRules.MaxTwoTonePaintSupplies;
		}
		return new SFixedDecimal(num, 2);
	}

	private void calculatePartsMarkupsDiscounts()
	{
		_glassDiscountAmount = SFixedDecimalFactory.CreateTwoZeroDecimal();
		_subletGlassGlassDiscount = SFixedDecimalFactory.CreateTwoZeroDecimal();
		_partDiscountAmount = SFixedDecimalFactory.CreateTwoZeroDecimal();
		_partMarkupAmount = SFixedDecimalFactory.CreateTwoZeroDecimal();
		if (_partGlassNoAdjustment.IsNumber)
		{
			decimal? rateOfHistoryAsPercent = Metadata.RateStruct.GetRateOfHistoryAsPercent(RateHistoryType.GlassPartDiscount, _effectiveStage, _effectiveStage);
			if (!rateOfHistoryAsPercent.HasValue)
			{
				return;
			}
			SFixedDecimal sDecGlassDiscRate = SFixedDecimal.From(rateOfHistoryAsPercent.Value);
			SFixedDecimal source = calculateGlassDiscount(_chargeCategoryTotalCollection, sDecGlassDiscRate, _partStdGlassNoAdjustment, _partMiscTaxedGlassNoAdjustment, _partMiscNonTaxedGlassNoAdjustment);
			_glassDiscountAmount.AssignFrom(source);
			if (_subletGlassNoAdjustment.IsNumber)
			{
				source = calculateGlassDiscount(_subletGlassChargeCategoryTotalCollection, sDecGlassDiscRate, _subletGlassStdNoAdjustment, _subletGlassMiscTaxedNoAdjustment, _subletGlassMiscNonTaxedNoAdjustment);
				_subletGlassGlassDiscount.AssignFrom(source);
			}
		}
		if (_partOther.IsNumber)
		{
			RateHistoryType rateHistoryType = RateHistoryType.ForeignPartDiscount;
			if (Metadata.ChapterOrigin == MotorChapterOrigin.Domestic)
			{
				rateHistoryType = RateHistoryType.DomesticPartDiscount;
			}
			decimal? rateOfHistoryAsPercent2 = Metadata.RateStruct.GetRateOfHistoryAsPercent(rateHistoryType, _effectiveStage, _effectiveStage);
			SFixedDecimal sDecPartDiscRate = SFixedDecimalFactory.CreateTwoZeroDecimal();
			if (rateOfHistoryAsPercent2.HasValue)
			{
				sDecPartDiscRate = SFixedDecimal.From(rateOfHistoryAsPercent2.Value);
			}
			decimal? rateOfHistoryAsPercent3 = Metadata.RateStruct.GetRateOfHistoryAsPercent(RateHistoryType.PartsMarkup, _effectiveStage, _effectiveStage);
			Guard.Require(rateOfHistoryAsPercent3.HasValue, "PartMarkupRate is NULL");
			SFixedDecimal sDecPartMarkupRate = SFixedDecimal.From(rateOfHistoryAsPercent3.Value);
			calculateOtherPartsMarkupsDiscounts(_chargeCategoryTotalCollection, sDecPartMarkupRate, sDecPartDiscRate, out _partMarkupAmount, out _partDiscountAmount);
			SFixedDecimal sDecPartsMarkup = SFixedDecimalFactory.CreateTwoZeroDecimal();
			SFixedDecimal sDecPartsDiscount = SFixedDecimalFactory.CreateTwoZeroDecimal();
			calculateOtherPartsMarkupsDiscounts(_subletGlassChargeCategoryTotalCollection, sDecPartMarkupRate, sDecPartDiscRate, out sDecPartsMarkup, out sDecPartsDiscount);
		}
	}

	private static void calculateOtherPartsMarkupsDiscounts(EstimateChargeCategoryTotalCollection ccTotalList, SFixedDecimal sDecPartMarkupRate, SFixedDecimal sDecPartDiscRate, out SFixedDecimal sDecPartsMarkup, out SFixedDecimal sDecPartsDiscount)
	{
		sDecPartsMarkup = SFixedDecimalFactory.CreateTwoZeroDecimal();
		sDecPartsDiscount = SFixedDecimalFactory.CreateTwoZeroDecimal();
		if (ccTotalList == null)
		{
			return;
		}
		foreach (ChargeCategorySubType item in (from ChargeCategorySubType x in Enum.GetValues(typeof(ChargeCategorySubType))
			where x.GetGroupName() == "Part"
			select x).ToList())
		{
			EstimateChargeCategoryTotal estimateChargeCategoryTotal = ccTotalList.FindByType(item);
			if (estimateChargeCategoryTotal != null)
			{
				SFixedDecimal sFixedDecimal = SFixedDecimalFactory.CreateTwoZeroDecimal();
				SFixedDecimal sFixedDecimal2 = SFixedDecimal.From(estimateChargeCategoryTotal.Aux);
				SFixedDecimal source = sFixedDecimal2 * sDecPartDiscRate;
				sFixedDecimal.AssignFrom(source);
				source = sDecPartsDiscount + sFixedDecimal;
				sDecPartsDiscount.AssignFrom(source);
				decimal num = SFixedDecimal.ToDecimal(sFixedDecimal);
				estimateChargeCategoryTotal.Discount += num;
				source = sFixedDecimal2 * sDecPartMarkupRate;
				sFixedDecimal.AssignFrom(source);
				source = sDecPartsMarkup + sFixedDecimal;
				sDecPartsMarkup.AssignFrom(source);
				decimal num2 = SFixedDecimal.ToDecimal(sFixedDecimal);
				estimateChargeCategoryTotal.Discount -= num2;
				num = estimateChargeCategoryTotal.Discount;
				estimateChargeCategoryTotal.Amount -= num;
			}
		}
	}

	private static SFixedDecimal calculateGlassDiscount(EstimateChargeCategoryTotalCollection ccTotalList, SFixedDecimal sDecGlassDiscRate, SFixedDecimal sDecStandardNoAdjustment, SFixedDecimal sDecMiscTaxedNoAdjustment, SFixedDecimal sDecMiscNonTaxedNoAdjustment)
	{
		SFixedDecimal sFixedDecimal = SFixedDecimalFactory.CreateTwoZeroDecimal();
		foreach (ChargeCategorySubType item in (from ChargeCategorySubType x in Enum.GetValues(typeof(ChargeCategorySubType))
			where x.GetGroupName() == "Part"
			select x).ToList())
		{
			EstimateChargeCategoryTotal estimateChargeCategoryTotal = ccTotalList.FindByType(item);
			if (estimateChargeCategoryTotal != null)
			{
				SFixedDecimal sFixedDecimal2 = SFixedDecimalFactory.CreateTwoZeroDecimal();
				switch (item)
				{
				case ChargeCategorySubType.PartMiscTaxed:
					sFixedDecimal2.AssignFrom(sDecMiscTaxedNoAdjustment);
					break;
				case ChargeCategorySubType.PartMiscUntaxed:
					sFixedDecimal2.AssignFrom(sDecMiscNonTaxedNoAdjustment);
					break;
				case ChargeCategorySubType.PartStd:
					sFixedDecimal2.AssignFrom(sDecStandardNoAdjustment);
					break;
				}
				SFixedDecimal sFixedDecimal3 = SFixedDecimalFactory.CreateTwoZeroDecimal();
				SFixedDecimal source = sFixedDecimal2 * sDecGlassDiscRate;
				sFixedDecimal3.AssignFrom(source);
				decimal num = SFixedDecimal.ToDecimal(sFixedDecimal3);
				estimateChargeCategoryTotal.Discount += num;
				source = sFixedDecimal + sFixedDecimal3;
				sFixedDecimal.AssignFrom(source);
			}
		}
		return sFixedDecimal;
	}

	private void calculateSubtotals()
	{
		foreach (EstimateChargeCategoryTotal item in _chargeCategoryTotalCollection)
		{
			ChargeCategoryType? chargeCategoryType = null;
			ChargeCategory chargeCategory = Metadata.RateStruct.FindChargeCategoryBySubType(item.ChargeSubType);
			if (chargeCategory != null)
			{
				chargeCategoryType = chargeCategory.Type;
			}
			else
			{
				switch (item.ChargeSubType)
				{
				case ChargeCategorySubType.MiscEpc:
				case ChargeCategorySubType.MiscStorage:
				case ChargeCategorySubType.MiscTowing:
				case ChargeCategorySubType.MiscUser1:
				case ChargeCategorySubType.MiscUser2:
				case ChargeCategorySubType.MiscUser3:
				case ChargeCategorySubType.MiscUser4:
					chargeCategoryType = ChargeCategoryType.Misc;
					break;
				}
			}
			if (chargeCategoryType.HasValue)
			{
				SFixedDecimal sFixedDecimal = SFixedDecimal.From(item.Amount);
				switch (chargeCategoryType)
				{
				case ChargeCategoryType.Labor:
				{
					SFixedDecimal source = _laborSubtotal + sFixedDecimal;
					_laborSubtotal.AssignFrom(source);
					break;
				}
				case ChargeCategoryType.Parts:
				{
					SFixedDecimal source = _partsSubtotal + sFixedDecimal;
					_partsSubtotal.AssignFrom(source);
					break;
				}
				case ChargeCategoryType.Materials:
				{
					SFixedDecimal source = _materialsSubtotal + sFixedDecimal;
					_materialsSubtotal.AssignFrom(source);
					break;
				}
				case ChargeCategoryType.Misc:
				{
					SFixedDecimal source = _miscSubtotal + sFixedDecimal;
					_miscSubtotal.AssignFrom(source);
					break;
				}
				}
			}
		}
		_subtotal = _laborSubtotal + _partsSubtotal + _materialsSubtotal + _miscSubtotal;
		foreach (EstimateChargeCategoryTotal item2 in _subletGlassChargeCategoryTotalCollection)
		{
			SFixedDecimal sFixedDecimal2 = SFixedDecimal.From(item2.Amount);
			SFixedDecimal source2 = _subletGlassSubtotal + sFixedDecimal2;
			_subletGlassSubtotal.AssignFrom(source2);
		}
	}

	private void calculatePretaxDiscount()
	{
		_pretaxDiscount = SFixedDecimalFactory.CreateTwoZeroDecimal();
		_subletGlassPretaxDiscount = SFixedDecimalFactory.CreateTwoZeroDecimal();
		if (Metadata.RateStruct == null)
		{
			return;
		}
		RateItem rateOfHistory = Metadata.RateStruct.GetRateOfHistory(RateHistoryType.BottomLineDiscount, _effectiveStage, _effectiveStage);
		if (rateOfHistory == null)
		{
			return;
		}
		SFixedDecimal source = SFixedDecimal.From(rateOfHistory.ActualRate);
		SFixedDecimal sFixedDecimal = new SFixedDecimal(0L, 8);
		sFixedDecimal.AssignFrom(source);
		if (rateOfHistory.IsByPercentage)
		{
			source = sFixedDecimal / SFixedDecimalFactory.HundredForTwoDecimal;
			sFixedDecimal.AssignFrom(source);
			source = sFixedDecimal * _subtotal;
			_pretaxDiscount.AssignFrom(source);
		}
		else if (sFixedDecimal < _subtotal)
		{
			_pretaxDiscount.AssignFrom(sFixedDecimal);
			source = sFixedDecimal / _subtotal;
			sFixedDecimal.AssignFrom(source);
		}
		else
		{
			sFixedDecimal = new SFixedDecimal(0L, 8);
		}
		_chargeCategoryTotalCollection.ResetAux();
		_subletGlassChargeCategoryTotalCollection.ResetAux();
		if (!(_pretaxDiscount == SFixedDecimalFactory.TwoZeroDecimal) && !(_pretaxDiscount == SFixedDecimal.Null))
		{
			SFixedDecimal sFixedDecimal2 = SFixedDecimalFactory.CreateTwoZeroDecimal();
			source = distributePretaxDiscToChargeCatTotal(_chargeCategoryTotalCollection, sFixedDecimal);
			sFixedDecimal2.AssignFrom(source);
			correctRoundingError(_chargeCategoryTotalCollection, _pretaxDiscount, sFixedDecimal2);
			if (!(_subletGlassSubtotal == SFixedDecimalFactory.TwoZeroDecimal) && !(_subletGlassSubtotal == SFixedDecimal.Null))
			{
				source = _subletGlassSubtotal * sFixedDecimal;
				_subletGlassPretaxDiscount.AssignFrom(source);
				source = distributePretaxDiscToChargeCatTotal(_subletGlassChargeCategoryTotalCollection, sFixedDecimal);
				sFixedDecimal2.AssignFrom(source);
				correctRoundingError(_subletGlassChargeCategoryTotalCollection, _subletGlassPretaxDiscount, sFixedDecimal2);
			}
		}
	}

	private void calculateTaxes()
	{
		_taxesSubtotal = SFixedDecimalFactory.CreateTwoZeroDecimal();
		_subletGlassTaxAdjustment = SFixedDecimalFactory.CreateTwoZeroDecimal();
		_withoutSubletGlassTaxSubtotal = SFixedDecimalFactory.CreateTwoZeroDecimal();
		fillTaxTotalCollection(_chargeCategoryTotalCollection, _taxTotalCollection);
		SFixedDecimal source = calculateTaxSubtotal(_taxTotalCollection);
		_taxesSubtotal.AssignFrom(source);
		if (_subletGlassSubtotal == SFixedDecimalFactory.TwoZeroDecimal || _subletGlassSubtotal == SFixedDecimal.Null)
		{
			return;
		}
		EstimateChargeCategoryTotalCollection estimateChargeCategoryTotalCollection = new EstimateChargeCategoryTotalCollection();
		foreach (EstimateChargeCategoryTotal item in _chargeCategoryTotalCollection)
		{
			EstimateChargeCategoryTotal estimateChargeCategoryTotal = _subletGlassChargeCategoryTotalCollection.FindByType(item.ChargeSubType);
			if (estimateChargeCategoryTotal == null)
			{
				estimateChargeCategoryTotalCollection.Add(item);
				continue;
			}
			EstimateChargeCategoryTotal estimateChargeCategoryTotal2 = new EstimateChargeCategoryTotal();
			estimateChargeCategoryTotal2.ChargeSubType = item.ChargeSubType;
			estimateChargeCategoryTotal2.EffectiveStage = _effectiveStage;
			SFixedDecimal sFixedDecimal = SFixedDecimalFactory.CreateTwoZeroDecimal();
			decimal amount = item.Amount;
			source = SFixedDecimal.From(amount);
			sFixedDecimal.AssignFrom(source);
			SFixedDecimal sFixedDecimal2 = SFixedDecimalFactory.CreateTwoZeroDecimal();
			decimal aux = item.Aux;
			source = SFixedDecimal.From(aux);
			sFixedDecimal2.AssignFrom(source);
			SFixedDecimal sFixedDecimal3 = SFixedDecimalFactory.CreateTwoZeroDecimal();
			source = SFixedDecimal.From(estimateChargeCategoryTotal.Amount);
			sFixedDecimal3.AssignFrom(source);
			SFixedDecimal sFixedDecimal4 = SFixedDecimalFactory.CreateTwoZeroDecimal();
			source = SFixedDecimal.From(estimateChargeCategoryTotal.Aux);
			sFixedDecimal4.AssignFrom(source);
			SFixedDecimal sFixedDecimal5 = SFixedDecimalFactory.CreateTwoZeroDecimal();
			source = sFixedDecimal - sFixedDecimal3;
			sFixedDecimal5.AssignFrom(source);
			amount = SFixedDecimal.ToDecimal(sFixedDecimal5);
			estimateChargeCategoryTotal2.Amount = amount;
			SFixedDecimal sFixedDecimal6 = SFixedDecimalFactory.CreateTwoZeroDecimal();
			source = sFixedDecimal2 - sFixedDecimal4;
			sFixedDecimal6.AssignFrom(source);
			aux = SFixedDecimal.ToDecimal(sFixedDecimal6);
			estimateChargeCategoryTotal2.Aux = aux;
			estimateChargeCategoryTotalCollection.Add(estimateChargeCategoryTotal2);
		}
		fillTaxTotalCollection(estimateChargeCategoryTotalCollection, _withoutSubletGlassTaxTotalCollection);
		source = calculateTaxSubtotal(_withoutSubletGlassTaxTotalCollection);
		_withoutSubletGlassTaxSubtotal.AssignFrom(source);
		source = _taxesSubtotal - _withoutSubletGlassTaxSubtotal;
		_subletGlassTaxAdjustment.AssignFrom(source);
	}

	private IEnumerable<TaxType> getTaxTypeList(ChargeCategory chargeCategory)
	{
		EstimateTaxTotalCollection taxTotalCollection = Metadata.Estimate.Totals.TaxTotalCollection;
		List<TaxType> list = chargeCategory.ApplicableTax.ToTaxTypeList().ToList();
		List<TaxType> list2 = new List<TaxType>();
		foreach (EstimateTaxTotal item in taxTotalCollection)
		{
			if (!list2.Contains(item.TaxType) && list.Contains(item.TaxType))
			{
				list2.Add(item.TaxType);
			}
		}
		foreach (TaxType item2 in list)
		{
			if (!list2.Contains(item2))
			{
				list2.Add(item2);
			}
		}
		return list2;
	}

	private void fillTaxTotalCollection(EstimateChargeCategoryTotalCollection ccTotalList, EstimateTaxTotalCollection taxTotalList)
	{
		foreach (EstimateChargeCategoryTotal ccTotal in ccTotalList)
		{
			ChargeCategory chargeCategory = Metadata.RateStruct.FindChargeCategoryBySubType(ccTotal.ChargeSubType);
			if (chargeCategory == null)
			{
				continue;
			}
			SFixedDecimal sFixedDecimal = SFixedDecimalFactory.CreateTwoZeroDecimal();
			SFixedDecimal source = SFixedDecimal.From(ccTotal.Amount);
			sFixedDecimal.AssignFrom(source);
			SFixedDecimal sFixedDecimal2 = SFixedDecimalFactory.CreateTwoZeroDecimal();
			source = SFixedDecimal.From(ccTotal.Aux);
			sFixedDecimal2.AssignFrom(source);
			SFixedDecimal sFixedDecimal3 = SFixedDecimalFactory.CreateTwoZeroDecimal();
			source = sFixedDecimal - sFixedDecimal2;
			sFixedDecimal3.AssignFrom(source);
			foreach (TaxType taxType in getTaxTypeList(chargeCategory))
			{
				EstimateTaxTotal estimateTaxTotal = taxTotalList.FirstOrDefault((EstimateTaxTotal x) => x.TaxType == taxType);
				if (estimateTaxTotal == null)
				{
					estimateTaxTotal = new EstimateTaxTotal();
					estimateTaxTotal.TaxType = taxType;
					estimateTaxTotal.EffectiveStage = _effectiveStage;
					taxTotalList.Add(estimateTaxTotal);
				}
				decimal num = SFixedDecimal.ToDecimal(sFixedDecimal3);
				estimateTaxTotal.TaxableAmount += num;
			}
		}
	}

	private SFixedDecimal calculateTaxSubtotal(EstimateTaxTotalCollection taxTotalList)
	{
		SFixedDecimal sFixedDecimal = SFixedDecimalFactory.CreateTwoZeroDecimal();
		foreach (EstimateTaxTotal taxTotal in taxTotalList)
		{
			RateItem taxRateByType = Metadata.RateStruct.GetTaxRateByType(taxTotal.TaxType, _effectiveStage, _effectiveStage);
			if (taxRateByType != null)
			{
				taxTotal.Calculate(taxRateByType);
				SFixedDecimal sFixedDecimal2 = SFixedDecimal.From(taxTotal.Amount);
				sFixedDecimal2 = sFixedDecimal + sFixedDecimal2;
				sFixedDecimal.AssignFrom(sFixedDecimal2);
			}
		}
		return sFixedDecimal;
	}

	private static SFixedDecimal distributePretaxDiscToChargeCatTotal(EstimateChargeCategoryTotalCollection ccTotalList, SFixedDecimal sDecPreTaxDiscRate)
	{
		SFixedDecimal result = SFixedDecimalFactory.CreateTwoZeroDecimal();
		foreach (EstimateChargeCategoryTotal ccTotal in ccTotalList)
		{
			SFixedDecimal sFixedDecimal = SFixedDecimalFactory.CreateTwoZeroDecimal();
			decimal amount = ccTotal.Amount;
			SFixedDecimal source = SFixedDecimal.From(amount);
			sFixedDecimal.AssignFrom(source);
			source = sFixedDecimal * sDecPreTaxDiscRate;
			sFixedDecimal.AssignFrom(source);
			result += sFixedDecimal;
			amount = SFixedDecimal.ToDecimal(sFixedDecimal);
			ccTotal.Aux += amount;
		}
		return result;
	}

	private void calculateOtherChargesAndDiscounts()
	{
		RateStruct rateStruct = Metadata.RateStruct;
		SFixedDecimal sFixedDecimal = SFixedDecimalFactory.CreateTwoZeroDecimal();
		ChargeCategorySubType chargeCategorySubType = ChargeCategorySubType.LbrBody;
		while ((int)chargeCategorySubType < 28)
		{
			EstimateChargeCategoryTotal estimateChargeCategoryTotal = _chargeCategoryTotalCollection.FindByType(chargeCategorySubType);
			if (estimateChargeCategoryTotal != null && rateStruct.FindChargeCategoryBySubType(chargeCategorySubType) != null)
			{
				SFixedDecimal sFixedDecimal2 = SFixedDecimal.From(estimateChargeCategoryTotal.Amount);
				SFixedDecimal sFixedDecimal3 = SFixedDecimal.From(estimateChargeCategoryTotal.Discount);
				if ((int)chargeCategorySubType < 17 || (int)chargeCategorySubType > 19)
				{
					if (chargeCategorySubType == ChargeCategorySubType.MatPaint)
					{
						SFixedDecimal sFixedDecimal4 = calculatePaintMaterialCapAmount();
						if (sFixedDecimal2 < sFixedDecimal4)
						{
							SFixedDecimal source = sFixedDecimal + sFixedDecimal3;
							sFixedDecimal.AssignFrom(source);
						}
					}
					else
					{
						SFixedDecimal source = sFixedDecimal + sFixedDecimal3;
						sFixedDecimal.AssignFrom(source);
					}
				}
			}
			chargeCategorySubType++;
		}
		_otherDiscounts.AssignFrom(sFixedDecimal);
	}

	private void calculateNetCost()
	{
		SFixedDecimal source = _subtotal - _pretaxDiscount + _taxesSubtotal;
		_totalRepairCost.AssignFrom(source);
		_netCost.AssignFrom(_totalRepairCost);
		source = _subletGlassSubtotal - _subletGlassPretaxDiscount;
		_subletGlassBeforeTax.AssignFrom(source);
		source = _netCost - _subletGlassBeforeTax - _subletGlassTaxAdjustment;
		_netCostWithoutSubletGlass.AssignFrom(source);
		_totalLossThresholdAmount = SFixedDecimalFactory.CreateTwoZeroDecimal();
		SFixedDecimal sFixedDecimal = SFixedDecimal.From(Metadata.RegionalValue);
		if (!(sFixedDecimal <= SFixedDecimalFactory.TwoZeroDecimal) && Metadata.TotalLossThresholdPercent.HasValue)
		{
			SFixedDecimal sFixedDecimal2 = SFixedDecimal.From(Metadata.TotalLossThresholdPercent.Value * 100m);
			source = sFixedDecimal * sFixedDecimal2;
			source /= SFixedDecimalFactory.HundredForTwoDecimal;
			_totalLossThresholdAmount.AssignFrom(source);
		}
	}

	private void processBetterment(IEstimateLine estimateLine)
	{
		SFixedDecimal sFixedDecimal = SFixedDecimal.From(getLineBetterment(estimateLine));
		SFixedDecimal source = _bettermentTotal + sFixedDecimal;
		_bettermentTotal.AssignFrom(source);
	}

	private decimal getLineBetterment(IEstimateLine estimateLine)
	{
		Estimate estimate = Metadata.Estimate;
		EstimateRules estimateRules = Metadata.EstimateRules;
		return EstimateTotalsUtility.CalculateBetterments(estimate, estimateRules, Metadata.LastEstimateId, estimateLine, Metadata.RateStruct);
	}

	private void setEstimateRootTotals()
	{
		Estimate estimate = Metadata.Estimate;
		EstimateCalculations.PreTaxDiscount = SFixedDecimal.ToDecimal(_pretaxDiscount);
		EstimateCalculations.PreTaxAmount = SFixedDecimal.ToDecimal(_preTaxAmount);
		EstimateCalculations.StorageDays = CalculateStorageDays(estimate);
		if (_isPaintSupplySet)
		{
			EstimateCalculations.PaintSupplyAmount = SFixedDecimal.ToDecimal(_netPaintSupplyAmount);
			EstimateCalculations.PaintSupplyDiscountAmount = SFixedDecimal.ToDecimal(_netPaintSupplyDiscountAmount);
		}
		EstimateCalculations.DeductibleAmount = SFixedDecimal.ToDecimal(_deductibleAmount);
		EstimateCalculations.XMSReplaceCost = SFixedDecimal.ToDecimal(_xmsReplacementCost);
		EstimateCalculations.TMSReplaceCost = SFixedDecimal.ToDecimal(_tmsReplacementCost);
		EstimateCalculations.OtherDiscountAmount = SFixedDecimal.ToDecimal(_otherDiscounts);
		EstimateCalculations.NetRepairCost = SFixedDecimal.ToDecimal(_netRepairCost);
		EstimateCalculations.LKQPartNotificationCount = noOfAltDlgDisplayCount(estimate, EstimateManagementReportAccessType.RecycledPartSelection);
		EstimateCalculations.LKQPartAcceptanceCount = noOfRPVOrRPLParts(estimate);
		EstimateCalculations.AMPartNotificationCount = noOfAltDlgDisplayCount(estimate, EstimateManagementReportAccessType.AftermarketSelection);
		EstimateCalculations.AirBagInvolved = isAirBagInvolved(estimate);
		EstimateCalculations.PreTaxDiscount = SFixedDecimal.ToDecimal(_pretaxDiscount);
		EstimateCalculations.PrintImage = _estimateCalculationPrintImage;
	}

	private void calculatePreTaxAmount()
	{
		SFixedDecimal sFixedDecimal = _laborSubtotal + _partsSubtotal;
		sFixedDecimal += _materialsSubtotal;
		sFixedDecimal += _miscSubtotal;
		if (SFixedDecimal.ToDecimal(_pretaxDiscount) > 0.0m)
		{
			sFixedDecimal = SFixedDecimal.Subtract(sFixedDecimal, _pretaxDiscount);
		}
		_preTaxAmount = sFixedDecimal;
	}

	private void calculateNetPaintSupply()
	{
		foreach (EstimateChargeCategoryTotal item in _chargeCategoryTotalCollection)
		{
			if (item.ChargeSubType == ChargeCategorySubType.MatPaint)
			{
				_netPaintSupplyAmount = SFixedDecimal.From(item.Amount);
				_netPaintSupplyDiscountAmount = SFixedDecimal.From(item.Discount);
				_isPaintSupplySet = true;
			}
		}
	}

	private static bool isAirBagInvolved(Estimate estimate)
	{
		bool flag = false;
		if (estimate.Lines != null)
		{
			foreach (IEstimateLine item in estimate.Lines.ToList())
			{
				IMotorDbData motorData = item.MotorData;
				if (motorData != null && motorData.GroupID == 1103 && motorData.SubGroupID == 1007 && motorData.ComponentID.HasValue)
				{
					int value = motorData.ComponentID.Value;
					flag = value == 1060 || value == 1064 || value == 4086 || value == 2615 || value == 4194 || value == 3545 || value == 4121;
					if (flag)
					{
						break;
					}
				}
			}
		}
		return flag;
	}

	private static int? CalculateStorageDays(Estimate estimate)
	{
		int? result = null;
		foreach (EstimateOtherCharge item in estimate.OtherCharges.ToList())
		{
			if (item != null && item.ChargeType == ChargeCategorySubType.MiscStorage)
			{
				result = item.Quantity;
				return result;
			}
		}
		return result;
	}

	private void calculateAppliedDeductibleWithCredit()
	{
		Estimate estimate = Metadata.Estimate;
		RateStruct rateStruct = Metadata.RateStruct;
		short lastEstimateId = Metadata.Estimates.Max((Estimate x) => x.EstimateId);
		EstimateState estimateState = Metadata.Estimates.First((Estimate x) => x.EstimateId == lastEstimateId).EstimateState;
		_policyDeductible = getPolicyDeductible(estimate, rateStruct);
		SFixedDecimal source = _policyDeductible - SFixedDecimal.From(estimate.Totals.GetAppliedDeductibleCredit(estimate, rateStruct, Metadata.IsVehicleOwnerInsured, Metadata.DeductibleCreditAmount, lastEstimateId, estimateState, Metadata.LossType));
		_deductibleAmount.AssignFrom(source);
	}

	public SFixedDecimal GetDeductible(Estimate estimate, RateStruct rateStruct, bool vehicleOwnerInsured, decimal? deductibleCreditAmount, short lastEstimateId, EstimateState lastEstimateState, LossType? lossType)
	{
		SFixedDecimal policyDeductible = getPolicyDeductible(estimate, rateStruct);
		decimal appliedDeductibleCredit = estimate.Totals.GetAppliedDeductibleCredit(estimate, rateStruct, vehicleOwnerInsured, deductibleCreditAmount, lastEstimateId, lastEstimateState, lossType);
		return policyDeductible - SFixedDecimal.From(appliedDeductibleCredit);
	}

	private SFixedDecimal getPolicyDeductible(Estimate estimate, RateStruct rateStruct)
	{
		if (!Metadata.IsVehicleOwnerInsured && !InsuranceUtility.IsStateFarmAssignment(Metadata.InsuranceAssignmentType, Metadata.InsuranceCarrierCode) && !InsuranceUtility.IsNationwide(Metadata.InsuranceCarrierCode))
		{
			return SFixedDecimalFactory.CreateTwoZeroDecimal();
		}
		short lastEstimateId = Metadata.Estimates.Max((Estimate x) => x.EstimateId);
		EstimateState estimateState = Metadata.Estimates.First((Estimate x) => x.EstimateId == lastEstimateId).EstimateState;
		if (lastEstimateId == estimate.EstimateId && estimateState == EstimateState.PRELIMINARY)
		{
			return EstimateUtility.CalculateDeductible(Metadata.DeductibleType, Metadata.DeductibleAmount, SFixedDecimal.ToDecimal(_netCost));
		}
		RateItem rateOfHistory = rateStruct.GetRateOfHistory(RateHistoryType.Deductible, (EstimateType)estimate.EstimateId, (EstimateType)estimate.EstimateId);
		if (rateOfHistory != null)
		{
			return SFixedDecimal.From(rateOfHistory.ActualRate);
		}
		return SFixedDecimalFactory.CreateTwoZeroDecimal();
	}

	private static int noOfAltDlgDisplayCount(Estimate estimate, EstimateManagementReportAccessType type)
	{
		int result = 0;
		if (estimate.ManagementReportInfoCollection != null)
		{
			foreach (EstimateManagementReportInfo item in estimate.ManagementReportInfoCollection.ToList())
			{
				if (item.AlternateDataType == type)
				{
					result = item.Result ?? 0;
					break;
				}
			}
		}
		return result;
	}

	private static int noOfRPVOrRPLParts(Estimate estimate)
	{
		int num = 0;
		if (estimate.Lines != null)
		{
			foreach (IEstimateLine item in estimate.Lines.ToList())
			{
				if (item.PartType == EstimatePartType.Recycled && item.GetIDBData<RpsData>() != null)
				{
					num++;
				}
			}
		}
		return num;
	}
}
