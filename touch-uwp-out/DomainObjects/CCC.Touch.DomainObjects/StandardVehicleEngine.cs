using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

[DataContract]
public sealed class StandardVehicleEngine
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
			Guard.AssertIsValidString("EngineCode", value, 2, 4);
			_code = value;
		}
	}

	[DataMember(Name = "e")]
	public string Name
	{
		get
		{
			return _name;
		}
		set
		{
			Guard.AssertIsValidString("EngineName", value, 0, 110);
			_name = value;
		}
	}
}
