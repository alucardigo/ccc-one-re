using System;

namespace CCC.Touch.Framework.Serialization;

[AttributeUsage(AttributeTargets.Property, AllowMultiple = false)]
public sealed class CustomSerializerAttribute : Attribute
{
	public Type ConverterType { get; set; }

	public CustomSerializerAttribute(Type converterType)
	{
		ConverterType = converterType;
	}
}
