using System;
using System.Linq;
using System.Text;
using CCC.APD.Estimating;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.DomainObjects.Rates.Extensions;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.Estimating.Utility;

public static class EstimateLinePropertyExtensions
{
	public static void ComputePdrTotal(this IEstimateLineProperty estimateLineProperty, Estimate estimate, MatrixStruct matrixStruct)
	{
		Guard.RequireIsNotNull(matrixStruct, "matrixStruct");
		Guard.RequireIsNotNull(estimateLineProperty, "estimateLine");
		Guard.Require(estimateLineProperty.LineOperation == EstimateOperationType.Pdr, "LineOperation");
		MatrixHistory matrixHistory = ((estimateLineProperty.LineData.Pdr == null) ? matrixStruct.History.First() : matrixStruct.History.FirstOrDefault((MatrixHistory m) => m.PanelType == estimateLineProperty.LineData.Pdr.PanelType));
		PdrChargeType? chargeType = matrixHistory.GetChargeType(estimate.EstimateType, estimate.EstimateType);
		bool flag = matrixHistory.IsTaxable(estimate.EstimateType, estimate.EstimateType) ?? false;
		Guard.RequireIsNotNull(chargeType, "pdrChargeType");
		if (estimateLineProperty.GenericLineSource == GenericLineSourceType.Manual)
		{
			switch (chargeType)
			{
			case PdrChargeType.Dollar:
				estimateLineProperty.LaborHours = 0;
				estimateLineProperty.PartQuantity = 1;
				estimateLineProperty.LaborCategory = 0;
				estimateLineProperty.LineData.PartChargeCategory = (flag ? ChargeCategorySubType.PartMiscTaxed : ChargeCategorySubType.PartMiscUntaxed);
				break;
			case PdrChargeType.Hour:
				estimateLineProperty.PartPrice = 0;
				estimateLineProperty.PartQuantity = 0;
				estimateLineProperty.LaborCategory = 9;
				estimateLineProperty.LineData.PartChargeCategory = ChargeCategorySubType.NoChrg;
				break;
			default:
				throw new CCCEnumSwitchException(chargeType);
			}
			return;
		}
		EstimateLinePdr pdr = estimateLineProperty.LineData.Pdr;
		Guard.RequireIsNotNull(pdr, "estimateLineProperty.LineData.Pdr");
		MatrixItem matrix = matrixHistory.GetMatrix(estimate.EstimateType, estimate.EstimateType);
		decimal num = pdr.CalculateTotal(matrix);
		switch (chargeType)
		{
		case PdrChargeType.Dollar:
		{
			decimal num2 = SFixedDecimal.ToDecimal(SFixedDecimal.From(num, 2));
			if (estimateLineProperty.LineData.PriceAdjustment != null)
			{
				if (num2 == 0m)
				{
					estimateLineProperty.LineData.PriceAdjustment.Percentage = 0m;
				}
				else
				{
					num2 = estimateLineProperty.LineData.PriceAdjustment.ComputeAdjustedPrice(num2);
				}
			}
			estimateLineProperty.PartPrice = num2.ToEstimatingPrice();
			estimateLineProperty.LaborHours = 0;
			estimateLineProperty.PartQuantity = 1;
			estimateLineProperty.LaborCategory = 0;
			estimateLineProperty.LineData.PartChargeCategory = (flag ? ChargeCategorySubType.PartMiscTaxed : ChargeCategorySubType.PartMiscUntaxed);
			break;
		}
		case PdrChargeType.Hour:
			if (num > 0m)
			{
				decimal hours = SFixedDecimal.ToDecimal(SFixedDecimal.From(num, 1));
				estimateLineProperty.LaborHours = hours.ToEstimatingHours();
			}
			estimateLineProperty.PartPrice = 0;
			estimateLineProperty.PartQuantity = 0;
			estimateLineProperty.LaborCategory = 9;
			estimateLineProperty.LineData.PartChargeCategory = ChargeCategorySubType.NoChrg;
			break;
		default:
			throw new CCCEnumSwitchException(chargeType);
		}
	}

	public static bool IsHeaderLine(this IEstimateLineProperty estimateLineProperty)
	{
		Guard.RequireIsNotNull(estimateLineProperty, "estimateLineProperty");
		if (estimateLineProperty.MotorData != null)
		{
			return estimateLineProperty.MotorData.LineSource == EstimateLineSourceType.Automated;
		}
		return estimateLineProperty.GenericLineSource == GenericLineSourceType.Header;
	}

	public static bool IsAddOnLine(this IEstimateLineProperty estimateLineProperty)
	{
		Guard.RequireIsNotNull(estimateLineProperty, "estimateLineProperty");
		if (estimateLineProperty.GenericLineSource == GenericLineSourceType.Database && estimateLineProperty.MotorData != null)
		{
			return estimateLineProperty.MotorData.LineSource == EstimateLineSourceType.Automated;
		}
		return false;
	}

	public static bool IsManualLine(this IEstimateLineProperty estimateLineProperty)
	{
		Guard.RequireIsNotNull(estimateLineProperty, "estimateLineProperty");
		if (estimateLineProperty.GenericLineSource != GenericLineSourceType.Manual)
		{
			return estimateLineProperty.GenericLineSource == GenericLineSourceType.ManualAdd;
		}
		return true;
	}

