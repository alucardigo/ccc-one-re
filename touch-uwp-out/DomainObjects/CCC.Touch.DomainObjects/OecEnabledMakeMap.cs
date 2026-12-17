using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

[DataContract]
public class OecEnabledMakeMap
{
	private string _cccMakeName;

	private string _manufacturer;

	private bool _isRFIAEnabled;

	private bool _isCOEnabled;

	[DataMember(Name = "cma")]
	public string CCCMakeCode
	{
		get
		{
			return _cccMakeName;
		}
		set
		{
			Guard.AssertIsValidString("OecEnabledMakeMap.CCCMakeCode", value, 1, 4);
			_cccMakeName = value;
		}
	}

	[DataMember(Name = "man")]
	public string Manufacturer
	{
		get
		{
			return _manufacturer;
		}
		set
		{
			Guard.AssertIsValidString("OecEnabledMakeMap.Manufacturer", value, 1, 50);
			_manufacturer = value;
		}
	}

	[DataMember(Name = "erf")]
	public bool IsRFIAEnabled
	{
		get
		{
			return _isRFIAEnabled;
		}
		set
		{
			_isRFIAEnabled = value;
		}
	}

	[DataMember(Name = "eco")]
	public bool IsCOEnabled
	{
		get
		{
			return _isCOEnabled;
		}
		set
		{
			_isCOEnabled = value;
		}
	}
}
