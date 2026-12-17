using System;

namespace CCC.Touch.Framework.Extensions;

[Flags]
public enum MemberTypes
{
	Constructor = 1,
	Event = 2,
	Field = 4,
	Method = 8,
	Property = 0x10
}
