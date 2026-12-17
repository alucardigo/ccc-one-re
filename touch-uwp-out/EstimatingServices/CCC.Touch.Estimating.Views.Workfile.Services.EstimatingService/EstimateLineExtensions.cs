using System;
using System.Globalization;
using System.Linq;
using System.Text;
using CCC.APD.Estimating;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Estimating.Utility;
using CCC.Touch.DomainObjects.Frame;
using CCC.Touch.DomainObjects.OecPricing;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.DomainObjects.Workfile;
using CCC.Touch.DomainObjects.Workfile.Items;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.Estimating.Views.Workfile.Services.EstimatingService;

public static class EstimateLineExtensions
{
	private const int DbPanelTypeDbBumber = 6;

	public static string GetLineGroupDescription(this IEstimateLine line, WorkfileDocument workfileDocument)
	{
		if (line.IsManualLine())
		{
			return string.Empty;
		}
		return (workfileDocument.InformationItems.LastOrDefault((WorkfileInformation item) => item.LineNumber < line.LineNumber) ?? workfileDocument.InformationItems.LastOrDefault((WorkfileInformation item) => item.LineNumber <= line.LineNumber))?.ItemDescription ?? string.Empty;
	}

	public static void GetBumperRefinishIndicator(this IEstimateLine estimateLine, out bool showRefinishBumperIndicator, out bool refinishBumperAsSeparateProcedure)
	{
		showRefinishBumperIndicator = false;
		refinishBumperAsSeparateProcedure = true;
		EstimateOperationType lineOperation = estimateLine.LineOperation;
		if (lineOperation == EstimateOperationType.RI || lineOperation == EstimateOperationType.Sublet || lineOperation == EstimateOperationType.Align || lineOperation == EstimateOperationType.RefinishBlend)
		{
			return;
		}
		IMotorDbPaintData motorPaintData = estimateLine.MotorPaintData;
		if (motorPaintData != null)
		{
			if (motorPaintData.PanelType == 6)
			{
				showRefinishBumperIndicator = true;
			}
			if (motorPaintData.IsPaintStageRefinishOnCar)
			{
				refinishBumperAsSeparateProcedure = false;
			}
		}
	}

	public static bool IsQuotedLine(this IEstimateLine estimateLine)
	{
		bool result = false;
		if (!string.IsNullOrEmpty((estimateLine != null && estimateLine.LineData != null) ? estimateLine.LineData.SupplierQuoteNumber : null))
		{
			result = true;
		}
		return result;
	}

	public static bool IsQuoteExpired(this IEstimateLine estimateLine)
	{
		bool result = false;
		DateTime? dateTime = ((estimateLine != null && estimateLine.LineData != null) ? estimateLine.LineData.SupplierQuoteExpDateTimeUtc : ((DateTime?)null));
		if (dateTime.HasValue)
		{
			result = DateTime.UtcNow.CompareTo(dateTime.Value) >= 0;
		}
		return result;
	}

	public static bool IsHeaderLine(this IEstimateLine estimateLine)
	{
		Guard.RequireIsNotNull(estimateLine, "estimateLine");
		if (estimateLine.MotorData != null)
		{
			return estimateLine.MotorData.LineSource == EstimateLineSourceType.Automated;
		}
		return estimateLine.GenericLineSource == GenericLineSourceType.Header;
	}

	public static bool IsAddOnLine(this IEstimateLine estimateLine)
	{
		Guard.RequireIsNotNull(estimateLine, "estimateLine");
		if (estimateLine.GenericLineSource == GenericLineSourceType.Database && estimateLine.MotorData != null)
		{
			return estimateLine.MotorData.LineSource == EstimateLineSourceType.Automated;
		}
		return false;
	}

	public static bool IsManualLine(this IEstimateLine estimateLine)
	{
		Guard.RequireIsNotNull(estimateLine, "estimateLine");
		if (estimateLine.GenericLineSource != GenericLineSourceType.Manual)
		{
			return estimateLine.GenericLineSource == GenericLineSourceType.ManualAdd;
		}
		return true;
	}

	public static bool IsFrameSheetLine(this IEstimateLine estimateLine)
	{
		if (estimateLine.Description == "Frame/Unibody Repair & Set up" && estimateLine.PartType == EstimatePartType.None)
		{
			return estimateLine.LineOperation == EstimateOperationType.Blank;
		}
		return false;
	}

	public static bool IsGlassKitLine(this IEstimateLine estimateLine, EstimateDecorator estimateDecorator)
	{
		Guard.RequireIsNotNull(estimateLine, "estimateLine");
		return estimateDecorator.FindAssociatedLines(estimateLine).Any((IEstimateLine x) => x.IsGlassPart ?? false);
	}

