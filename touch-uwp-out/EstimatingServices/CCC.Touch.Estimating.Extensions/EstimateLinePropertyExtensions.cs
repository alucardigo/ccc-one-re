using System;
using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;
using CCC.APD.Estimating;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects.Aftermarket;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Estimating.Utility;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.DomainObjects.Rules;
using CCC.Touch.Estimating.Services;
using CCC.Touch.Estimating.Services.EstimatingService;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.Estimating.Extensions;

public static class EstimateLinePropertyExtensions
{
	public static bool CheckRepairVsReplace(this IEstimateLineProperty originalLineProperties, IWorkfileEstimatingService estimatingService, IWorkfileRatesService ratesService, IRepairVsReplacePrompt repairVsReplacePrompt)
	{
		Action<IEstimateLine> action = (IEstimateLine x) =>
		{
			x.LineOperation = EstimateOperationType.Replace;
			x.PartType = EstimatePartType.Oem;
			x.PartPrice = ((originalLineProperties.MotorData != null) ? originalLineProperties.MotorData.MotorPartPrice : 0);
			x.PartQuantity = 1;
			x.LaborHours = ((originalLineProperties.MotorData != null) ? originalLineProperties.MotorData.MotorLaborHours : 0);
			x.PaintHours = ((originalLineProperties.MotorPaintData != null) ? originalLineProperties.MotorPaintData.MotorPaintHours : 0);
			x.LaborCategory = (byte)((originalLineProperties.LineOperation == EstimateOperationType.Pdr) ? 1 : x.LaborCategory);
		};
		Task<EstimateTotals> task = estimatingService.ComputeLineCostAsync(originalLineProperties, action);
		task.Wait();
		EstimateTotals result = task.Result;
		EstimateTotals result2;
		string message;
		if (originalLineProperties.LineOperation == EstimateOperationType.Pdr)
		{
			Action<IEstimateLine> action2 = (IEstimateLine x) =>
			{
				x.LineOperation = EstimateOperationType.Pdr;
				x.PartType = EstimatePartType.Blank;
				x.PartPrice = 0;
				x.PartQuantity = 0;
				x.LaborHours = originalLineProperties.LaborHours;
				x.PaintHours = originalLineProperties.PaintHours;
			};
			originalLineProperties.ComputePdrTotal(estimatingService.CurrentEstimate, ratesService.CurrentRates.MatrixStruct);
			Task<EstimateTotals> task2 = estimatingService.ComputeLineCostAsync(originalLineProperties, action2);
			task2.Wait();
			result2 = task2.Result;
			message = string.Format("The PDR repair cost {0:C} exceeds the replace cost {1:C}.", new object[2] { result2.NetCost, result.NetCost });
		}
		else
		{
			Action<IEstimateLine> action3 = (IEstimateLine x) =>
			{
				x.LineOperation = EstimateOperationType.Repair;
				x.PartType = EstimatePartType.Oem;
				x.PartPrice = 0;
				x.PartQuantity = 0;
				x.LaborHours = originalLineProperties.LaborHours;
				x.PaintHours = originalLineProperties.PaintHours;
			};
			Task<EstimateTotals> task3 = estimatingService.ComputeLineCostAsync(originalLineProperties, action3);
			task3.Wait();
			result2 = task3.Result;
			message = string.Format("The repair cost {0:C} exceeds the replace cost {1:C}.", new object[2] { result2.NetCost, result.NetCost });
		}
		if (result.NetCost != 0m && result.NetCost <= result2.NetCost && repairVsReplacePrompt.ShowRepairVsReplacePrompt(message))
		{
			convertToReplaceOperation(originalLineProperties);
			return true;
		}
		return false;
	}

