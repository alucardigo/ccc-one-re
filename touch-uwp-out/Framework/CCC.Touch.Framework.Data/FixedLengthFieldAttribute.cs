using System;

namespace CCC.Touch.Framework.Data;

[AttributeUsage(AttributeTargets.Property, AllowMultiple = false)]
public sealed class FixedLengthFieldAttribute : Attribute
{
	public short Order { get; set; }

	public short Length { get; set; }
}
