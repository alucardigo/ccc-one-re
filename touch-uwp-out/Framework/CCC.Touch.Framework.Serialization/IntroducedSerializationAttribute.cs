using System;

namespace CCC.Touch.Framework.Serialization;

[AttributeUsage(AttributeTargets.Property)]
public sealed class IntroducedSerializationAttribute : Attribute
{
	public short IntroducedVersion { get; set; }

	public IntroducedSerializationAttribute(short introducedVersion)
	{
		IntroducedVersion = introducedVersion;
	}
}