	public static string GetAltPartNumber(this IEstimateLine estimateLine)
	{
		string result = string.Empty;
		AftermarketAssembly iDBData = estimateLine.GetIDBData<AftermarketAssembly>();
		if (iDBData != null)
		{
			result = iDBData.PartNumber;
		}
		RpsData iDBData2 = estimateLine.GetIDBData<RpsData>();
		if (iDBData2 != null)
		{
			result = iDBData2.StockNumber;
		}
		return result;
	}

	public static decimal? GetAltPartPrice(this IEstimateLine estimateLine)
	{
		decimal? result = null;
		AftermarketAssembly iDBData = estimateLine.GetIDBData<AftermarketAssembly>();
		if (iDBData != null)
		{
			result = iDBData.Price;
		}
		RpsData iDBData2 = estimateLine.GetIDBData<RpsData>();
		if (iDBData2 != null)
		{
			result = iDBData2.Price;
		}
		return result;
	}

	public static OecPart ToOecPart(this IEstimateLine line, short estimateId, bool isEnabledForAllPartTypes)
	{
		string oemPartNumber = line.OemPartNumber;
		int partPrice = line.PartPrice;
		int? num = line.MotorData?.MotorPartPrice;
		int num2 = line.EntryNumber;
		switch (estimateId)
		{
		case 10:
			num2 += 3000;
			break;
		case 30:
			num2 += 4000;
			break;
		}
		bool flag = line.IsManualLine() && line.PartType == EstimatePartType.Oem;
		bool flag2 = !line.IsManualLine();
		bool flag3 = line.PartType == EstimatePartType.Oem;
		OecPart oecPart = new OecPart
		{
			Number = ((flag | flag2) ? oemPartNumber : null),
			Quantity = line.PartQuantity,
			UniqueSequenceNumber = num2,
			DatabaseListPrice = (flag ? ((decimal?)null) : ((decimal?)num / (decimal?)100m)),
			Price = (flag3 ? new decimal?((decimal)partPrice / 100m) : ((decimal?)num / (decimal?)100m))
		};
		if (isEnabledForAllPartTypes && line.PartType != EstimatePartType.Oem && line.PartType != EstimatePartType.None && line.PartType != EstimatePartType.Blank)
		{
			OecRelatedPart oecRelatedPart = new OecRelatedPart();
			oecRelatedPart.Description = line.Description;
			oecRelatedPart.Price = (decimal)partPrice / 100m;
			oecRelatedPart.Number = (line.IsManualLine() ? oemPartNumber : line.GetAltPartNumber());
			oecRelatedPart.Type = line.PartType.GetOecPartType();
			oecPart.RelatedPart = oecRelatedPart;
		}
		return oecPart;
	}

	public static string GetDisplayDescription(this IEstimateLine estimateLine, bool prependOperationDescription = true)
	{
		Guard.RequireIsNotNull(estimateLine, "estimateLine");
		string text = estimateLine.Description ?? string.Empty;
		string shortName = estimateLine.LineOperation.GetShortName();
		string displayName = estimateLine.LineOperation.GetDisplayName();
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
		if (prependOperationDescription && !string.IsNullOrEmpty(displayName) && estimateLine.LineOperation != EstimateOperationType.None && estimateLine.LineOperation != EstimateOperationType.Blank)
		{
			stringBuilder.Append(displayName).Append(" ");
		}
		if (!string.IsNullOrEmpty(estimateLine.LineData.PrefixDescription))
		{
			stringBuilder.Append(estimateLine.LineData.PrefixDescription).Append(" ");
		}
		if (!string.IsNullOrEmpty(value))
		{
			stringBuilder.Append(value).Append(" ");
		}
		stringBuilder.Append(text);
		if (!string.IsNullOrEmpty(estimateLine.LineData.SuffixDescription))
		{
			stringBuilder.Append(" ").Append(estimateLine.LineData.SuffixDescription);
		}
		return stringBuilder.ToString();
	}

	public static string GetReportNoteDescription(this IEstimateLine estimateLine)
	{
		string text = null;
		if (estimateLine.PartType == EstimatePartType.Recycled)
		{
			text = estimateLine.GetRpsNoteDescription();
		}
		if (estimateLine.LineOperation == EstimateOperationType.Pdr)
		{
			text = estimateLine.GetPdrNoteDescription();
		}
		if (string.IsNullOrEmpty(text))
		{
			return EstimateLineNoteUtility.RemovePromoPricingNote(estimateLine.LineData.Note) ?? string.Empty;
		}
		string text2 = EstimateLineNoteUtility.RemovePromoPricingNote(estimateLine.LineData.Note);
		return text + Environment.NewLine + (text2 ?? string.Empty);
	}

