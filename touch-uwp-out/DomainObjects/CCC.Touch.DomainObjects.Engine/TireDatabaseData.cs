using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Engine;

public sealed class TireDatabaseData : IStdDBPart, IStdDBLine, IStdDBProperty
{
	public sealed class TireDbData
	{
		public string Brand { get; set; }

		public string Abbreviation2 { get; set; }

		public int PriceID { get; set; }

		public int OriginalLaborHours { get; set; }

		public int OriginalPrice { get; set; }

		public int DealerID { get; set; }
	}

	public sealed class TireDbPart
	{
		public string CccPartNo { get; set; }

		public string PartNumber { get; set; }

		public string Abbreviation1 { get; set; }

		public string Size { get; set; }

		public int SizeOrder { get; set; }

		public string Name { get; set; }

		public string SideWall { get; set; }

		public short MileWarranty { get; set; }

		public short TreadDepth { get; set; }

		public string Discontinued { get; set; }

		public string Rating { get; set; }
	}

	private bool _dirty;

	private int _dealerID;

	private string _tireAbbreviation2;

	private string _tireBrand;

	private int _tireOriginalLaborHours;

	private int _tireOriginalPrice;

	private int _tirePriceID;

	private string _cccPartNo;

	private string _tireAbbreviation1;

	private string _tireDiscontinued;

	private short _tireMileWarranty;

	private string _tireName;

	private string _tirePartNumber;

	private string _tireRating;

	private string _tireSideWall;

	private string _tireSize;

	private int _tireSizeOrder;

	private short _tireTreadDepth;

	public int DealerID
	{
		get
		{
			return _dealerID;
		}
		set
		{
			if (_dealerID != value)
			{
				_dealerID = value;
				_dirty = true;
			}
		}
	}

	public string TireAbbreviation2
	{
		get
		{
			return _tireAbbreviation2;
		}
		set
		{
			if (_tireAbbreviation2 != value)
			{
				_tireAbbreviation2 = value;
				_dirty = true;
			}
		}
	}

	public string TireBrand
	{
		get
		{
			return _tireBrand;
		}
		set
		{
			if (_tireBrand != value)
			{
				_tireBrand = value;
				_dirty = true;
			}
		}
	}

	public int TireOriginalLaborHours
	{
		get
		{
			return _tireOriginalLaborHours;
		}
		set
		{
			if (_tireOriginalLaborHours != value)
			{
				_tireOriginalLaborHours = value;
				_dirty = true;
			}
		}
	}

	public int TireOriginalPrice
	{
		get
		{
			return _tireOriginalPrice;
		}
		set
		{
			if (_tireOriginalPrice != value)
			{
				_tireOriginalPrice = value;
				_dirty = true;
			}
		}
	}

	public int TirePriceID
	{
		get
		{
			return _tirePriceID;
		}
		set
		{
			if (_tirePriceID != value)
			{
				_tirePriceID = value;
				_dirty = true;
			}
		}
	}

	public string CCCPartNo
	{
		get
		{
			return _cccPartNo;
		}
		set
		{
			if (_cccPartNo != value)
			{
				_cccPartNo = value;
				_dirty = true;
			}
		}
	}

	public string TireAbbreviation1
	{
		get
		{
			return _tireAbbreviation1;
		}
		set
		{
			if (_tireAbbreviation1 != value)
			{
				_tireAbbreviation1 = value;
				_dirty = true;
			}
		}
	}

	public string TireDiscontinued
	{
		get
		{
			return _tireDiscontinued;
		}
		set
		{
			if (_tireDiscontinued != value)
			{
				_tireDiscontinued = value;
				_dirty = true;
			}
		}
	}

	public short TireMileWarranty
	{
		get
		{
			return _tireMileWarranty;
		}
		set
		{
			if (_tireMileWarranty != value)
			{
				_tireMileWarranty = value;
				_dirty = true;
			}
		}
	}

	public string TireName
	{
		get
		{
			return _tireName;
		}
		set
		{
			if (_tireName != value)
			{
				_tireName = value;
				_dirty = true;
			}
		}
	}

	public string TirePartNumber
	{
		get
		{
			return _tirePartNumber;
		}
		set
		{
			if (_tirePartNumber != value)
			{
				_tirePartNumber = value;
				_dirty = true;
			}
		}
	}

	public string TireRating
	{
		get
		{
			return _tireRating;
		}
		set
		{
			if (_tireRating != value)
			{
				_tireRating = value;
				_dirty = true;
			}
		}
	}

	public string TireSideWall
	{
		get
		{
			return _tireSideWall;
		}
		set
		{
			if (_tireSideWall != value)
			{
				_tireSideWall = value;
				_dirty = true;
			}
		}
	}

