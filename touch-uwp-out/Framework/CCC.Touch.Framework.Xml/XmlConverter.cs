using System;
using System.Xml;

namespace CCC.Touch.Framework.Xml;

public static class XmlConverter
{
	public static string ToText(string value)
	{
		return value ?? string.Empty;
	}

	public static string ToText(Enum value)
	{
		if (value != null)
		{
			return value.ToString();
		}
		return string.Empty;
	}

	public static string ToText(DateTime? value)
	{
		if (value.HasValue)
		{
			return XmlConvert.ToString((DateTimeOffset)value.Value);
		}
		return string.Empty;
	}

	public static string ToText(Guid value)
	{
		if (!(value == Guid.Empty))
		{
			return XmlConvert.ToString(value);
		}
		return string.Empty;
	}

	public static string ToText(int? value)
	{
		if (value.HasValue)
		{
			return XmlConvert.ToString(value.Value);
		}
		return string.Empty;
	}

	public static string ToText(long? value)
	{
		if (value.HasValue)
		{
			return XmlConvert.ToString(value.Value);
		}
		return string.Empty;
	}

	public static string ToText(decimal? value)
	{
		if (value.HasValue)
		{
			return XmlConvert.ToString(value.Value);
		}
		return string.Empty;
	}

	public static string ToText(bool value)
	{
		return XmlConvert.ToString(value);
	}

	public static string ToText(bool? value)
	{
		if (value.HasValue)
		{
			return XmlConvert.ToString(value.Value);
		}
		return string.Empty;
	}

	public static Guid XmlToGuid(string value)
	{
		if (!string.IsNullOrEmpty(value))
		{
			return XmlConvert.ToGuid(value);
		}
		return Guid.Empty;
	}

	public static bool? XmlToNullableBoolean(string value)
	{
		if (!string.IsNullOrEmpty(value))
		{
			return XmlConvert.ToBoolean(value);
		}
		return null;
	}

	public static DateTime? XmlToNullableDateTime(string value)
	{
		if (!string.IsNullOrEmpty(value))
		{
			return XmlConvert.ToDateTimeOffset(value).DateTime;
		}
		return null;
	}

	public static decimal? XmlToNullableDecimal(string value)
	{
		if (!string.IsNullOrEmpty(value))
		{
			return XmlConvert.ToDecimal(value);
		}
		return null;
	}

	public static int? XmlToNullableInt32(string value)
	{
		if (!string.IsNullOrEmpty(value))
		{
			return XmlConvert.ToInt32(value);
		}
		return null;
	}

	public static long? XmlToNullableInt64(string value)
	{
		if (!string.IsNullOrEmpty(value))
		{
			return XmlConvert.ToInt64(value);
		}
		return null;
	}

	public static string XmlToString(string value)
	{
		if (!string.IsNullOrEmpty(value))
		{
			return value;
		}
		return null;
	}
}
