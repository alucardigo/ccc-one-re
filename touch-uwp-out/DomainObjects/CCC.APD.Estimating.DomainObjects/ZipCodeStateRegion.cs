using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

[DataContract]
public sealed class ZipCodeStateRegion
{
	private byte _regionIndex;

	private string _stateCode;

	[DataMember(Name = "i")]
	public byte RegionIndex
	{
		get
		{
			return _regionIndex;
		}
		set
		{
			Guard.AssertRange("RegionIndex", value, (byte)1, (byte)9);
			_regionIndex = value;
		}
	}

	[DataMember(Name = "s")]
	public string StateCode
	{
		get
		{
			return _stateCode;
		}
		set
		{
			Guard.AssertIsValidString("StateCode", value, 2, 2);
			_stateCode = value;
		}
	}

	[DataMember(Name = "zr")]
	public ShortZipCodeRange ZipCodeRange { get; set; }
}
