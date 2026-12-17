using System;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Estimating.LineData;

public class PartCodeData : IStdDBLine, IStdDBProperty
{
	private bool _dirty;

	private decimal? _price;

	private decimal? _paintHours;

	private decimal? _laborHours;

	public string PartCodeId { get; set; }

	public short? GroupId { get; set; }

	public string Description { get; set; }

	public EstimatePartType? PartType { get; set; }

	public EstimateOperationType? OperationType { get; set; }

	public ChargeCategorySubType? LaborChargeCategory { get; set; }

	public ChargeCategorySubType? PartChargeCategory { get; set; }

	public decimal? Price
	{
		get
		{
			return _price;
		}
		set
		{
			_price = value;
			if (value.HasValue)
			{
				_price = Math.Round(value.Value * 1.00m, 2, MidpointRounding.AwayFromZero);
			}
		}
	}

	public int? PriceEstimating => (int)(Price * (decimal?)100).Value;

	public decimal? PaintHours
	{
		get
		{
			return _paintHours;
		}
		set
		{
			_paintHours = value;
			if (value.HasValue)
			{
				_paintHours = Math.Round(value.Value * 1.0m, 1, MidpointRounding.AwayFromZero);
			}
		}
	}

	public int PaintHoursEstimating => (int)(PaintHours * (decimal?)10).Value;

	public decimal? LaborHours
	{
		get
		{
			return _laborHours;
		}
		set
		{
			_laborHours = value;
			if (value.HasValue)
			{
				_laborHours = Math.Round(value.Value * 1.0m, 1, MidpointRounding.AwayFromZero);
			}
		}
	}

	public int? LaborHoursEstimating => (int)(LaborHours * (decimal?)10).Value;

	public string RFPartCode { get; set; }

	public string CCCPartType { get; set; }

	public string ClaimTypes { get; set; }

	public void CheckPropertyData(IEstimateLineProperty lineProperty, bool createOne)
	{
		Guard.RequireIsNotNull(lineProperty, "lineProperty");
		if (lineProperty.GetIDBPropData<PartCodeData>() == null && createOne)
		{
			IStdDBProperty iDBPropData = new PartCodeData();
			lineProperty.SetIDBPropData(iDBPropData);
		}
	}

	public bool Exists(IEstimateLineProperty lineProperty)
	{
		Guard.RequireIsNotNull(lineProperty, "lineProperty");
		return lineProperty.GetIDBPropData<PartCodeData>() != null;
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
		_dirty = false;
	}

	public bool IsDataDirty()
	{
		return _dirty;
	}

	public object Clone()
	{
		return MemberwiseClone();
	}

	public void CheckLineData(IEstimateLine line, bool createOne)
	{
		Guard.RequireIsNotNull(line, "line");
		IStdDBLine iDBData = line.GetIDBData<PartCodeData>();
		if (createOne && iDBData == null)
		{
			line.SetIDBData(new PartCodeData());
		}
	}

	public void SetPropertyDataToLineData(IEstimateLine line)
	{
		Guard.RequireIsNotNull(line, "line");
		PartCodeData iDBData = line.GetIDBData<PartCodeData>();
		if (iDBData != null)
		{
			copyData(iDBData, this);
		}
	}

	public void SetLineDataToPropertyData(IEstimateLine line)
	{
		Guard.RequireIsNotNull(line, "line");
		PartCodeData iDBData = line.GetIDBData<PartCodeData>();
		if (iDBData != null)
		{
			copyData(this, iDBData);
		}
	}

	public void SetModifyFlagsToFalse()
	{
	}

	private void copyData(PartCodeData copyTo, PartCodeData copyFrom)
	{
		Guard.RequireIsNotNull(copyTo, "copyTo");
		Guard.RequireIsNotNull(copyFrom, "copyFrom");
		copyTo.PartCodeId = copyFrom.PartCodeId;
		copyTo.GroupId = copyFrom.GroupId;
		copyTo.Description = copyFrom.Description;
		copyTo.PartType = copyFrom.PartType;
		copyTo.OperationType = copyFrom.OperationType;
		copyTo.LaborChargeCategory = copyFrom.LaborChargeCategory;
		copyTo.PartChargeCategory = copyFrom.PartChargeCategory;
		copyTo.Price = copyFrom.Price;
		copyTo.PaintHours = copyFrom.PaintHours;
		copyTo.LaborHours = copyFrom.LaborHours;
		copyTo.RFPartCode = copyFrom.RFPartCode;
		copyTo.CCCPartType = copyFrom.CCCPartType;
		copyTo.ClaimTypes = copyFrom.ClaimTypes;
	}
}
