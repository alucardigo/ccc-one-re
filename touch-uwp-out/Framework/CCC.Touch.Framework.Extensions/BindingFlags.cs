using System;

namespace CCC.Touch.Framework.Extensions;

[Flags]
public enum BindingFlags
{
	Instance = 4,
	Static = 8,
	Public = 0x10,
	NonPublic = 0x20,
	FlattenHierarchy = 0x40
}
