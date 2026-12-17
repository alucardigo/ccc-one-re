using System;
using System.Collections.Generic;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating.LineData;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Estimating;

public class EstimateLineData : IStdDBLine, IStdDBProperty
{
	private bool _isDirty;

	public PriceAdjustment Betterment { get; set; }

	public bool IsCustomerPay { get; set; }

	public bool? IsOfflineSource { get; set; }

	public bool? IsRecommendedByRule { get; set; }

	public bool? IsPreferred { get; set; }

	public bool IsSubletGlassLine { get; set; }

	public short LineModifyEstID { get; set; }

	public ChargeCategorySubType PartChargeCategory { get; set; }

	public EstimateLineTagType LineTagType { get; set; }

	public EstimateLineType LineType { get; set; }

	public bool LkqTag { get; set; }

	public string Note { get; set; }

	public string PrefixDescription { get; set; }

	public string SuffixDescription { get; set; }

	public bool IsDesciptionModified { get; set; }

	public EstimateModifiedFieldType ModifiedFields { get; set; }

	public bool LaborCategoryModified
	{
		get
		{
			if ((ModifiedFields & EstimateModifiedFieldType.LaborCategory) <= EstimateModifiedFieldType.None)
			{
				return AllFieldsModified;
			}
			return true;
		}
		set
		{
			ModifiedFields = (value ? (ModifiedFields |= EstimateModifiedFieldType.LaborCategory) : (ModifiedFields & ~EstimateModifiedFieldType.LaborCategory));
		}
	}

	public bool PartPriceModified
	{
		get
		{
			if ((ModifiedFields & EstimateModifiedFieldType.PartPrice) <= EstimateModifiedFieldType.None)
			{
				return AllFieldsModified;
			}
			return true;
		}
		set
		{
			ModifiedFields = (value ? (ModifiedFields |= EstimateModifiedFieldType.PartPrice) : (ModifiedFields & ~EstimateModifiedFieldType.PartPrice));
		}
	}

	public bool DescriptionModified
	{
		get
		{
			if ((ModifiedFields & EstimateModifiedFieldType.Description) <= EstimateModifiedFieldType.None)
			{
				return AllFieldsModified;
			}
			return true;
		}
		set
		{
			ModifiedFields = (value ? (ModifiedFields |= EstimateModifiedFieldType.Description) : (ModifiedFields & ~EstimateModifiedFieldType.Description));
		}
	}

	public bool PaintHoursModified
	{
		get
		{
			if ((ModifiedFields & EstimateModifiedFieldType.PaintHours) <= EstimateModifiedFieldType.None)
			{
				return AllFieldsModified;
			}
			return true;
		}
		set
		{
			ModifiedFields = (value ? (ModifiedFields |= EstimateModifiedFieldType.PaintHours) : (ModifiedFields & ~EstimateModifiedFieldType.PaintHours));
		}
	}

	public bool LaborHoursModified
	{
		get
		{
			if ((ModifiedFields & EstimateModifiedFieldType.LaborHours) <= EstimateModifiedFieldType.None)
			{
				return AllFieldsModified;
			}
			return true;
		}
		set
		{
			ModifiedFields = (value ? (ModifiedFields |= EstimateModifiedFieldType.LaborHours) : (ModifiedFields & ~EstimateModifiedFieldType.LaborHours));
		}
	}

	public bool AllFieldsModified => ModifiedFields == EstimateModifiedFieldType.EstimateAllFields;

	public EstimatePartTracking PartTracking { get; set; }

	public List<EstimatePriceLaborInfo> PriceLaborInfoCollection { get; private set; }

	public EstimateLinePdr Pdr { get; set; }

	public decimal PreAdjustmentPrice { get; set; }

	public PriceAdjustment PriceAdjustment { get; set; }

	public bool RPVExist { get; set; }

	public RecondRecoreType RecondRecoreType { get; set; }

	public string SourceChangeReasonCode { get; set; }

	public SourceStatusType? SourceStatus { get; set; }

	public string PartnerLineIdentifier { get; set; }

	public string[] PartnerSupplierInfo { get; set; }

	public string CiecaCode { get; set; }

	public string SupplierQuoteNumber { get; set; }

	public DateTime? SupplierQuoteExpDateTimeUtc { get; set; }

	public string SupplierName { get; set; }

	public string SupplierContactFirstName { get; set; }

	public string SupplierContactLastName { get; set; }

	public string SupplierAddress1 { get; set; }

	public string SupplierAddress2 { get; set; }

	public string SupplierCity { get; set; }

	public string SupplierStateCode { get; set; }

	public string SupplierZipCode { get; set; }

	public string SupplierPhoneNumber { get; set; }

	public string SupplierFaxNumber { get; set; }

	public string PromoPricingNote { get; set; }

	public EstimateLineData()
	{
		ModifiedFields = EstimateModifiedFieldType.None;
		PartChargeCategory = ChargeCategorySubType.PartStd;
		PriceAdjustment = new PriceAdjustment();
		Betterment = new PriceAdjustment();
		PartTracking = new EstimatePartTracking();
		PriceLaborInfoCollection = new List<EstimatePriceLaborInfo>();
		PartnerLineIdentifier = string.Empty;
		PartnerSupplierInfo = new string[0];
	}

	public void CheckPropertyData(IEstimateLineProperty lineProperty, bool createOne)
	{
		if (createOne && lineProperty.LineData == null)
		{
			lineProperty.SetIDBPropData(new EstimateLineData());
		}
	}

	public bool Exists(IEstimateLineProperty lineProperty)
	{
		Guard.RequireIsNotNull(lineProperty, "lineProperty");
		return lineProperty.LineData != null;
	}

	public bool IsPriceIncluded()
	{
		return false;
	}