	public string TireSize
	{
		get
		{
			return _tireSize;
		}
		set
		{
			if (_tireSize != value)
			{
				_tireSize = value;
				_dirty = true;
			}
		}
	}

	public int TireSizeOrder
	{
		get
		{
			return _tireSizeOrder;
		}
		set
		{
			if (_tireSizeOrder != value)
			{
				_tireSizeOrder = value;
				_dirty = true;
			}
		}
	}

	public short TireTreadDepth
	{
		get
		{
			return _tireTreadDepth;
		}
		set
		{
			if (_tireTreadDepth != value)
			{
				_tireTreadDepth = value;
				_dirty = true;
			}
		}
	}

	public TireDatabaseData()
	{
		_dealerID = 0;
		_tireAbbreviation2 = string.Empty;
		_tireBrand = string.Empty;
		_tireOriginalLaborHours = 0;
		_tireOriginalPrice = 0;
		_tirePriceID = 0;
		_cccPartNo = string.Empty;
		_tireAbbreviation1 = string.Empty;
		_tireDiscontinued = string.Empty;
		_tireMileWarranty = 0;
		_tireName = string.Empty;
		_tirePartNumber = string.Empty;
		_tireRating = string.Empty;
		_tireSideWall = string.Empty;
		_tireSize = string.Empty;
		_tireSizeOrder = 0;
		_tireTreadDepth = 0;
		_dirty = false;
	}

	public TireDatabaseData(TireBrand tireBrand, TireDatabasePart tirePart, TireDealer tireDealerInfo, int price)
	{
		Guard.RequireIsNotNull(tireBrand, "tireBrand");
		Guard.RequireIsNotNull(tirePart, "tirePart");
		Guard.RequireIsNotNull(tireDealerInfo, "tireDealerInfo");
		TireBrand = tireBrand.Name;
		TireAbbreviation1 = tireBrand.Key;
		TireAbbreviation2 = tireBrand.ShortName;
		CCCPartNo = tirePart.CCCPartNo;
		TirePartNumber = tirePart.PartNumber;
		TireSize = tirePart.Size;
		TireSizeOrder = tirePart.SizeOrder;
		TireName = tirePart.Name;
		TireSideWall = tirePart.SideWall;
		TireMileWarranty = tirePart.MileWarranty;
		TireTreadDepth = tirePart.TreadDepth;
		TireDiscontinued = tirePart.DiscontinuedIndicator;
		TireRating = tirePart.Rating;
		DealerID = tireDealerInfo.DealerID;
		TirePriceID = tireDealerInfo.PriceID;
		TireOriginalPrice = price;
		TireOriginalLaborHours = 3;
	}

	public TireDatabaseData(TireBrand tireBrand, TireDatabasePart tirePart)
	{
		Guard.RequireIsNotNull(tireBrand, "tireBrand");
		Guard.RequireIsNotNull(tirePart, "tirePart");
		TireBrand = tireBrand.Name;
		TireAbbreviation1 = tireBrand.Key;
		TireAbbreviation2 = tireBrand.ShortName;
		CCCPartNo = tirePart.CCCPartNo;
		TirePartNumber = tirePart.PartNumber;
		TireSize = tirePart.Size;
		TireSizeOrder = tirePart.SizeOrder;
		TireName = tirePart.Name;
		TireSideWall = tirePart.SideWall;
		TireMileWarranty = tirePart.MileWarranty;
		TireTreadDepth = tirePart.TreadDepth;
		TireDiscontinued = tirePart.DiscontinuedIndicator;
		TireRating = tirePart.Rating;
		TireOriginalLaborHours = 3;
	}

	public TireDatabaseData(TireDbData tireDbData, TireDbPart tireDbPart)
	{
		Guard.RequireIsNotNull(tireDbData, "tireDbData");
		Guard.RequireIsNotNull(tireDbPart, "tireDbPart");
		DealerID = tireDbData.DealerID;
		TireBrand = tireDbData.Brand;
		TirePriceID = tireDbData.PriceID;
		TireAbbreviation1 = tireDbPart.Abbreviation1;
		TireAbbreviation2 = tireDbData.Abbreviation2;
		TireOriginalPrice = tireDbData.OriginalPrice;
		CCCPartNo = tireDbPart.CccPartNo;
		TirePartNumber = tireDbPart.PartNumber;
		TireSize = tireDbPart.Size;
		TireSizeOrder = tireDbPart.SizeOrder;
		TireName = tireDbPart.Name;
		TireSideWall = tireDbPart.SideWall;
		TireMileWarranty = tireDbPart.MileWarranty;
		TireTreadDepth = tireDbPart.TreadDepth;
		TireDiscontinued = tireDbPart.Discontinued;
		TireRating = tireDbPart.Rating;
		TireOriginalLaborHours = tireDbData.OriginalLaborHours;
	}