	public static string GetRpsNoteDescription(this IEstimateLine estimateLine)
	{
		RpsData iDBData = estimateLine.GetIDBData<RpsData>();
		if (estimateLine.PartType != EstimatePartType.Recycled || iDBData == null)
		{
			return string.Empty;
		}
		string text = string.Empty;
		bool flag = false;
		bool flag2 = false;
		short damageHours = iDBData.DamageHours;
		string description = iDBData.Description;
		string interchangeDesc = iDBData.InterchangeDesc;
		if (!string.IsNullOrEmpty(description))
		{
			flag = true;
		}
		if (!string.IsNullOrEmpty(interchangeDesc))
		{
			flag2 = true;
		}
		if (damageHours > 0)
		{
			text = "Damage: " + ((damageHours > 0) ? ((decimal)damageHours / 10.0m) : 0m).ToString("N1", CultureInfo.CurrentCulture);
			string text2 = string.Empty;
			if (string.Equals(iDBData.MeasurementType, "H"))
			{
				text2 = "Hours";
			}
			else if (string.Equals(iDBData.MeasurementType, "C"))
			{
				text2 = "Credit Card";
			}
			if (!string.IsNullOrEmpty(text2))
			{
				text = text + " " + text2 + ";";
			}
			if (flag | flag2)
			{
				text += " ";
			}
		}
		if (flag | flag2)
		{
			text += "Suppliers Part Description";
			if (flag)
			{
				text += description;
				if (flag2)
				{
					text += ",";
				}
			}
			if (flag2)
			{
				text += interchangeDesc;
			}
		}
		string empty = string.Empty;
		if (string.IsNullOrEmpty(empty))
		{
			return string.Empty;
		}
		return "NOTE: " + empty;
	}

	public static string GetPdrNoteDescription(this IEstimateLine estimateLine)
	{
		if (estimateLine.LineData.Pdr == null)
		{
			return string.Empty;
		}
		if (estimateLine.LineData.Pdr.NickelDents + estimateLine.LineData.Pdr.DimeDents + estimateLine.LineData.Pdr.QuarterDents + estimateLine.LineData.Pdr.HalfDents == 0)
		{
			return string.Empty;
		}
		StringBuilder stringBuilder = new StringBuilder("PDR");
		if (estimateLine.LineData.Pdr.DimeDents > 0)
		{
			stringBuilder.AppendFormat(" {0} dime", new object[1] { estimateLine.LineData.Pdr.DimeDents });
		}
		if (estimateLine.LineData.Pdr.NickelDents > 0)
		{
			stringBuilder.AppendFormat("{1} {0} nickel", new object[2]
			{
				estimateLine.LineData.Pdr.NickelDents,
				(stringBuilder.Length > 3) ? "," : string.Empty
			});
		}
		if (estimateLine.LineData.Pdr.QuarterDents > 0)
		{
			stringBuilder.AppendFormat("{1} {0} quarter", new object[2]
			{
				estimateLine.LineData.Pdr.QuarterDents,
				(stringBuilder.Length > 3) ? "," : string.Empty
			});
		}
		if (estimateLine.LineData.Pdr.HalfDents > 0)
		{
			stringBuilder.AppendFormat("{1} {0} half", new object[2]
			{
				estimateLine.LineData.Pdr.HalfDents,
				(stringBuilder.Length > 3) ? "," : string.Empty
			});
		}
		string text = stringBuilder.ToString();
		if (string.IsNullOrEmpty(text))
		{
			return string.Empty;
		}
		return "NOTE: " + text;
	}

	internal static void Apply(this IEstimateLine estimateLine, FrameSheet frameSheet)
	{
		Guard.RequireIsNotNull(estimateLine, "estimateLine");
		Guard.RequireIsNotNull(frameSheet, "frameSheet");
		estimateLine.GenericLineSource = GenericLineSourceType.Manual;
		estimateLine.LineOperation = EstimateOperationType.Blank;
		estimateLine.Description = "Frame/Unibody Repair & Set up";
		estimateLine.PartQuantity = 1;
		estimateLine.PartPrice = frameSheet.AmountApplied.ToEstimatingPrice();
		estimateLine.PartType = EstimatePartType.None;
		estimateLine.LaborHours = 0;
		estimateLine.PaintHours = 0;
		estimateLine.LaborCategory = 1;
		estimateLine.LineData.PartChargeCategory = ChargeCategorySubType.PartMiscUntaxed;
	}

