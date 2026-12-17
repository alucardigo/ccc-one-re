using System;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Estimating;

public sealed class RpsData : IStdDBLine, IStdDBProperty, IVendorDataProvider
{
	private bool _dirty;

	private decimal _price;

	private decimal? _primaryDamageUnits;

	private decimal? _secondaryDamageUnits;

	public short PNC { get; set; }

	public string InterchangeCode { get; set; }

	public string StockNumber { get; set; }

	public string SupplierID { get; set; }

	public string BusinessSupplierID { get; set; }

	public string InventoryLocationID { get; set; }

	public string SupplierDisplayName { get; set; }

	public string SupplierDesignations { get; set; }

	public short DamageHours { get; set; }

	public string Description { get; set; }

	public string InterchangeDesc { get; set; }

	public decimal Price
	{
		get
		{
			return _price;
		}
		set
		{
			_price = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public int PriceEstimating => (int)Math.Round(_price * 100m, 0, MidpointRounding.AwayFromZero);

	public bool SupplerPreferred { get; set; }

	public string Grade { get; set; }

	public string PrimaryDamageLocation { get; set; }

	public string PrimaryDamageType { get; set; }

	public decimal? PrimaryDamageUnits
	{
		get
		{
			return _primaryDamageUnits;
		}
		set
		{
			_primaryDamageUnits = value;
			if (value.HasValue)
			{
				_primaryDamageUnits = Math.Round(value.Value * 1.0m, 1, MidpointRounding.AwayFromZero);
			}
		}
	}

	public int PrimaryDamageEstimatingUnits => (int)(PrimaryDamageUnits ?? 0m);

	public string SecondaryDamageLocation { get; set; }

	public string SecondaryDamageType { get; set; }

	public decimal? SecondaryDamageUnits
	{
		get
		{
			return _secondaryDamageUnits;
		}
		set
		{
			_secondaryDamageUnits = value;
			if (value.HasValue)
			{
				_secondaryDamageUnits = Math.Round(value.Value * 1.0m, 1, MidpointRounding.AwayFromZero);
			}
		}
	}

	public int SecondaryDamageEstimatingUnits => (int)(SecondaryDamageUnits ?? 0m);

	public string MeasurementType { get; set; }

	public string MethodOfPricing { get; set; }

	public string SupplierContactFirstName { get; set; }

	public string SupplierContactLastName { get; set; }

	public string SupplierAddress1 { get; set; }

	public string SupplierAddress2 { get; set; }

	public string SupplierCity { get; set; }

	public string SupplierStateCode { get; set; }

	public string SupplierZipCode { get; set; }

	public string SupplierPhoneNumberPrimary { get; set; }

	public string SupplierPhoneNumberSecondary { get; set; }

	public string SupplierFaxNumber { get; set; }

	public string QuoteNumber { get; set; }

	public DateTime? QuoteExpiration { get; set; }

	public string CompanyName => SupplierDisplayName;

	public string ContactFirstName => SupplierContactFirstName;

	public string ContactLastName => SupplierContactLastName;

	public string Address1 => SupplierAddress1;

	public string Address2 => SupplierAddress2;

	public string City => SupplierCity;

	public string State => SupplierStateCode;

	public string Zip => SupplierZipCode;

	public string PrimaryPhone => SupplierPhoneNumberPrimary;

	public string SecondaryPhone => SupplierPhoneNumberSecondary;

	public string Fax => SupplierFaxNumber;

	public void CheckPropertyData(IEstimateLineProperty lineProperty, bool createOne)
	{
		Guard.RequireIsNotNull(lineProperty, "lineProperty");
		if (lineProperty.GetIDBPropData<RpsData>() == null && createOne)
		{
			IStdDBProperty iDBPropData = new RpsData();
			lineProperty.SetIDBPropData(iDBPropData);
		}
	}

	public bool Exists(IEstimateLineProperty lineProperty)
	{
		Guard.RequireIsNotNull(lineProperty, "lineProperty");
		return lineProperty.GetIDBPropData<RpsData>() != null;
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
		if (line.GetIDBData<RpsData>() == null && createOne)
		{
			IStdDBLine iDBData = new RpsData();
			line.SetIDBData(iDBData);
		}
	}

	public void SetPropertyDataToLineData(IEstimateLine line)
	{
		Guard.RequireIsNotNull(line, "line");
		RpsData iDBData = line.GetIDBData<RpsData>();
		if (iDBData != null)
		{
			iDBData.PNC = PNC;
			iDBData.InterchangeCode = InterchangeCode;
			iDBData.StockNumber = StockNumber;
			iDBData.SupplierID = SupplierID;
			iDBData.BusinessSupplierID = BusinessSupplierID;
			iDBData.InventoryLocationID = InventoryLocationID;
			iDBData.SupplierDisplayName = SupplierDisplayName;
			iDBData.SupplierDesignations = SupplierDesignations;
			iDBData.DamageHours = DamageHours;
			iDBData.Description = Description;
			iDBData.InterchangeDesc = InterchangeDesc;
			iDBData.Price = Price;
			iDBData.SupplerPreferred = SupplerPreferred;
			iDBData.Grade = Grade;
			iDBData.PrimaryDamageLocation = PrimaryDamageLocation;
			iDBData.PrimaryDamageType = PrimaryDamageType;
			iDBData.PrimaryDamageUnits = PrimaryDamageUnits;
			iDBData.SecondaryDamageLocation = SecondaryDamageLocation;
			iDBData.SecondaryDamageType = SecondaryDamageType;
			iDBData.SecondaryDamageUnits = SecondaryDamageUnits;
			iDBData.MeasurementType = MeasurementType;
			iDBData.MethodOfPricing = MethodOfPricing;
			iDBData.SupplierContactFirstName = SupplierContactFirstName;
			iDBData.SupplierContactLastName = SupplierContactLastName;
			iDBData.SupplierAddress1 = SupplierAddress1;
			iDBData.SupplierAddress2 = SupplierAddress2;
			iDBData.SupplierCity = SupplierCity;
			iDBData.SupplierStateCode = SupplierStateCode;
			iDBData.SupplierZipCode = SupplierZipCode;
			iDBData.SupplierPhoneNumberPrimary = SupplierPhoneNumberPrimary;
			iDBData.SupplierPhoneNumberSecondary = SupplierPhoneNumberSecondary;
			iDBData.SupplierFaxNumber = SupplierFaxNumber;
			iDBData.QuoteNumber = QuoteNumber;
			iDBData.QuoteExpiration = QuoteExpiration;
		}
	}

	public void SetLineDataToPropertyData(IEstimateLine line)
	{
		Guard.RequireIsNotNull(line, "line");
		RpsData iDBData = line.GetIDBData<RpsData>();
		if (iDBData != null)
		{
			PNC = iDBData.PNC;
			InterchangeCode = iDBData.InterchangeCode;
			StockNumber = iDBData.StockNumber;
			SupplierID = iDBData.SupplierID;
			BusinessSupplierID = iDBData.BusinessSupplierID;
			InventoryLocationID = iDBData.InventoryLocationID;
			SupplierDisplayName = iDBData.SupplierDisplayName;
			SupplierDesignations = iDBData.SupplierDesignations;
			DamageHours = iDBData.DamageHours;
			Description = iDBData.Description;
			InterchangeDesc = iDBData.InterchangeDesc;
			Price = iDBData.Price;
			SupplerPreferred = iDBData.SupplerPreferred;
			Grade = iDBData.Grade;
			PrimaryDamageLocation = iDBData.PrimaryDamageLocation;
			PrimaryDamageType = iDBData.PrimaryDamageType;
			PrimaryDamageUnits = iDBData.PrimaryDamageUnits;
			SecondaryDamageLocation = iDBData.SecondaryDamageLocation;
			SecondaryDamageType = iDBData.SecondaryDamageType;
			SecondaryDamageUnits = iDBData.SecondaryDamageUnits;
			MeasurementType = iDBData.MeasurementType;
			MethodOfPricing = iDBData.MethodOfPricing;
			SupplierContactFirstName = iDBData.SupplierContactFirstName;
			SupplierContactLastName = iDBData.SupplierContactLastName;
			SupplierAddress1 = iDBData.SupplierAddress1;
			SupplierAddress2 = iDBData.SupplierAddress2;
			SupplierCity = iDBData.SupplierCity;
			SupplierStateCode = iDBData.SupplierStateCode;
			SupplierZipCode = iDBData.SupplierZipCode;
			SupplierPhoneNumberPrimary = iDBData.SupplierPhoneNumberPrimary;
			SupplierPhoneNumberSecondary = iDBData.SupplierPhoneNumberSecondary;
			SupplierFaxNumber = iDBData.SupplierFaxNumber;
			QuoteNumber = iDBData.QuoteNumber;
			QuoteExpiration = iDBData.QuoteExpiration;
		}
	}

	public void SetModifyFlagsToFalse()
	{
	}
}
