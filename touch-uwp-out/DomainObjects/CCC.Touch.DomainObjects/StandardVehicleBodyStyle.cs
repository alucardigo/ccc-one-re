using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

[DataContract]
public sealed class StandardVehicleBodyStyle
{
	private string _code;

	private string _name;

	[DataMember(Name = "c")]
	public string Code
	{
		get
		{
			return _code;
		}
		set
		{
			Guard.AssertIsValidString("BodyStyleCode", value, 1, 1);
			_code = value;
		}
	}

	[DataMember(Name = "d")]
	public string Name
	{
		get
		{
			return _name;
		}
		set
		{
			Guard.AssertIsValidString("BodyStyleName", value, 0, 8);
			_name = value;
		}
	}
}
