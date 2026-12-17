using System;

namespace CCC.Touch.Framework;

public class CCCEnumSwitchException : CCCException
{
	public CCCEnumSwitchException(Enum value)
		: base(string.Concat("Case for enumeration value (", value.GetType(), ".", value, ") not defined in switch statement.  "))
	{
	}

	public CCCEnumSwitchException(string value)
		: base("Case for enumeration value (String." + value + ") not defined in switch statement.  ")
	{
	}
}
