using CCC.Touch.Framework.Data;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

public class RpsVehicleRecord
{
	private string _stockNumber;

	private string _vin;

	private string _year;

	private string _make;

	private string _modelDescription;

	private string _engineType;

	private string _mileage;

	[FixedLengthField(Order = 0, Length = 8)]
	public long SupplierId { get; set; }

	[FixedLengthField(Order = 1, Length = 6)]
	public string StockNumber
	{
		get
		{
			return _stockNumber;
		}
		set
		{
			Guard.AssertIsValidString("StockNumber", value, 6, 6);
			_stockNumber = value.SafeTrim();
		}
	}

	[FixedLengthField(Order = 2, Length = 17)]
	public string Vin
	{
		get
		{
			return _vin;
		}
		set
		{
			Guard.AssertIsValidString("Vin", value, 17, 17);
			_vin = value.SafeTrim();
		}
	}

	[FixedLengthField(Order = 3, Length = 2)]
	public string Year
	{
		get
		{
			return _year;
		}
		set
		{
			Guard.AssertIsValidString("Year", value, 2, 2);
			_year = value.SafeTrim();
		}
	}

	[FixedLengthField(Order = 4, Length = 4)]
	public string Make
	{
		get
		{
			return _make;
		}
		set
		{
			Guard.AssertIsValidString("Make", value, 4, 4);
			_make = value.SafeTrim();
		}
	}

	[FixedLengthField(Order = 6, Length = 30)]
	public string ModelDescription
	{
		get
		{
			return _modelDescription;
		}
		set
		{
			Guard.AssertIsValidString("ModelDescription", value, 30, 30);
			_modelDescription = value.SafeTrim();
		}
	}

	[FixedLengthField(Order = 7, Length = 10)]
	public string EngineType
	{
		get
		{
			return _engineType;
		}
		set
		{
			Guard.AssertIsValidString("EngineType", value, 10, 10);
			_engineType = value.SafeTrim();
		}
	}

	[FixedLengthField(Order = 8, Length = 6)]
	public string Mileage
	{
		get
		{
			return _mileage;
		}
		set
		{
			Guard.AssertIsValidString("Mileage", value, 6, 6);
			_mileage = value.SafeTrim();
		}
	}
}
