using System;
using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

[DataContract]
public sealed class TireDatabasePart
{
	private string _id;

	private string _brandKey;

	private short _mileWarranty;

	private string _name;

	private string _partNumber;

	private string _rating;

	private string _sideWall;

	private string _size;

	private int _sizeOrder;

	private short _treadDepth;

	private int _price;

	private bool _discontinued;

	[IgnoreDataMember]
	public string CCCPartNo => string.Format("{0}{1}", new object[2] { BrandKey, ID });

	[DataMember(Name = "id")]
	public string ID
	{
		get
		{
			return _id;
		}
		set
		{
			Guard.AssertIsValidString("id", value, 1, 5);
			_id = value;
		}
	}

	[DataMember(Name = "bk")]
	public string BrandKey
	{
		get
		{
			return _brandKey;
		}
		set
		{
			Guard.AssertIsValidString("brandKey", value, 1, 2);
			_brandKey = value;
		}
	}

	[DataMember(Name = "d")]
	public bool Discontinued
	{
		get
		{
			return _discontinued;
		}
		set
		{
			_discontinued = value;
		}
	}

	[IgnoreDataMember]
	public string DiscontinuedIndicator
	{
		get
		{
			if (!Discontinued)
			{
				return "-";
			}
			return "D";
		}
		set
		{
			Discontinued = string.Compare(value, "D", StringComparison.CurrentCultureIgnoreCase) == 0;
		}
	}

	[DataMember(Name = "w")]
	public short MileWarranty
	{
		get
		{
			return _mileWarranty;
		}
		set
		{
			_mileWarranty = value;
		}
	}

	[DataMember(Name = "nm")]
	public string Name
	{
		get
		{
			return _name;
		}
		set
		{
			Guard.AssertIsValidString("name", value, 1, 50);
			_name = value;
		}
	}

	[DataMember(Name = "pn")]
	public string PartNumber
	{
		get
		{
			return _partNumber;
		}
		set
		{
			Guard.AssertIsValidString("partNumber", value, 1, 50);
			_partNumber = value;
		}
	}

	[DataMember(Name = "r")]
	public string Rating
	{
		get
		{
			return _rating;
		}
		set
		{
			Guard.AssertIsValidString("rating", value, 0, 25, isNullValid: true);
			_rating = value ?? string.Empty;
		}
	}

	[DataMember(Name = "sw")]
	public string SideWall
	{
		get
		{
			return _sideWall;
		}
		set
		{
			Guard.AssertIsValidString("sideWall", value, 0, 25, isNullValid: true);
			_sideWall = value ?? string.Empty;
		}
	}

	[DataMember(Name = "s")]
	public string Size
	{
		get
		{
			return _size;
		}
		set
		{
			Guard.AssertIsValidString("size", value, 1, 50);
			_size = value;
		}
	}

	[DataMember(Name = "so")]
	public int SizeOrder
	{
		get
		{
			return _sizeOrder;
		}
		set
		{
			_sizeOrder = value;
		}
	}

	[DataMember(Name = "td")]
	public short TreadDepth
	{
		get
		{
			return _treadDepth;
		}
		set
		{
			_treadDepth = value;
		}
	}

	[DataMember(Name = "p")]
	public int Price
	{
		get
		{
			return _price;
		}
		set
		{
			_price = value;
		}
	}
}
