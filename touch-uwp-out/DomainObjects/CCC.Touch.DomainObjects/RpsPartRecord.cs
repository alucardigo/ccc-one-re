using CCC.Touch.Framework.Data;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

public sealed class RpsPartRecord
{
	private short _partCode;

	private string _interchangeCode;

	private string _stockNumber;

	private string _description;

	private string _interchangeDescription;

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

	[FixedLengthField(Order = 4, Length = 3)]
	public short DamageHours { get; set; }

	[FixedLengthField(Order = 5, Length = 39)]
	public string Description
	{
		get
		{
			return _description;
		}
		set
		{
			Guard.AssertIsValidString("Description", value, 0, 39);
			_description = value.SafeTrim();
		}
	}

	[FixedLengthField(Order = 6, Length = 39)]
	public string InterchangeDescription
	{
		get
		{
			return _interchangeDescription;
		}
		set
		{
			Guard.AssertIsValidString("InterchangeDescription", value, 0, 41);
			_interchangeDescription = value.SafeTrim();
		}
	}

	[FixedLengthField(Order = 7, Length = 5)]
	public int Price { get; set; }
}