	public static void BuildAlternatePartMetadata(this IEstimateLineProperty lineProperty, EstimateRules estimateRules)
	{
		switch (lineProperty.PartType)
		{
		case EstimatePartType.Aftermarket:
		case EstimatePartType.Reconditioned:
		case EstimatePartType.OptionalOem:
		{
			lineProperty.OriginalPartPrice = 0;
			AftermarketAssembly iDBPropData3 = lineProperty.GetIDBPropData<AftermarketAssembly>();
			if (iDBPropData3 != null)
			{
				lineProperty.OriginalPartPrice = iDBPropData3.PriceEstimating;
			}
			break;
		}
		case EstimatePartType.Recycled:
		{
			lineProperty.OriginalPartPrice = 0;
			RpsData iDBPropData = lineProperty.GetIDBPropData<RpsData>();
			if (iDBPropData != null)
			{
				int recycledPartsMarkup = estimateRules.PartDatabaseSelectRules.RecycledPartsMarkup;
				int originalPartPrice = iDBPropData.PriceEstimating;
				int priceEstimating = iDBPropData.PriceEstimating;
				if (estimateRules.PartDatabaseSelectRules.RecycledPartsMarkup > 0)
				{
					originalPartPrice = priceEstimating + priceEstimating * recycledPartsMarkup / 100;
				}
				lineProperty.OriginalPartPrice = originalPartPrice;
			}
			int originalLaborHours = 0;
			int originalPaintHours = 0;
			RacegAssembly iDBPropData2 = lineProperty.GetIDBPropData<RacegAssembly>();
			if (iDBPropData2 != null)
			{
				originalLaborHours = iDBPropData2.LaborHours;
				originalPaintHours = iDBPropData2.RefinishHours;
			}
			lineProperty.OriginalLaborHours = originalLaborHours;
			lineProperty.OriginalPaintHours = originalPaintHours;
			break;
		}
		}
	}

	public static string BuildPrefixDescription(this IEstimateLineProperty lineProperty, EstimateRules estimateRules, IEnumerable<AftermarketPartStatus> partStatusValues)
	{
		string text = string.Empty;
		switch (lineProperty.PartType)
		{
		case EstimatePartType.Aftermarket:
		{
			text = estimateRules.PartDatabaseSelectRules.AftermarketPartTerminology.GetShortName();
			AftermarketAssembly aftermarketAssembly = lineProperty.GetIDBPropData<AftermarketAssembly>();
			if (aftermarketAssembly != null)
			{
				AftermarketPartStatus aftermarketPartStatus = partStatusValues.Single((AftermarketPartStatus x) => x.SerializationDescription == aftermarketAssembly.PartStatusSerializationDescription);
				byte id = aftermarketPartStatus.Id;
				if (id == 1)
				{
					text += " CAPA";
				}
				else if (!string.IsNullOrWhiteSpace(aftermarketPartStatus.EstimateDescription))
				{
					text = text + " " + aftermarketPartStatus.EstimateDescription;
				}
			}
			break;
		}
		case EstimatePartType.OptionalOem:
			text = estimateRules.PartDatabaseSelectRules.OptionalOEMTerminology.GetShortName();
			break;
		case EstimatePartType.Reconditioned:
			text = "RECOND";
			break;
		case EstimatePartType.Recored:
			text = "RECORE";
			break;
		case EstimatePartType.Recycled:
			text = estimateRules.PartDatabaseSelectRules.RecycledPartsTerminology.GetShortName();
			break;
		}
		return text;
	}

	public static string BuildSuffixDescription(this IEstimateLineProperty lineProperty)
	{
		string text = string.Empty;
		decimal num = lineProperty.LineData.Betterment.Percentage * 100m;
		if (num > 0m)
		{
			string text2 = $"{num:0}";
			text = "B" + text2 + "%";
		}
		decimal num2 = lineProperty.LineData.PriceAdjustment.Percentage * 100m;
		if (lineProperty.PartType == EstimatePartType.Recycled && lineProperty.LineData.PriceAdjustment.AdjustmentType == PriceAdjustmentType.MarkupRecycledPart && num2 > 0m)
		{
			string text3 = $"{num2:0}";
			text = ((text.Length != 0) ? (text + " +") : (text + "+"));
			text = text + text3 + "%";
		}
		else if (num2 > 0m)
		{
			string text4 = $"{num2:0}";
			if (lineProperty.LineData.PriceAdjustment.AdjustmentType == PriceAdjustmentType.Markup)
			{
				text = ((text.Length != 0) ? (text + " +") : (text + "+"));
				text = text + text4 + "%";
			}
			else if (lineProperty.LineData.PriceAdjustment.AdjustmentType == PriceAdjustmentType.Discount)
			{
				text = ((text.Length != 0) ? (text + " -") : (text + "-"));
				text = text + text4 + "%";
			}
		}
		return text;
	}