	public static void CleanSubletGlassDescription(this IEstimateLineProperty estimateLineProperty)
	{
		Guard.RequireIsNotNull(estimateLineProperty, "estimateLineProperty");
		string text = estimateLineProperty.Description;
		int num = text.IndexOf("NAGS", StringComparison.Ordinal);
		if (num != -1 && !string.IsNullOrEmpty(text))
		{
			text = text.Remove(num, 4).TrimEnd();
		}
		text = text.SafeTrim();
		if (text.IndexOf(", , ", StringComparison.Ordinal) != -1)
		{
			text = text.Replace(", , ", ", ");
		}
		if (text.IndexOf(" , ,", StringComparison.Ordinal) != -1)
		{
			text = text.Replace(" , ,", " ,");
		}
		if (text.IndexOf(", ,", StringComparison.Ordinal) != -1)
		{
			text = text.Replace(", ,", ",");
		}
		if (text.IndexOf(",,", StringComparison.Ordinal) != -1)
		{
			text = text.Replace(",,", ",");
		}
		if (text.IndexOf(" , ", StringComparison.Ordinal) != -1)
		{
			text = text.Replace(" , ", ", ");
		}
		if (text.IndexOf("  ", StringComparison.Ordinal) != -1)
		{
			text = text.Replace("  ", " ");
		}
		estimateLineProperty.Description = text;
	}

	public static string GetDisplayDescription(this IEstimateLineProperty property, bool prependOperationDescription = true)
	{
		Guard.RequireIsNotNull(property, "property");
		string text = property.Description ?? string.Empty;
		string shortName = property.LineOperation.GetShortName();
		string displayName = property.LineOperation.GetDisplayName();
		string value = string.Empty;
		if (shortName.Length > 0 && text.StartsWith(shortName))
		{
			text = text.SafeRight(text.Length - shortName.Length).SafeTrim();
		}
		if (text.StartsWith("LT ") || text.StartsWith("RT "))
		{
			value = text.Substring(0, 3).SafeTrim();
			text = text.SafeRight(text.Length - 3).SafeTrim();
		}
		StringBuilder stringBuilder = new StringBuilder(50);
		if (prependOperationDescription && !string.IsNullOrEmpty(displayName) && property.LineOperation != EstimateOperationType.None && property.LineOperation != EstimateOperationType.Blank)
		{
			stringBuilder.Append(displayName).Append(" ");
		}
		if (!string.IsNullOrEmpty(property.LineData.PrefixDescription))
		{
			stringBuilder.Append(property.LineData.PrefixDescription).Append(" ");
		}
		if (!string.IsNullOrEmpty(value))
		{
			stringBuilder.Append(value).Append(" ");
		}
		stringBuilder.Append(text);
		if (!string.IsNullOrEmpty(property.LineData.SuffixDescription))
		{
			stringBuilder.Append(" ").Append(property.LineData.SuffixDescription);
		}
		return stringBuilder.ToString();
	}

	public static string GetLineDescription(this IEstimateLineProperty estimateLineProperty, Estimate estimate)
	{
		Guard.RequireIsNotNull(estimateLineProperty, "estimateLineProperty");
		Guard.RequireIsNotNull(estimate, "estimate");
		Guard.Require(estimateLineProperty.LineData.LineModifyEstID == estimate.EstimateId, "Invalid estimate ID detected.");
		switch (estimate.EstimateType)
		{
		case EstimateType.UnrelatedPriorDamage:
		case EstimateType.RelatedPriorDamage:
		case EstimateType.TotalLoss:
		case EstimateType.Estimate:
			return estimate.EstimateType.GetDisplayDescription();
		case EstimateType.E01:
			return (estimate.EstimateState == EstimateState.PRELIMINARY) ? "Preliminary Estimate" : "Estimate of Record";
		default:
			return (estimate.EstimateState == EstimateState.PRELIMINARY) ? ("Preliminary Supplement " + EstimatingUtility.GetEstimateShortDescription(estimate.EstimateId)) : ("Supplement of Record " + EstimatingUtility.GetEstimateShortDescription(estimate.EstimateId));
		}
	}

	public static bool HasVendorInformation(this IEstimateLineProperty estimateLineProperty)
	{
		switch (estimateLineProperty.PartType)
		{
		case EstimatePartType.Tire:
			return false;
		case EstimatePartType.Oem:
			if (estimateLineProperty.LineData != null)
			{
				return !string.IsNullOrEmpty(estimateLineProperty.LineData.SupplierQuoteNumber);
			}
			return false;
		case EstimatePartType.Aftermarket:
		case EstimatePartType.Reconditioned:
		case EstimatePartType.OptionalOem:
			return estimateLineProperty.GetIDBPropData<AftermarketAssembly>() != null;
		case EstimatePartType.Recycled:
			return estimateLineProperty.GetIDBPropData<RpsData>() != null;
		default:
			return false;
		}
	}

	public static IEstimateLineProperty CreateClone(this IEstimateLineProperty estimateLineProperty, Action<IEstimateLineProperty> action = null)
	{
		IEstimateLineProperty estimateLineProperty2 = estimateLineProperty.Clone();
		action?.Invoke(estimateLineProperty2);
		return estimateLineProperty2;
	}
}
