using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.VehicleOptions;

public sealed class VehicleOption
{
	private string _code;

	private VehicleOptionType _type;

	public string Code
	{
		get
		{
			return _code;
		}
		set
		{
			Guard.AssertIsValidString("OptionCode", value, 2, 2);
			_code = value;
		}
	}

	public VehicleOptionType Type
	{
		get
		{
			return _type;
		}
		set
		{
			_type = value;
		}
	}
}
