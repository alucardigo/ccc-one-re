using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

public class LookupItem
{
	private string _code;

	private string _name;

	public string Code
	{
		get
		{
			return _code;
		}
		set
		{
			Guard.AssertIsValidString("Code", value, 1);
			_code = value;
		}
	}

	public string Name
	{
		get
		{
			return _name;
		}
		set
		{
			Guard.AssertIsValidString("Name", value, 0);
			_name = value;
		}
	}
}