	public bool IsPaintIncluded()
	{
		return false;
	}

	public bool IsLaborIncluded()
	{
		return false;
	}

	public void ResetDirtyFlag()
	{
		_isDirty = false;
	}

	public bool IsDataDirty()
	{
		return _isDirty;
	}

	public object Clone()
	{
		EstimateLineData estimateLineData = new EstimateLineData();
		copyData(estimateLineData, this);
		return estimateLineData;
	}

	public void CheckLineData(IEstimateLine line, bool createOne)
	{
		if (createOne && line.LineData == null)
		{
			line.SetIDBData(new EstimateLineData());
		}
	}

	public void SetPropertyDataToLineData(IEstimateLine line)
	{
		if (line.LineData != null)
		{
			copyData(line.LineData, this);
		}
	}

	public void SetLineDataToPropertyData(IEstimateLine line)
	{
		if (line.LineData != null)
		{
			copyData(this, line.LineData);
		}
	}

	public void SetModifyFlagsToFalse()
	{
		_isDirty = false;
	}

	private void copyData(EstimateLineData copyTo, EstimateLineData copyFrom)
	{
		Guard.RequireIsNotNull(copyTo, "copyTo");
		Guard.RequireIsNotNull(copyFrom, "copyFrom");
		copyTo.RecondRecoreType = copyFrom.RecondRecoreType;
		copyTo.LineTagType = copyFrom.LineTagType;
		copyTo.LineType = copyFrom.LineType;
		copyTo.ModifiedFields = copyFrom.ModifiedFields;
		copyTo.IsSubletGlassLine = copyFrom.IsSubletGlassLine;
		copyTo.LineModifyEstID = copyFrom.LineModifyEstID;
		copyTo.LkqTag = copyFrom.LkqTag;
		copyTo.IsCustomerPay = copyFrom.IsCustomerPay;
		copyTo.RPVExist = copyFrom.RPVExist;
		copyTo.IsOfflineSource = copyFrom.IsOfflineSource;
		copyTo.IsRecommendedByRule = copyFrom.IsRecommendedByRule;
		copyTo.PartChargeCategory = copyFrom.PartChargeCategory;
		copyTo.PreAdjustmentPrice = copyFrom.PreAdjustmentPrice;
		copyTo.IsDesciptionModified = copyFrom.IsDesciptionModified;
		copyTo.PrefixDescription = copyFrom.PrefixDescription;
		copyTo.SuffixDescription = copyFrom.SuffixDescription;
		copyTo.CiecaCode = copyFrom.CiecaCode;
		copyTo.PriceAdjustment.AdjustmentType = copyFrom.PriceAdjustment.AdjustmentType;
		copyTo.PriceAdjustment.MethodType = copyFrom.PriceAdjustment.MethodType;
		copyTo.PriceAdjustment.Percentage = copyFrom.PriceAdjustment.Percentage;
		copyTo.Betterment.AdjustmentType = copyFrom.Betterment.AdjustmentType;
		copyTo.Betterment.MethodType = copyFrom.Betterment.MethodType;
		copyTo.Betterment.Percentage = copyFrom.Betterment.Percentage;
		copyTo.Note = copyFrom.Note;
		copyTo.IsPreferred = copyFrom.IsPreferred;
		copyTo.SourceStatus = copyFrom.SourceStatus;
		copyTo.SourceChangeReasonCode = copyFrom.SourceChangeReasonCode;
		copyTo.PartnerLineIdentifier = copyFrom.PartnerLineIdentifier;
		copyTo.SupplierAddress1 = copyFrom.SupplierAddress1;
		copyTo.SupplierAddress2 = copyFrom.SupplierAddress2;
		copyTo.SupplierCity = copyFrom.SupplierCity;
		copyTo.SupplierContactFirstName = copyFrom.SupplierContactFirstName;
		copyTo.SupplierContactLastName = copyFrom.SupplierContactLastName;
		copyTo.SupplierFaxNumber = copyFrom.SupplierFaxNumber;
		copyTo.SupplierName = copyFrom.SupplierName;
		copyTo.SupplierPhoneNumber = copyFrom.SupplierPhoneNumber;
		copyTo.SupplierQuoteExpDateTimeUtc = copyFrom.SupplierQuoteExpDateTimeUtc;
		copyTo.SupplierQuoteNumber = copyFrom.SupplierQuoteNumber;
		copyTo.SupplierStateCode = copyFrom.SupplierStateCode;
		copyTo.SupplierZipCode = copyFrom.SupplierZipCode;
		copyTo.PromoPricingNote = copyFrom.PromoPricingNote;
		if (copyFrom.PartnerSupplierInfo != null)
		{
			copyTo.PartnerSupplierInfo = new string[copyFrom.PartnerSupplierInfo.Length];
			for (int i = 0; i < copyFrom.PartnerSupplierInfo.Length; i++)
			{
				copyTo.PartnerSupplierInfo[i] = copyFrom.PartnerSupplierInfo[i];
			}
		}
		if (copyFrom.Pdr != null)
		{
			copyTo.Pdr = copyFrom.Pdr.Clone();
		}
		if (copyFrom.PartTracking != null)
		{
			copyTo.PartTracking.QuantityOrdered = copyFrom.PartTracking.QuantityOrdered;
			copyTo.PartTracking.QuantityReceived = copyFrom.PartTracking.QuantityReceived;
			copyTo.PartTracking.IsBackOrdered = copyFrom.PartTracking.IsBackOrdered;
			copyTo.PartTracking.VendorCode = copyFrom.PartTracking.VendorCode;
			copyTo.PartTracking.IsChange = copyFrom.PartTracking.IsChange;
			copyTo.PartTracking.ListAmount = copyFrom.PartTracking.ListAmount;
		}
	}
}
