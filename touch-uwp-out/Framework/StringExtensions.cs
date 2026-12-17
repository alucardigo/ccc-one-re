using System;
using System.Linq;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;
using CCC.Touch.Framework.Serialization;
using CCC.Touch.Framework.Xml;
using Newtonsoft.Json;

public static class StringExtensions
{
	public static T FromJson<T>(this string json)
	{
		return CCC.Touch.Framework.Serialization.JsonSerializer.Deserialize<T>(json, new JsonConverter[0]);
	}

	public static string SafeSubstring(this string value, int startIndex, int length)
	{
		if (string.IsNullOrEmpty(value))
		{
			return value;
		}
		startIndex = Math.Min(startIndex, value.Length);
		length = Math.Min(length, value.Length - startIndex);
		if (length != 0)
		{
			return value.Substring(startIndex, length);
		}
		return string.Empty;
	}

	public static string SafeTruncate(this string value, int numberOfCharacters)
	{
		return value.SafeLeft(numberOfCharacters);
	}

	public static string SafeTrim(this string value)
	{
		if (string.IsNullOrEmpty(value))
		{
			return value;
		}
		return value.Trim();
	}

	public static bool SafeContains(this string value, string data)
	{
		if (string.IsNullOrEmpty(value))
		{
			return false;
		}
		return value.Contains(data);
	}

	public static string SafeLeft(this string value, int numberOfCharacters)
	{
		if (string.IsNullOrEmpty(value))
		{
			return value;
		}
		if (value.Length <= numberOfCharacters)
		{
			return value;
		}
		return value.Substring(0, numberOfCharacters);
	}

	public static string SafeRight(this string value, int numberOfCharacters)
	{
		if (string.IsNullOrEmpty(value))
		{
			return value;
		}
		if (value.Length <= numberOfCharacters)
		{
			return value;
		}
		return value.Substring(value.Length - numberOfCharacters, numberOfCharacters);
	}

	public static string SafeReplace(this string value, string oldString, string newString)
	{
		if (string.IsNullOrEmpty(value))
		{
			return value;
		}
		return value.Replace(oldString, newString);
	}

	public static int SafeIndexOf(this string value, string searchString, StringComparison stringComparison = StringComparison.CurrentCulture)
	{
		return (value ?? string.Empty).IndexOf(searchString, stringComparison);
	}

	public static bool IsNullOrEmpty(this string value)
	{
		return string.IsNullOrEmpty(value);
	}

	public static bool IsNullOrWhiteSpace(this string value)
	{
		return string.IsNullOrWhiteSpace(value);
	}

	public static X ToEnumById<X>(this string value) where X : struct
	{
		if (long.TryParse(value, out var result))
		{
			X val = (X)Enum.ToObject(typeof(X), (object)result);
			foreach (object value2 in Enum.GetValues(typeof(X)))
			{
				if (EqualityHelper.IsEqual(val, value2))
				{
					return (X)Enum.Parse(typeof(X), value, ignoreCase: true);
				}
			}
		}
		throw new CCCException($"Unknown enum value '{value}'");
	}

	public static T ToEnumByName<T>(this string value, bool ignoreCase = false) where T : struct
	{
		return (T)Enum.Parse(typeof(T), value, ignoreCase);
	}

	public static T ToEnumByXmlEnumSerializationAttribute<T>(this string xmlValue)
	{
		Type typeFromHandle = typeof(T);
		string cachedValue = XmlEnumSerializationAttribute.GetCachedValue(typeFromHandle, xmlValue);
		return (T)Enum.Parse(typeFromHandle, cachedValue, ignoreCase: true);
	}

	public static string Coalesce(this string str, params string[] values)
	{
		return str.Coalesce(whitespaceEqualsEmpty: false, values);
	}

	public static string Coalesce(this string str, bool whitespaceEqualsEmpty, params string[] values)
	{
		return new string[1] { str }.Concat(values).FirstOrDefault((string s) => (!whitespaceEqualsEmpty) ? (!string.IsNullOrEmpty(s)) : (!string.IsNullOrWhiteSpace(s)));
	}

	public static string FromEnumByXmlEnumSerializationAttribute<T>(this T enumValue)
	{
		Enum obj = enumValue as Enum;
		Guard.RequireIsNotNull(obj, "enumCast");
		XmlEnumSerializationAttribute attribute = obj.GetAttribute<XmlEnumSerializationAttribute>();
		if (attribute == null)
		{
			throw new CCCException(string.Format("Unable to find XmlEnumAttribute on enum type {0} value {1}.  All {0} enums must be attributed with XmlEnumAttribute in order to use this function.", new object[2]
			{
				typeof(T),
				enumValue
			}));
		}
		return attribute.XmlValue;
	}

	public static string ToText(this string value)
	{
		return value ?? string.Empty;
	}

	public static bool ToBoolean(this string value)
	{
		return bool.Parse(value);
	}

	public static byte ToByte(this string value)
	{
		return byte.Parse(value);
	}

	public static short ToInt16(this string value)
	{
		return short.Parse(value);
	}

	public static int ToInt32(this string value)
	{
		return int.Parse(value);
	}

	public static long ToInt64(this string value)
	{
		return long.Parse(value);
	}

	public static ushort ToUInt16(this string value)
	{
		return ushort.Parse(value);
	}

	public static uint ToUInt32(this string value)
	{
		return uint.Parse(value);
	}

	public static ulong ToUInt64(this string value)
	{
		return ulong.Parse(value);
	}

	public static decimal ToDecimal(this string value)
	{
		return decimal.Parse(value);
	}

	public static Guid ToGuid(this string value)
	{
		return Guid.Parse(value);
	}

	public static DateTime ToDateTime(this string value, Func<string, DateTime?> parseRoutine = null)
	{
		DateTime result = DateTime.Now;
		if (DateTime.TryParse(value, out result))
		{
			return result;
		}
		DateTime? dateTime = null;
		if (parseRoutine != null)
		{
			dateTime = parseRoutine(value);
			if (dateTime.HasValue)
			{
				return dateTime.Value;
			}
		}
		throw new CCCException($"Error parsing value [{value}] to DateTime");
	}

	public static DateTime ToDateTimeUtc(this string value)
	{
		return DateTime.Parse(value).ToUniversalTime();
	}

	public static TimeSpan ToTimeSpan(this string value)
	{
		return TimeSpan.Parse(value);
	}

	public static bool In(this string currentString, bool ignoreCase, params string[] inputStrings)
	{
		foreach (string text in inputStrings)
		{
			if (string.Equals(currentString.Trim(), text.Trim(), ignoreCase ? StringComparison.CurrentCultureIgnoreCase : StringComparison.CurrentCulture))
			{
				return true;
			}
		}
		return false;
	}
}