	internal static void DoAsterisking(this IEstimateLine estimateLine, Estimate estimate)
	{
		Guard.RequireIsNotNull(estimateLine, "estimateLine");
		if (estimateLine.LineData == null)
		{
			throw new NullReferenceException(string.Format("LineData is NULL for estimate line [{0}] on estimate [{1}]", new object[2] { estimateLine.Description, estimate.EstimateType }));
		}
		estimateLine.LineData.LineTagType = EstimateLineTagType.None;
		if (estimateLine.GenericLineSource == GenericLineSourceType.Header)
		{
			return;
		}
		estimate.NewCopyOfEstimate = true;
		estimate.EstimateChanged = true;
		if (estimateLine.PartType == EstimatePartType.Aftermarket || estimateLine.PartType == EstimatePartType.Reconditioned || estimateLine.PartType == EstimatePartType.OptionalOem)
		{
			if (estimateLine.LineData.LineTagType != EstimateLineTagType.AftermarketSign)
			{
				estimate.NewCopyOfEstimate = true;
				estimate.EstimateChanged = true;
				estimateLine.LineData.LineTagType = EstimateLineTagType.AftermarketSign;
			}
		}
		else if (estimateLine.GenericLineSource == GenericLineSourceType.Manual)
		{
			if (estimateLine.LineData.LineTagType != EstimateLineTagType.ManualSign)
			{
				estimate.NewCopyOfEstimate = true;
				estimate.EstimateChanged = true;
				estimateLine.LineData.LineTagType = EstimateLineTagType.ManualSign;
			}
		}
		else if (estimateLine.GenericLineSource == GenericLineSourceType.ManualAdd && estimateLine.GenericLineSourceSubType == GenericLineSourceSubType.RaceGGuideLaborAdd)
		{
			if (estimateLine.LineData.LineTagType != EstimateLineTagType.TildeSign)
			{
				estimate.NewCopyOfEstimate = true;
				estimate.EstimateChanged = true;
				estimateLine.LineData.LineTagType = EstimateLineTagType.TildeSign;
			}
		}
		else if (estimateLine.PartType == EstimatePartType.Tire || estimateLine.PartType == EstimatePartType.Recycled || estimateLine.PartType == EstimatePartType.Recored)
		{
			if (estimateLine.LineData.LineTagType != EstimateLineTagType.MotorSign)
			{
				estimate.NewCopyOfEstimate = true;
				estimate.EstimateChanged = true;
				estimateLine.LineData.LineTagType = EstimateLineTagType.MotorSign;
			}
		}
		else if (estimateLine.LineOperation == EstimateOperationType.Repair || estimateLine.LineOperation == EstimateOperationType.Align || estimateLine.LineOperation == EstimateOperationType.Sublet || estimateLine.LineOperation == EstimateOperationType.Pdr)
		{
			if (estimateLine.LineData.LineTagType != EstimateLineTagType.MotorSign)
			{
				estimate.NewCopyOfEstimate = true;
				estimate.EstimateChanged = true;
				estimateLine.LineData.LineTagType = EstimateLineTagType.MotorSign;
			}
		}
		else if (estimateLine.LineData.PriceAdjustment.AdjustmentType != PriceAdjustmentType.None)
		{
			if (estimateLine.LineData.LineTagType != EstimateLineTagType.MotorSign)
			{
				estimate.NewCopyOfEstimate = true;
				estimate.EstimateChanged = true;
				estimateLine.LineData.LineTagType = EstimateLineTagType.MotorSign;
			}
		}
		else if (estimateLine.ManualPriceIncluded || estimateLine.ManualLaborIncluded || estimateLine.ManualPaintIncluded)
		{
			if (estimateLine.LineData.LineTagType != EstimateLineTagType.MotorSign)
			{
				estimate.NewCopyOfEstimate = true;
				estimate.EstimateChanged = true;
				estimateLine.LineData.LineTagType = EstimateLineTagType.MotorSign;
			}
		}
		else
		{
			if (estimateLine.MotorData == null)
			{
				return;
			}
			if (estimateLine.MotorData.AsteriskForClearCoat)
			{
				if (estimateLine.LineData.LineTagType != EstimateLineTagType.MotorSign)
				{
					estimate.NewCopyOfEstimate = true;
					estimate.EstimateChanged = true;
					estimateLine.LineData.LineTagType = EstimateLineTagType.MotorSign;
				}
				return;
			}
			if (estimateLine.MotorData.LineSource == EstimateLineSourceType.DatabasePart)
			{
				if (estimateLine.LineOperation == EstimateOperationType.Refinish && estimateLine.IsPaintDifferent)
				{
					if (estimateLine.LineData.LineTagType != EstimateLineTagType.MotorSign)
					{
						estimate.NewCopyOfEstimate = true;
						estimate.EstimateChanged = true;
						estimateLine.LineData.LineTagType = EstimateLineTagType.MotorSign;
					}
					return;
				}
				if (estimateLine.LineOperation == EstimateOperationType.RefinishBlend && estimateLine.IsPaintDifferent)
				{
					if (estimateLine.LineData.LineTagType != EstimateLineTagType.MotorSign)
					{
						estimate.NewCopyOfEstimate = true;
						estimate.EstimateChanged = true;
						estimateLine.LineData.LineTagType = EstimateLineTagType.MotorSign;
					}
					return;
				}
				if (estimateLine.LineOperation == EstimateOperationType.RI && estimateLine.IsLaborDifferent)
				{
					if (estimateLine.LineData.LineTagType != EstimateLineTagType.MotorSign)
					{
						estimate.NewCopyOfEstimate = true;
						estimate.EstimateChanged = true;
						estimateLine.LineData.LineTagType = EstimateLineTagType.MotorSign;
					}
					return;
				}
			}
			if (estimateLine.MotorData.LineSource == EstimateLineSourceType.Automated && (estimateLine.IsLaborDifferent || estimateLine.IsPaintDifferent || estimateLine.IsPriceDifferent))
			{
				if (estimateLine.LineData.LineTagType != EstimateLineTagType.MotorSign)
				{
					estimate.NewCopyOfEstimate = true;
					estimate.EstimateChanged = true;
					estimateLine.LineData.LineTagType = EstimateLineTagType.MotorSign;
				}
			}
			else if (estimateLine.PartType == EstimatePartType.Oem && (estimateLine.IsLaborDifferent || estimateLine.IsPaintDifferent || estimateLine.IsPriceDifferent))
			{
				if (estimateLine.LineData.LineTagType != EstimateLineTagType.MotorSign)
				{
					estimate.NewCopyOfEstimate = true;
					estimate.EstimateChanged = true;
					estimateLine.LineData.LineTagType = EstimateLineTagType.MotorSign;
				}
			}
			else if (estimateLine.LineData.IsDesciptionModified && estimateLine.LineData.LineTagType != EstimateLineTagType.MotorSign)
			{
				estimate.NewCopyOfEstimate = true;
				estimate.EstimateChanged = true;
				estimateLine.LineData.LineTagType = EstimateLineTagType.MotorSign;
			}
		}
	}