	public void CheckPropertyData(IEstimateLineProperty lineProperty, bool createOne)
	{
		if (lineProperty.GetIDBPropData<TireDatabaseData>() == null && createOne)
		{
			IStdDBProperty iDBPropData = new TireDatabaseData();
			lineProperty.SetIDBPropData(iDBPropData);
		}
	}

	public bool Exists(IEstimateLineProperty lineProperty)
	{
		Guard.RequireIsNotNull(lineProperty, "lineProperty");
		return lineProperty.GetIDBPropData<TireDatabaseData>() != null;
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
		return new TireDatabaseData
		{
			TireBrand = TireBrand,
			TireAbbreviation1 = TireAbbreviation1,
			TireAbbreviation2 = TireAbbreviation2,
			TirePriceID = TirePriceID,
			TireOriginalLaborHours = TireOriginalLaborHours,
			TireOriginalPrice = TireOriginalPrice,
			DealerID = DealerID,
			CCCPartNo = CCCPartNo,
			TirePartNumber = TirePartNumber,
			TireSize = TireSize,
			TireSizeOrder = TireSizeOrder,
			TireName = TireName,
			TireSideWall = TireSideWall,
			TireMileWarranty = TireMileWarranty,
			TireTreadDepth = TireTreadDepth,
			TireDiscontinued = TireDiscontinued,
			TireRating = TireRating,
			_dirty = IsDataDirty()
		};
	}

	public void CheckLineData(IEstimateLine line, bool createOne)
	{
		if (line.GetIDBData<TireDatabaseData>() == null && createOne)
		{
			IStdDBLine iDBData = new TireDatabaseData();
			line.SetIDBData(iDBData);
		}
	}

	public void SetPropertyDataToLineData(IEstimateLine line)
	{
		IStdDBLine iDBData = line.GetIDBData<TireDatabaseData>();
		if (iDBData != null)
		{
			TireDatabaseData tireDatabaseData = (TireDatabaseData)iDBData;
			tireDatabaseData.TireBrand = TireBrand;
			tireDatabaseData.TireAbbreviation1 = TireAbbreviation1;
			tireDatabaseData.TireAbbreviation2 = TireAbbreviation2;
			tireDatabaseData.TirePriceID = TirePriceID;
			tireDatabaseData.TireOriginalLaborHours = TireOriginalLaborHours;
			tireDatabaseData.TireOriginalPrice = TireOriginalPrice;
			tireDatabaseData.DealerID = DealerID;
			tireDatabaseData.CCCPartNo = CCCPartNo;
			tireDatabaseData.TirePartNumber = TirePartNumber;
			tireDatabaseData.TireSize = TireSize;
			tireDatabaseData.TireSizeOrder = TireSizeOrder;
			tireDatabaseData.TireName = TireName;
			tireDatabaseData.TireSideWall = TireSideWall;
			tireDatabaseData.TireMileWarranty = TireMileWarranty;
			tireDatabaseData.TireTreadDepth = TireTreadDepth;
			tireDatabaseData.TireDiscontinued = TireDiscontinued;
			tireDatabaseData.TireRating = TireRating;
		}
	}

	public void SetLineDataToPropertyData(IEstimateLine line)
	{
		IStdDBLine iDBData = line.GetIDBData<TireDatabaseData>();
		if (iDBData != null)
		{
			TireDatabaseData tireDatabaseData = (TireDatabaseData)iDBData;
			TireBrand = tireDatabaseData.TireBrand;
			TireAbbreviation1 = tireDatabaseData.TireAbbreviation1;
			TireAbbreviation2 = tireDatabaseData.TireAbbreviation2;
			TirePriceID = tireDatabaseData.TirePriceID;
			TireOriginalLaborHours = tireDatabaseData.TireOriginalLaborHours;
			TireOriginalPrice = tireDatabaseData.TireOriginalPrice;
			DealerID = tireDatabaseData.DealerID;
			CCCPartNo = tireDatabaseData.CCCPartNo;
			TirePartNumber = tireDatabaseData.TirePartNumber;
			TireSize = tireDatabaseData.TireSize;
			TireSizeOrder = tireDatabaseData.TireSizeOrder;
			TireName = tireDatabaseData.TireName;
			TireSideWall = tireDatabaseData.TireSideWall;
			TireMileWarranty = tireDatabaseData.TireMileWarranty;
			TireTreadDepth = tireDatabaseData.TireTreadDepth;
			TireDiscontinued = tireDatabaseData.TireDiscontinued;
			TireRating = tireDatabaseData.TireRating;
		}
	}

	public void SetModifyFlagsToFalse()
	{
	}
}