	public static void RulesUpdated(this IEstimateLineProperty lineProperty, EstimateRules estimateRules)
	{
		if (lineProperty.PartType == EstimatePartType.Reconditioned || lineProperty.PartType == EstimatePartType.Recored)
		{
			lineProperty.LineData.PartChargeCategory = (estimateRules.PartDatabaseSelectRules.TaxRecondRecore ? ChargeCategorySubType.PartStd : ChargeCategorySubType.PartMiscUntaxed);
		}
		if (lineProperty.LineData.Betterment != null && lineProperty.LineData.Betterment.AdjustmentType == PriceAdjustmentType.Betterment)
		{
			if (!estimateRules.PriceAdjustmentRules.BettermentForPrice)
			{
				lineProperty.LineData.Betterment.ResetBettermentForPrice();
			}
			if (!estimateRules.PriceAdjustmentRules.BettermentForLabor)
			{
				lineProperty.LineData.Betterment.ResetBettermentForLabor();
			}
			if (!estimateRules.PriceAdjustmentRules.BettermentForRefinish)
			{
				lineProperty.LineData.Betterment.ResetBettermentForRefinish();
			}
			if (!lineProperty.LineData.Betterment.IsBettermentApplied())
			{
				lineProperty.LineData.Betterment.AdjustmentType = PriceAdjustmentType.None;
				lineProperty.LineData.Betterment.Percentage = 0m;
			}
		}
	}

	public static string GetRecycledPartDescription(this IEstimateLineProperty lineProperty, MotorPart part)
	{
		if (part == null)
		{
			return "";
		}
		string text = string.Empty;
		if (!part.LocationID.IsNullOrEmpty())
		{
			switch (part.LocationID[0])
			{
			case 'L':
				text = "LT ";
				break;
			case 'R':
				text = "RT ";
				break;
			case 'C':
				text = "CTR ";
				break;
			case 'B':
				text = "BOTH ";
				break;
			}
		}
		return (text + part.Description).Replace(" & ", " && ");
	}

	private static void convertToReplaceOperation(IEstimateLineProperty originalLineProperties)
	{
		if (originalLineProperties.LineOperation == EstimateOperationType.Pdr)
		{
			originalLineProperties.LineData.PartChargeCategory = ChargeCategorySubType.PartStd;
			originalLineProperties.LaborCategory = 1;
			originalLineProperties.LineData.PriceAdjustment.AdjustmentType = PriceAdjustmentType.None;
			originalLineProperties.LineData.PriceAdjustment.Percentage = 0m;
		}
		if (originalLineProperties.MotorData != null)
		{
			originalLineProperties.PartPrice = originalLineProperties.MotorData.MotorPartPrice;
			originalLineProperties.LaborHours = originalLineProperties.MotorData.MotorLaborHours;
		}
		if (originalLineProperties.MotorPaintData != null)
		{
			originalLineProperties.PaintHours = originalLineProperties.MotorPaintData.MotorPaintHours;
			if (originalLineProperties.LineOperation == EstimateOperationType.Repair && originalLineProperties.MotorPaintData.IsStoneGuardRequired)
			{
				originalLineProperties.MotorPaintData.IsPaintStageStoneGuard = true;
			}
		}
		originalLineProperties.PartType = EstimatePartType.Oem;
		originalLineProperties.LineOperation = EstimateOperationType.Replace;
		originalLineProperties.PartQuantity = 1;
		originalLineProperties.IsOpenItem = string.IsNullOrEmpty(originalLineProperties.OemPartNumber) || originalLineProperties.IsOpenItem;
	}
}