	internal static void DoUnderlining(this IEstimateLine estimateLine)
	{
		Guard.RequireIsNotNull(estimateLine, "estimateLine");
		if (estimateLine.GenericLineSource != GenericLineSourceType.Manual)
		{
			bool flag = estimateLine.LineOperation == EstimateOperationType.RefinishBlend;
			estimateLine.LineData.LaborHoursModified = estimateLine.ManualLaborIncluded || estimateLine.IsLaborDifferent;
			estimateLine.LineData.PaintHoursModified = (estimateLine.ManualPaintIncluded || estimateLine.IsPaintDifferent) | flag;
			estimateLine.LineData.PartPriceModified = estimateLine.ManualPriceIncluded || estimateLine.IsPriceDifferent;
			estimateLine.LineData.DescriptionModified = estimateLine.LineData.IsDesciptionModified;
		}
	}

	internal static void UpdateLineData(this IEstimateLine estimateLine, Estimate estimate)
	{
		Guard.RequireIsNotNull(estimateLine, "estimateLine");
		if (estimateLine.MotorData != null && estimateLine.MotorData.LineSource == EstimateLineSourceType.Automated)
		{
			if (estimateLine.OriginalEstID <= 0)
			{
				estimateLine.OriginalEstID = estimate.EstimateId;
				estimateLine.LineData.LineModifyEstID = estimate.EstimateId;
			}
		}
		else
		{
			estimateLine.OriginalEstID = estimate.EstimateId;
			estimateLine.LineData.LineModifyEstID = estimate.EstimateId;
		}
		switch (estimate.EstimateType)
		{
		case EstimateType.UnrelatedPriorDamage:
			estimateLine.LineData.LineType = EstimateLineType.EstimateUpd;
			break;
		case EstimateType.RelatedPriorDamage:
			estimateLine.LineData.LineType = EstimateLineType.EstimateRpd;
			break;
		default:
			estimateLine.LineData.LineType = EstimateLineType.EstimateReg;
			break;
		}
		if (estimateLine.GenericLineSource == GenericLineSourceType.Header)
		{
			estimateLine.Description = "   " + estimateLine.Description.SafeTrim();
		}
	}
}
