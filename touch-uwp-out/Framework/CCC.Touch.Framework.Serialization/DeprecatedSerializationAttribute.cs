using System;

namespace CCC.Touch.Framework.Serialization;

[AttributeUsage(AttributeTargets.Property)]
public sealed class DeprecatedSerializationAttribute : Attribute
{
	public short DeprecatedVersion { get; set; }

	public DeprecatedSerializationAttribute(short deprecatedVersion)
	{
		DeprecatedVersion = deprecatedVersion;
	}
}
