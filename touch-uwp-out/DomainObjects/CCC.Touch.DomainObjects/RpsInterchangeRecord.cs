using CCC.Touch.Framework.Data;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

public sealed class RpsInterchangeRecord
{
	private short _partCode;

	private string _interchangeCode;

	private string _stockNumber;

	private string _grade;

	private string _primaryDamageLocation;

	private string _primaryDamageType;

	private string _secondaryDamageLocation;

	private string _secondaryDamageType;

	private string _unitOfMeasure;

	private string _priceMethod;

	private string _description;

	[FixedLengthField(Order = 0, Length = 3)]
	public short PartCode
	{
		get
		{
			return _partCode;
		}
		set
		{
			_partCode = value;
		}
	}

	[FixedLengthField(Order = 1, Length = 8)]
	public string InterchangeCode
	{
		get
		{
			return _interchangeCode;
		}
		set
		{
			Guard.AssertIsValidString("InterchangeCode", value, 8, 8);
			_interchangeCode = value.SafeTrim();
		}
	}

	[FixedLengthField(Order = 2, Length = 6)]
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

	[FixedLengthField(Order = 3, Length = 8)]
	public long SupplierId { get; set; }

	[FixedLengthField(Order = 4, Length = 1)]
	public string Grade
	{
		get
		{
			return _grade;
		}
		set
		{
			Guard.AssertIsValidString("Grade", value, 1, 1);
			_grade = value.SafeTrim();
		}
	}

	[FixedLengthField(Order = 5, Length = 1)]
	public string PrimaryDamageLocation
	{
		get
		{
			return _primaryDamageLocation;
		}
		set
		{
			Guard.AssertIsValidString("PrimaryDamageLocation", value, 1, 1);
			_primaryDamageLocation = value.SafeTrim();
		}
	}

	[FixedLengthField(Order = 6, Length = 1)]
	public string PrimaryDamageType
	{
		get
		{
			return _primaryDamageType;
		}
		set
		{
			Guard.AssertIsValidString("PrimaryDamageType", value, 1, 1);
			_primaryDamageType = value.SafeTrim();
		}
	}

	[FixedLengthField(Order = 7, Length = 3)]
	public short PrimaryDamageUnits { get; set; }

	[FixedLengthField(Order = 8, Length = 1)]
	public string SecondaryDamageLocation
	{
		get
		{
			return _secondaryDamageLocation;
		}
		set
		{
			Guard.AssertIsValidString("SecondaryDamageLocation", value, 1, 1);
			_secondaryDamageLocation = value.SafeTrim();
		}
	}

	[FixedLengthField(Order = 9, Length = 1)]
	public string SecondaryDamageType
	{
		get
		{
			return _secondaryDamageType;
		}
		set
		{
			Guard.AssertIsValidString("SecondaryDamageType", value, 1, 1);
			_secondaryDamageType = value.SafeTrim();
		}
	}

	[FixedLengthField(Order = 10, Length = 3)]
	public short SecondaryDamageUnits { get; set; }

	[FixedLengthField(Order = 11, Length = 1)]
	public string UnitOfMeasure
	{
		get
		{
			return _unitOfMeasure;
		}
		set
		{
			Guard.AssertIsValidString("UnitOfMeasure", value, 1, 1);
			_unitOfMeasure = value.SafeTrim();
		}
	}

	[FixedLengthField(Order = 12, Length = 1)]
	public string PriceMethod
	{
		get
		{
			return _priceMethod;
		}
		set
		{
			Guard.AssertIsValidString("PriceMethod", value, 1, 1);
			_priceMethod = value.SafeTrim();
		}
	}

	[FixedLengthField(Order = 13, Length = 41)]
	public string Description
	{
		get
		{
			return _description;
		}
		set
		{
			Guard.AssertIsValidString("Description", value, 0, 41);
			_description = value.SafeTrim();
		}
	}
}
