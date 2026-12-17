using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

[DataContract]
public sealed class TireBrand
{
	private string _name;

	private string _key;

	private string _shortName;

	[DataMember(Name = "n")]
	public string Name
	{
		get
		{
			return _name;
		}
		set
		{
			Guard.AssertIsValidString("brand", value, 1, 50);
			_name = value;
		}
	}

	[DataMember(Name = "k")]
	public string Key
	{
		get
		{
			return _key;
		}
		set
		{
			Guard.AssertIsValidString("key", value, 1, 2);
			_key = value;
		}
	}

	[DataMember(Name = "sn")]
	public string ShortName
	{
		get
		{
			return _shortName;
		}
		set
		{
			Guard.AssertIsValidString("ShortName", value, 0, 5, isNullValid: true);
			_shortName = value;
		}
	}
}
