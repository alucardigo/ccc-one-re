using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

[DataContract]
public sealed class StandardVehicleModel
{
	private string _code;

	private string _name;

	private bool _isActive;

	[DataMember(Name = "c")]
	public string Code
	{
		get
		{
			return _code;
		}
		set
		{
			Guard.AssertIsValidString("ModelCode", value, 3, 4);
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
			Guard.AssertIsValidString("ModelName", value, 0, 100);
			_name = value;
		}
	}
}
