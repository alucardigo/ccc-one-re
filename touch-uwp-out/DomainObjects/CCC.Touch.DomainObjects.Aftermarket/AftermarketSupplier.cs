using System;
using System.Collections.Generic;
using System.Linq;
using System.Runtime.Serialization;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Aftermarket;

[DataContract]
public sealed class AftermarketSupplier
{
	private short _dealerId;

	private int _supplierId;

	private string _supplierCode;

	private string _supplierName;

	private string _supplierAddress;

	private string _supplierCity;

	private string _supplierStateCode;

	private string _supplierZipCode;

	private string _supplierPhone1;

	private string _supplierPhone2;

	private string _zipCodeRangesLow;

	private string _zipCodeRangesHigh;

	private List<ShortZipCodeRange> _zipCodeRanges;

	[DataMember(Name = "d")]
	public short DealerID
	{
		get
		{
			return _dealerId;
		}
		set
		{
			Guard.AssertRange("DealerId", value, (short)1, short.MaxValue);
			_dealerId = value;
		}
	}

	[DataMember(Name = "s")]
	public int SupplierID
	{
		get
		{
			return _supplierId;
		}
		set
		{
			Guard.AssertRange("SupplierID", value, 1, int.MaxValue);
			_supplierId = value;
		}
	}

	[DataMember(Name = "sc")]
	public string SupplierCode
	{
		get
		{
			return _supplierCode;
		}
		set
		{
			Guard.AssertIsValidString("SupplierCode", value, 1, 4);
			_supplierCode = value;
		}
	}

	[DataMember(Name = "n")]
	public string SupplierName
	{
		get
		{
			return _supplierName;
		}
		set
		{
			Guard.AssertIsValidString("SupplierName", value, 1, 50);
			_supplierName = value;
		}
	}

	[DataMember(Name = "a")]
	public string SupplierAddress
	{
		get
		{
			return _supplierAddress;
		}
		set
		{
			Guard.AssertIsValidString("SupplierAddress", value, 1, 30);
			_supplierAddress = value;
		}
	}

	[DataMember(Name = "c")]
	public string SupplierCity
	{
		get
		{
			return _supplierCity;
		}
		set
		{
			Guard.AssertIsValidString("SupplierCity", value, 1, 24);
			_supplierCity = value;
		}
	}

	[DataMember(Name = "t")]
	public string SupplierStateCode
	{
		get
		{
			return _supplierStateCode;
		}
		set
		{
			Guard.AssertIsValidString("SupplierStateCode", value, 2, 2);
			_supplierStateCode = value;
		}
	}

	[DataMember(Name = "z")]
	public string SupplierZipCode
	{
		get
		{
			return _supplierZipCode;
		}
		set
		{
			Guard.AssertIsValidString("SupplierZipCode", value, 0, 5);
			_supplierZipCode = value;
		}
	}

	[DataMember(Name = "p1")]
	public string SupplierPhone1
	{
		get
		{
			return _supplierPhone1;
		}
		set
		{
			Guard.AssertIsValidString("SupplierPhone1", value, 0, 10, isNullValid: true);
			_supplierPhone1 = value;
		}
	}

	[DataMember(Name = "p2")]
	public string SupplierPhone2
	{
		get
		{
			return _supplierPhone2;
		}
		set
		{
			Guard.AssertIsValidString("SupplierPhone2", value, 0, 10, isNullValid: true);
			_supplierPhone2 = value;
		}
	}

	[DataMember(Name = "zl")]
	public string LowZipCodeRangesCommaSeparated
	{
		get
		{
			return _zipCodeRangesLow;
		}
		set
		{
			Guard.AssertIsValidString("ZipCodeRangesLow", value, 1, null, isNullValid: true);
			_zipCodeRangesLow = value;
		}
	}

	[DataMember(Name = "zh")]
	public string HighZipCodeRangesCommaSeparated
	{
		get
		{
			return _zipCodeRangesHigh;
		}
		set
		{
			Guard.AssertIsValidString("ZipCodeRangesHigh", value, 1, null, isNullValid: true);
			_zipCodeRangesHigh = value;
		}
	}

	public List<ShortZipCodeRange> ZipCodeRanges
	{
		get
		{
			if (_zipCodeRanges == null)
			{
				List<ShortZipCodeRange> list = new List<ShortZipCodeRange>();
				List<string> list2 = (_zipCodeRangesLow ?? string.Empty).Split(new string[1] { "," }, StringSplitOptions.RemoveEmptyEntries).ToList();
				List<string> list3 = (_zipCodeRangesHigh ?? string.Empty).Split(new string[1] { "," }, StringSplitOptions.RemoveEmptyEntries).ToList();
				Guard.Require(list2.Count == list3.Count, "Invalid data detected.");
				for (int i = 0; i < list2.Count; i++)
				{
					list.Add(new ShortZipCodeRange(list2[i], list3[i]));
				}
				_zipCodeRanges = list;
			}
			return _zipCodeRanges;
		}
	}

	public string CompanyName => SupplierName;

	public string ContactFirstName => string.Empty;

	public string ContactLastName => string.Empty;

	public string Address1 => SupplierAddress;

	public string Address2 => string.Empty;

	public string City
	{
		get
		{
			if (string.IsNullOrEmpty(SupplierCity))
			{
				return string.Empty;
			}
			return SupplierCity;
		}
	}

	public string State => SupplierStateCode;

	public string Zip => SupplierZipCode;

	public string PrimaryPhone => SupplierPhone1;

	public string SecondaryPhone => SupplierPhone2;

	public string Fax => string.Empty;

	public void AppendZipCodeRange(ShortZipCodeRange zipCodeRange)
	{
		if (string.IsNullOrEmpty(LowZipCodeRangesCommaSeparated))
		{
			LowZipCodeRangesCommaSeparated = zipCodeRange.LowZipCode;
		}
		else
		{
			LowZipCodeRangesCommaSeparated = LowZipCodeRangesCommaSeparated + "," + zipCodeRange.LowZipCode;
		}
		if (string.IsNullOrEmpty(HighZipCodeRangesCommaSeparated))
		{
			HighZipCodeRangesCommaSeparated = zipCodeRange.HighZipCode;
		}
		else
		{
			HighZipCodeRangesCommaSeparated = HighZipCodeRangesCommaSeparated + "," + zipCodeRange.HighZipCode;
		}
	}
}
