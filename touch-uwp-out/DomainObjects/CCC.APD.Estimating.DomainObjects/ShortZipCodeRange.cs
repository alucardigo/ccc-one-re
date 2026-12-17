using System;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

public sealed class ShortZipCodeRange
{
	private string _lowZipCode;

	private string _highZipCode;

	public string LowZipCode
	{
		get
		{
			return _lowZipCode;
		}
		set
		{
			Guard.AssertIsValidString("LowZipCode", value, 3, 3);
			Guard.Require(short.TryParse(value, out var _), "LowZipCode is not numeric");
			_lowZipCode = value;
		}
	}

	public string HighZipCode
	{
		get
		{
			return _highZipCode;
		}
		set
		{
			Guard.AssertIsValidString("HighZipCode", value, 3, 3);
			Guard.Require(short.TryParse(value, out var _), "HighZipCode is not numeric");
			_highZipCode = value;
		}
	}

	public ShortZipCodeRange()
	{
		LowZipCode = "000";
		HighZipCode = "999";
	}

	public ShortZipCodeRange(string lowZipCode, string highZipCode, bool isShortZipCode = true)
	{
		if (isShortZipCode)
		{
			LowZipCode = lowZipCode;
			HighZipCode = highZipCode;
		}
		else
		{
			LowZipCode = lowZipCode.SafeLeft(3);
			HighZipCode = highZipCode.SafeLeft(3);
		}
	}

	public bool IsZipInclusive(string zipCode)
	{
		Guard.RequireIsNotNull(zipCode, "zipCode");
		Guard.Require(zipCode.Length == 3 || zipCode.Length == 5, "zipCode.Length");
		string strB = zipCode;
		if (zipCode.Length == 5)
		{
			strB = zipCode.SafeLeft(3);
		}
		if (string.Compare(_lowZipCode, strB, StringComparison.CurrentCultureIgnoreCase) <= 0)
		{
			return string.Compare(_highZipCode, strB, StringComparison.CurrentCultureIgnoreCase) >= 0;
		}
		return false;
	}

	public bool IsRangeInclusive(ShortZipCodeRange zipCodeRange)
	{
		Guard.Require<ArgumentNullException>(zipCodeRange != null, "zipCodeRange");
		if (string.Compare(_lowZipCode, zipCodeRange._highZipCode, StringComparison.CurrentCultureIgnoreCase) <= 0)
		{
			return string.Compare(_highZipCode, zipCodeRange._lowZipCode, StringComparison.CurrentCultureIgnoreCase) >= 0;
		}
		return false;
	}
}
