using System;
using System.Collections.Generic;
using System.Linq;
using System.Xml;
using System.Xml.Linq;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Framework.Extensions;

public static class XElementExtensions
{
	public static XElement SafeElement(this XContainer container, XName name)
	{
		return container?.Element(name);
	}

	public static IEnumerable<XElement> SafeElements(this XContainer container, XName name)
	{
		return container?.Elements(name);
	}

	public static XAttribute SafeAttribute(this XElement element, XName name)
	{
		return element?.Attribute(name);
	}

	public static IEnumerable<XAttribute> SafeAttributes(this XElement element, XName name)
	{
		return element?.Attributes(name);
	}

	public static string SafeAttributeValue(this XElement element, XName name, string defaultValue = null)
	{
		XAttribute xAttribute = element.SafeAttribute(name);
		if (xAttribute == null)
		{
			return defaultValue;
		}
		return xAttribute.Value;
	}

	public static decimal SafeAttributeValueAsDecimal(this XElement element, XName name, decimal defaultValue = 0m)
	{
		return element.SafeAttribute(name)?.Value.ToDecimal() ?? defaultValue;
	}

	public static T SafeAttributeValueAsEnumById<T>(this XElement element, XName name, T defaultValue = default(T)) where T : struct
	{
		XAttribute xAttribute = element.SafeAttribute(name);
		if (xAttribute == null)
		{
			return defaultValue;
		}
		return xAttribute.Value.ToEnumById<T>();
	}

	public static T SafeAttributeValueAsEnumByName<T>(this XElement element, XName name, T defaultValue = default(T), bool ignoreCase = false) where T : struct
	{
		XAttribute xAttribute = element.SafeAttribute(name);
		if (xAttribute == null)
		{
			return defaultValue;
		}
		return xAttribute.Value.ToEnumByName<T>(ignoreCase);
	}

	public static T SafeAttributeValueAsEnumByXmlEnumSerializationAttribute<T>(this XElement element, XName name, T defaultValue = default(T)) where T : struct
	{
		XAttribute xAttribute = element.SafeAttribute(name);
		if (xAttribute == null)
		{
			return defaultValue;
		}
		return xAttribute.Value.ToEnumByXmlEnumSerializationAttribute<T>();
	}

	public static bool SafeAttributeValueAsBoolean(this XElement element, XName name, bool defaultValue = false)
	{
		return element.SafeAttribute(name)?.Value.ToBoolean() ?? defaultValue;
	}

	public static short SafeAttributeValueAsInt16(this XElement element, XName name, short defaultValue = 0)
	{
		return element.SafeAttribute(name)?.Value.ToInt16() ?? defaultValue;
	}

	public static int SafeAttributeValueAsInt32(this XElement element, XName name, int defaultValue = 0)
	{
		return element.SafeAttribute(name)?.Value.ToInt32() ?? defaultValue;
	}

	public static long SafeAttributeValueAsInt64(this XElement element, XName name, long defaultValue = 0L)
	{
		return element.SafeAttribute(name)?.Value.ToInt64() ?? defaultValue;
	}

	public static ushort SafeAttributeValueAsUInt16(this XElement element, XName name, ushort defaultValue = 0)
	{
		return element.SafeAttribute(name)?.Value.ToUInt16() ?? defaultValue;
	}

	public static uint SafeAttributeValueAsUInt32(this XElement element, XName name, uint defaultValue = 0u)
	{
		return element.SafeAttribute(name)?.Value.ToUInt32() ?? defaultValue;
	}

	public static ulong SafeAttributeValueAsUInt64(this XElement element, XName name, ulong defaultValue = 0uL)
	{
		return element.SafeAttribute(name)?.Value.ToUInt64() ?? defaultValue;
	}

	public static Guid SafeAttributeValueAsGuid(this XElement element, XName name, Guid defaultValue = default(Guid))
	{
		return element.SafeAttribute(name)?.Value.ToGuid() ?? defaultValue;
	}

	public static DateTime SafeAttributeValueAsDateTime(this XElement element, XName name, DateTime defaultValue = default(DateTime))
	{
		XAttribute xAttribute = element.SafeAttribute(name);
		if (xAttribute == null)
		{
			return defaultValue;
		}
		return xAttribute.Value.ToDateTime();
	}

	public static TimeSpan SafeAttributeValueAsTimeSpan(this XElement element, XName name, TimeSpan defaultValue = default(TimeSpan))
	{
		return element.SafeAttribute(name)?.Value.ToTimeSpan() ?? defaultValue;
	}

	public static decimal? OptionalAttributeValueAsDecimal(this XElement element, XName name)
	{
		return element.SafeAttribute(name)?.Value.ToDecimal();
	}

	public static T? OptionalAttributeValueAsEnumById<T>(this XElement element, XName name) where T : struct
	{
		XAttribute xAttribute = element.SafeAttribute(name);
		if (xAttribute == null)
		{
			return null;
		}
		return xAttribute.Value.ToEnumById<T>();
	}

	public static T? OptionalAttributeValueAsEnumByName<T>(this XElement element, XName name, bool ignoreCase = false) where T : struct
	{
		XAttribute xAttribute = element.SafeAttribute(name);
		if (xAttribute == null)
		{
			return null;
		}
		return xAttribute.Value.ToEnumByName<T>(ignoreCase);
	}

	public static T? OptionalAttributeValueAsEnumByXmlEnumSerializationAttribute<T>(this XElement element, XName name) where T : struct
	{
		XAttribute xAttribute = element.SafeAttribute(name);
		if (xAttribute == null)
		{
			return null;
		}
		return xAttribute.Value.ToEnumByXmlEnumSerializationAttribute<T>();
	}

	public static bool? OptionalAttributeValueAsBoolean(this XElement element, XName name)
	{
		return element.SafeAttribute(name)?.Value.ToBoolean();
	}

	public static byte? OptionalAttributeValueAsByte(this XElement element, XName name)
	{
		XAttribute xAttribute = element.SafeAttribute(name);
		if (xAttribute == null)
		{
			return null;
		}
		return (byte)xAttribute.Value.ToInt16();
	}

	public static short? OptionalAttributeValueAsInt16(this XElement element, XName name)
	{
		return element.SafeAttribute(name)?.Value.ToInt16();
	}

	public static int? OptionalAttributeValueAsInt32(this XElement element, XName name)
	{
		return element.SafeAttribute(name)?.Value.ToInt32();
	}

	public static long? OptionalAttributeValueAsInt64(this XElement element, XName name)
	{
		return element.SafeAttribute(name)?.Value.ToInt64();
	}

	public static ushort? OptionalAttributeValueAsUInt16(this XElement element, XName name)
	{
		return element.SafeAttribute(name)?.Value.ToUInt16();
	}

	public static uint? OptionalAttributeValueAsUInt32(this XElement element, XName name)
	{
		return element.SafeAttribute(name)?.Value.ToUInt32();
	}

	public static ulong? OptionalAttributeValueAsUInt64(this XElement element, XName name)
	{
		return element.SafeAttribute(name)?.Value.ToUInt64();
	}

	public static Guid? OptionalAttributeValueAsGuid(this XElement element, XName name)
	{
		return element.SafeAttribute(name)?.Value.ToGuid();
	}

	public static DateTime? OptionalAttributeValueAsDateTime(this XElement element, XName name)
	{
		XAttribute xAttribute = element.SafeAttribute(name);
		if (xAttribute == null)
		{
			return null;
		}
		return xAttribute.Value.ToDateTime();
	}

	public static TimeSpan? OptionalAttributeValueAsTimeSpan(this XElement element, XName name)
	{
		return element.SafeAttribute(name)?.Value.ToTimeSpan();
	}

	public static string OptionalAttributeValue(this XElement element, XName name)
	{
		return element.SafeAttribute(name)?.Value;
	}

	public static decimal? OptionalElementValueAsDecimal(this XElement element, XName name)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null || string.IsNullOrEmpty(xElement.Value))
		{
			return null;
		}
		return xElement.Value.ToDecimal();
	}

	public static T? OptionalElementValueAsEnumById<T>(this XElement element, XName name) where T : struct
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null || string.IsNullOrEmpty(xElement.Value))
		{
			return null;
		}
		return xElement.Value.ToEnumById<T>();
	}

	public static T? OptionalElementValueAsEnumByName<T>(this XElement element, XName name, bool ignoreCase = false) where T : struct
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null || string.IsNullOrEmpty(xElement.Value))
		{
			return null;
		}
		return xElement.Value.ToEnumByName<T>(ignoreCase);
	}

	public static T? OptionalElementValueAsEnumByXmlEnumSerializationAttribute<T>(this XElement element, XName name) where T : struct
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null || string.IsNullOrEmpty(xElement.Value))
		{
			return null;
		}
		return xElement.Value.ToEnumByXmlEnumSerializationAttribute<T>();
	}

	public static bool? OptionalElementValueAsBoolean(this XElement element, XName name)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null || string.IsNullOrEmpty(xElement.Value))
		{
			return null;
		}
		return xElement.Value.ToBoolean();
	}

	public static byte? OptionalElementValueAsByte(this XElement element, XName name)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null || string.IsNullOrEmpty(xElement.Value))
		{
			return null;
		}
		return (byte)xElement.Value.ToInt16();
	}

	public static byte[] OptionalElementAsByteArray(this XElement element, XName name)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null)
		{
			return null;
		}
		return Convert.FromBase64String(xElement.Value);
	}

	public static short? OptionalElementValueAsInt16(this XElement element, XName name)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null || string.IsNullOrEmpty(xElement.Value))
		{
			return null;
		}
		return xElement.Value.ToInt16();
	}

	public static int? OptionalElementValueAsInt32(this XElement element, XName name)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null || string.IsNullOrEmpty(xElement.Value))
		{
			return null;
		}
		return xElement.Value.ToInt32();
	}

	public static long? OptionalElementValueAsInt64(this XElement element, XName name)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null || string.IsNullOrEmpty(xElement.Value))
		{
			return null;
		}
		return xElement.Value.ToInt64();
	}

	public static ushort? OptionalElementValueAsUInt16(this XElement element, XName name)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null || string.IsNullOrEmpty(xElement.Value))
		{
			return null;
		}
		return xElement.Value.ToUInt16();
	}

	public static uint? OptionalElementValueAsUInt32(this XElement element, XName name)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null || string.IsNullOrEmpty(xElement.Value))
		{
			return null;
		}
		return xElement.Value.ToUInt32();
	}

	public static ulong? OptionalElementValueAsUInt64(this XElement element, XName name)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null || string.IsNullOrEmpty(xElement.Value))
		{
			return null;
		}
		return xElement.Value.ToUInt64();
	}

	public static Guid? OptionalElementValueAsGuid(this XElement element, XName name)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null || string.IsNullOrEmpty(xElement.Value))
		{
			return null;
		}
		return xElement.Value.ToGuid();
	}

	public static DateTime? OptionalElementValueAsDateTime(this XElement element, XName name)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null || string.IsNullOrEmpty(xElement.Value))
		{
			return null;
		}
		return xElement.Value.ToDateTime();
	}

	public static DateTime? OptionalElementValueAsDateTime(this XElement element, XName name, Func<string, DateTime?> parseRoutine)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null || string.IsNullOrEmpty(xElement.Value))
		{
			return null;
		}
		xElement.Value = xElement.Value.Replace("2018", "18");
		return xElement.Value.ToDateTime(parseRoutine);
	}

	public static DateTime? OptionalElementValueAsDateTimeUtc(this XElement element, XName name)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null || string.IsNullOrEmpty(xElement.Value))
		{
			return null;
		}
		return xElement.Value.ToDateTimeUtc();
	}

	public static TimeSpan? OptionalElementValueAsTimeSpan(this XElement element, XName name)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null || string.IsNullOrEmpty(xElement.Value))
		{
			return null;
		}
		return xElement.Value.ToTimeSpan();
	}

	public static string OptionalElementValue(this XElement element, XName name)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null || string.IsNullOrEmpty(xElement.Value))
		{
			return null;
		}
		return xElement.Value;
	}

	public static string OptionalElementValueAsText(this XElement element, XName name)
	{
		return element.SafeElement(name)?.Value;
	}

	public static string OptionalElementValueAsXml(this XElement element, XName name)
	{
		return element.SafeElement(name)?.ToString();
	}

	public static int? OptionalElementValueAsEstimatingPrice(this XElement element, XName name)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null || string.IsNullOrEmpty(xElement.Value))
		{
			return null;
		}
		return (int)(xElement.Value.ToDecimal() * 100m);
	}

	public static decimal? OptionalElementValueFromEstimatingPrice(this XElement element, XName name)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null || string.IsNullOrEmpty(xElement.Value))
		{
			return null;
		}
		return (decimal)xElement.Value.ToInt64() / 100.00m;
	}

	public static int? OptionalElementValueAsEstimatingHours(this XElement element, XName name)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null || string.IsNullOrEmpty(xElement.Value))
		{
			return null;
		}
		return (int)(xElement.Value.ToDecimal() * 10m);
	}

	public static decimal? OptionalElementValueFromEstimatingHours(this XElement element, XName name)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null || string.IsNullOrEmpty(xElement.Value))
		{
			return null;
		}
		return (decimal)xElement.Value.ToInt64() / 10.0m;
	}

	public static decimal RequiredAttributeValueAsDecimal(this XElement element, XName name)
	{
		return element.Attribute(name).Value.ToDecimal();
	}

	public static T RequiredAttributeValueAsEnumById<T>(this XElement element, XName name) where T : struct
	{
		return element.Attribute(name).Value.ToEnumById<T>();
	}

	public static T RequiredAttributeValueAsEnumByName<T>(this XElement element, XName name, bool ignoreCase = false) where T : struct
	{
		return element.Attribute(name).Value.ToEnumByName<T>(ignoreCase);
	}

	public static T RequiredAttributeValueAsEnumByXmlEnumSerializationAttribute<T>(this XElement element, XName name) where T : struct
	{
		return element.Attribute(name).Value.ToEnumByXmlEnumSerializationAttribute<T>();
	}

	public static bool RequiredAttributeValueAsBoolean(this XElement element, XName name)
	{
		return element.Attribute(name).Value.ToBoolean();
	}

	public static short RequiredAttributeValueAsInt16(this XElement element, XName name)
	{
		return element.Attribute(name).Value.ToInt16();
	}

	public static int RequiredAttributeValueAsInt32(this XElement element, XName name)
	{
		return element.Attribute(name).Value.ToInt32();
	}

	public static long RequiredAttributeValueAsInt64(this XElement element, XName name)
	{
		return element.Attribute(name).Value.ToInt64();
	}

	public static ushort RequiredAttributeValueAsUInt16(this XElement element, XName name)
	{
		return element.Attribute(name).Value.ToUInt16();
	}

	public static uint RequiredAttributeValueAsUInt32(this XElement element, XName name)
	{
		return element.Attribute(name).Value.ToUInt32();
	}

	public static ulong RequiredAttributeValueAsUInt64(this XElement element, XName name)
	{
		return element.Attribute(name).Value.ToUInt64();
	}

	public static Guid RequiredAttributeValueAsGuid(this XElement element, XName name)
	{
		return element.Attribute(name).Value.ToGuid();
	}

	public static DateTime RequiredAttributeValueAsDateTime(this XElement element, XName name)
	{
		return element.Attribute(name).Value.ToDateTime();
	}

	public static TimeSpan RequiredAttributeValueAsTimeSpan(this XElement element, XName name)
	{
		return element.Attribute(name).Value.ToTimeSpan();
	}

	public static string RequiredAttributeValue(this XElement element, XName name)
	{
		return element.Attribute(name).Value;
	}

	public static T RequiredElementValueAsEnumById<T>(this XElement element, XName name) where T : struct
	{
		return element.Element(name).Value.ToEnumById<T>();
	}

	public static T RequiredElementValueAsEnumByName<T>(this XElement element, XName name, bool ignoreCase = false) where T : struct
	{
		return element.Element(name).Value.ToEnumByName<T>(ignoreCase);
	}

	public static T RequiredElementValueAsEnumByXmlEnumSerializationAttribute<T>(this XElement element, XName name) where T : struct
	{
		return element.Element(name).Value.ToEnumByXmlEnumSerializationAttribute<T>();
	}

	public static bool RequiredElementValueAsBoolean(this XElement element, XName name)
	{
		return element.Element(name).Value.ToBoolean();
	}

	public static byte RequiredElementValueAsByte(this XElement element, XName name)
	{
		return byte.Parse(element.Element(name).Value);
	}

	public static short RequiredElementValueAsInt16(this XElement element, XName name)
	{
		return element.Element(name).Value.ToInt16();
	}

	public static int RequiredElementValueAsInt32(this XElement element)
	{
		return element.Value.ToInt32();
	}

	public static int RequiredElementValueAsInt32(this XElement element, XName name)
	{
		return element.Element(name).Value.ToInt32();
	}

	public static long RequiredElementValueAsInt64(this XElement element, XName name)
	{
		return element.Element(name).Value.ToInt64();
	}

	public static ushort RequiredElementValueAsUInt16(this XElement element, XName name)
	{
		return element.Element(name).Value.ToUInt16();
	}

	public static uint RequiredElementValueAsUInt32(this XElement element, XName name)
	{
		return element.Element(name).Value.ToUInt32();
	}

	public static ulong RequiredElementValueAsUInt64(this XElement element, XName name)
	{
		return element.Element(name).Value.ToUInt64();
	}

	public static decimal RequiredElementValueAsDecimal(this XElement element, XName name)
	{
		return element.Element(name).Value.ToDecimal();
	}

	public static int RequiredElementValueAsEstimatingHours(this XElement element, XName name)
	{
		return (int)(element.Element(name).Value.ToDecimal() * 10m);
	}

	public static int RequiredElementValueAsEstimatingPrice(this XElement element, XName name)
	{
		return (int)(element.Element(name).Value.ToDecimal() * 100m);
	}

	public static int RequiredElementValueAsEstimatingPercent(this XElement element, XName name)
	{
		return (int)(element.Element(name).Value.ToDecimal() * 100m);
	}

	public static Guid RequiredElementValueAsGuid(this XElement element, XName name)
	{
		return element.Element(name).Value.ToGuid();
	}

	public static DateTime RequiredElementValueAsDateTime(this XElement element, XName name)
	{
		return element.Element(name).Value.ToDateTime();
	}

	public static TimeSpan RequiredElementValueAsTimeSpan(this XElement element, XName name)
	{
		return element.Element(name).Value.ToTimeSpan();
	}

	public static string RequiredElementValue(this XElement element, XName name)
	{
		return element.Element(name).Value;
	}

	public static XElement SafeElement(this XElement element, XName name)
	{
		return element?.Element(name);
	}

	public static void SafeElementDelete(this XElement element, XName name)
	{
		(element?.Element(name))?.Remove();
	}

	public static IEnumerable<XElement> SafeElements(this XElement element, XName name)
	{
		return element?.Elements(name);
	}

	public static string SafeElementValue(this XElement element, XName name, string defaultValue = null)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null)
		{
			return defaultValue;
		}
		return xElement.Value;
	}

	public static char SafeElementValueAsChar(this XElement element, XName name, char defaultValue = '\0')
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null)
		{
			return defaultValue;
		}
		Guard.Require<CCCException>(char.TryParse(xElement.Value, out var result), string.Format("Invalid character value [{0}] detected in node [{1}]", new object[2] { xElement.Value, xElement.Name }));
		return result;
	}

	public static T SafeElementValueAsEnumById<T>(this XElement element, XName name, T defaultValue = default(T)) where T : struct
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null)
		{
			return defaultValue;
		}
		return xElement.Value.ToEnumById<T>();
	}

	public static T SafeElementValueAsEnumByName<T>(this XElement element, XName name, T defaultValue = default(T), bool ignoreCase = false) where T : struct
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null)
		{
			return defaultValue;
		}
		return xElement.Value.ToEnumByName<T>(ignoreCase);
	}

	public static T SafeElementValueAsEnumByXmlEnumSerializationAttribute<T>(this XElement element, XName name, T defaultValue = default(T)) where T : struct
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null)
		{
			return defaultValue;
		}
		return xElement.Value.ToEnumByXmlEnumSerializationAttribute<T>();
	}

	public static bool SafeElementValueAsBoolean(this XElement element, XName name, bool defaultValue = false)
	{
		return element.SafeElement(name)?.Value.ToBoolean() ?? defaultValue;
	}

	public static short SafeElementValueAsInt16(this XElement element, XName name, short defaultValue = 0)
	{
		return element.SafeElement(name)?.Value.ToInt16() ?? defaultValue;
	}

	public static int SafeElementValueAsInt32(this XElement element, XName name, int defaultValue = 0)
	{
		return element.SafeElement(name)?.Value.ToInt32() ?? defaultValue;
	}

	public static long SafeElementValueAsInt64(this XElement element, XName name, long defaultValue = 0L)
	{
		return element.SafeElement(name)?.Value.ToInt64() ?? defaultValue;
	}

	public static ushort SafeElementValueAsUInt16(this XElement element, XName name, ushort defaultValue = 0)
	{
		return element.SafeElement(name)?.Value.ToUInt16() ?? defaultValue;
	}

	public static uint SafeElementValueAsUInt32(this XElement element, XName name, uint defaultValue = 0u)
	{
		return element.SafeElement(name)?.Value.ToUInt32() ?? defaultValue;
	}

	public static ulong SafeElementValueAsUInt64(this XElement element, XName name, ulong defaultValue = 0uL)
	{
		return element.SafeElement(name)?.Value.ToUInt64() ?? defaultValue;
	}

	public static decimal SafeElementValueAsDecimal(this XElement element, XName name, decimal defaultValue = 0m)
	{
		return element.SafeElement(name)?.Value.ToDecimal() ?? defaultValue;
	}

	public static int SafeElementValueAsEstimatingHours(this XElement element, XName name, decimal defaultValue = 0m)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null)
		{
			return (int)defaultValue;
		}
		return (int)(xElement.Value.ToDecimal() * 10m);
	}

	public static int SafeElementValueAsEstimatingPrice(this XElement element, XName name, decimal defaultValue = 0m)
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null)
		{
			return (int)defaultValue;
		}
		return (int)(xElement.Value.ToDecimal() * 100m);
	}

	public static Guid SafeElementValueAsGuid(this XElement element, XName name, Guid defaultValue = default(Guid))
	{
		return element.SafeElement(name)?.Value.ToGuid() ?? defaultValue;
	}

	public static DateTime SafeElementValueAsDateTime(this XElement element, XName name, DateTime defaultValue = default(DateTime))
	{
		XElement xElement = element.SafeElement(name);
		if (xElement == null)
		{
			return defaultValue;
		}
		return xElement.Value.ToDateTime();
	}

	public static TimeSpan SafeElementValueAsTimeSpan(this XElement element, XName name, TimeSpan defaultValue = default(TimeSpan))
	{
		return element.SafeElement(name)?.Value.ToTimeSpan() ?? defaultValue;
	}

	public static bool UpsertOptional(this XContainer parent, XName node, string value)
	{
		XElement xElement = parent.Element(node);
		if (string.IsNullOrEmpty(value))
		{
			if (xElement != null)
			{
				xElement.Remove();
				return true;
			}
		}
		else
		{
			if (xElement == null)
			{
				parent.Add(new XElement(node, value));
				return true;
			}
			if (xElement.Value != value)
			{
				xElement.Value = value;
				return true;
			}
		}
		return false;
	}

	public static bool UpsertOptionalEmpty(this XContainer parent, XName node, string value)
	{
		XElement xElement = parent.Element(node);
		if (value == null)
		{
			if (xElement != null)
			{
				xElement.Remove();
				return true;
			}
		}
		else
		{
			if (xElement == null)
			{
				parent.Add(new XElement(node, value));
				return true;
			}
			if (xElement.Value != value)
			{
				xElement.Value = value;
				return true;
			}
		}
		return false;
	}

	public static bool UpsertOptionalOrSelfCloseTag(this XContainer parent, XName node, string value)
	{
		if (value == null)
		{
			return false;
		}
		if (string.IsNullOrEmpty(value))
		{
			XElement xElement = parent.Element(node);
			if (xElement == null)
			{
				xElement = new XElement(node);
				parent.Add(xElement);
				return true;
			}
			return false;
		}
		return parent.UpsertOptional(node, value);
	}

	public static bool UpsertOptionalAsXml(this XContainer parent, string value, XName namespaceAttributeToRemove)
	{
		if (value == null)
		{
			return false;
		}
		XElement xElement = XElement.Parse(value);
		if (namespaceAttributeToRemove != null)
		{
			xElement.Attribute(namespaceAttributeToRemove)?.Remove();
		}
		parent.Add(xElement);
		return true;
	}

	public static XElement UpsertOptionalDateTimeLocalAfterSelf(this XElement previousNode, XName node, DateTimeOffset? dateTime)
	{
		return previousNode.UpsertOptionalAfterSelf(node, dateTime.HasValue ? new DateTimeOffset?(dateTime.Value.ToLocalTime()) : dateTime);
	}

	public static XElement UpsertOptionalDateTimeUtcAfterSelf(this XElement previousNode, XName node, DateTimeOffset? dateTime)
	{
		return previousNode.UpsertOptionalAfterSelf(node, dateTime.HasValue ? new DateTimeOffset?(dateTime.Value.ToUniversalTime()) : dateTime);
	}

	public static XElement UpsertOptionalAfterSelf(this XElement previousNode, XName node, DateTimeOffset? value)
	{
		return previousNode.UpsertOptionalAfterSelf(node, value.HasValue ? XmlConvert.ToString(value.Value) : null);
	}

	public static XElement UpsertOptionalAfterSelf(this XElement previousNode, XName node, string value)
	{
		XElement xElement = previousNode.Parent.Element(node);
		if (string.IsNullOrEmpty(value))
		{
			if (xElement != null)
			{
				xElement.Remove();
				xElement = null;
			}
		}
		else
		{
			if (xElement == null)
			{
				XElement xElement2 = new XElement(node, value);
				previousNode.AddAfterSelf(xElement2);
				return xElement2;
			}
			xElement.Value = value;
		}
		return xElement ?? previousNode;
	}

	public static bool UpsertOptional(this XContainer parent, XName node, byte? value)
	{
		XElement xElement = parent.Element(node);
		if (!value.HasValue)
		{
			if (xElement != null)
			{
				xElement.Remove();
				return true;
			}
		}
		else
		{
			string text = XmlConvert.ToString((short)value.Value);
			if (xElement == null)
			{
				parent.Add(new XElement(node, text));
				return true;
			}
			if (xElement.Value != text)
			{
				xElement.Value = text;
				return true;
			}
		}
		return false;
	}

	public static bool UpsertOptional(this XContainer parent, XName node, short? value)
	{
		XElement xElement = parent.Element(node);
		if (!value.HasValue)
		{
			if (xElement != null)
			{
				xElement.Remove();
				return true;
			}
		}
		else
		{
			string text = XmlConvert.ToString(value.Value);
			if (xElement == null)
			{
				parent.Add(new XElement(node, text));
				return true;
			}
			if (xElement.Value != text)
			{
				xElement.Value = text;
				return true;
			}
		}
		return false;
	}

	public static bool UpsertOptional(this XContainer parent, XName node, int? value)
	{
		XElement xElement = parent.Element(node);
		if (!value.HasValue)
		{
			if (xElement != null)
			{
				xElement.Remove();
				return true;
			}
		}
		else
		{
			string text = XmlConvert.ToString(value.Value);
			if (xElement == null)
			{
				parent.Add(new XElement(node, text));
				return true;
			}
			if (xElement.Value != text)
			{
				xElement.Value = text;
				return true;
			}
		}
		return false;
	}

	public static bool UpsertOptional(this XContainer parent, XName node, bool? value)
	{
		XElement xElement = parent.Element(node);
		if (!value.HasValue)
		{
			if (xElement != null)
			{
				xElement.Remove();
				return true;
			}
		}
		else
		{
			string text = XmlConvert.ToString(value.Value);
			if (xElement == null)
			{
				parent.Add(new XElement(node, text));
				return true;
			}
			if (xElement.Value != text)
			{
				xElement.Value = text;
				return true;
			}
		}
		return false;
	}

	public static bool UpsertOptional(this XContainer parent, XName node, long? value)
	{
		XElement xElement = parent.Element(node);
		if (!value.HasValue)
		{
			if (xElement != null)
			{
				xElement.Remove();
				return true;
			}
		}
		else
		{
			string text = XmlConvert.ToString(value.Value);
			if (xElement == null)
			{
				parent.Add(new XElement(node, text));
				return true;
			}
			if (xElement.Value != text)
			{
				xElement.Value = text;
				return true;
			}
		}
		return false;
	}

	public static bool UpsertOptional(this XContainer parent, XName node, TimeSpan? value)
	{
		XElement xElement = parent.Element(node);
		if (!value.HasValue)
		{
			if (xElement != null)
			{
				xElement.Remove();
				return true;
			}
		}
		else
		{
			string text = value.Value.ToString();
			if (xElement == null)
			{
				parent.Add(new XElement(node, text));
				return true;
			}
			if (xElement.Value != text)
			{
				xElement.Value = text;
				return true;
			}
		}
		return false;
	}

	public static bool UpsertOptional(this XContainer parent, XName node, decimal? value)
	{
		XElement xElement = parent.Element(node);
		if (!value.HasValue)
		{
			if (xElement != null)
			{
				xElement.Remove();
				return true;
			}
		}
		else
		{
			string text = XmlConvert.ToString(value.Value);
			if (xElement == null)
			{
				parent.Add(new XElement(node, text));
				return true;
			}
			if (xElement.Value != text)
			{
				xElement.Value = text;
				return true;
			}
		}
		return false;
	}

	public static void UpsertOptionalFromEnumByName(this XElement element, XName name, Enum value)
	{
		if (value != null)
		{
			element.UpsertOptional(name, value.ToString());
		}
	}

	public static void UpsertOptionalFromXmlEnumSerializationAttribute(this XElement element, XName name, Enum value)
	{
		if (value != null)
		{
			string value2 = value.FromEnumByXmlEnumSerializationAttribute();
			element.UpsertOptional(name, value2);
		}
	}

	public static bool UpsertOptionalDateTimeLocalFractionalSeconds(this XContainer parent, XName node, DateTimeOffset? dateTime)
	{
		return parent.UpsertOptional(node, dateTime.HasValue ? new DateTimeOffset?(dateTime.Value.ToLocalTime()) : ((DateTimeOffset?)null), "yyyy-MM-ddTHH:mm:ss.fffzzz");
	}

	public static bool UpsertOptionalDateTimeLocalNoTimezone24(this XContainer parent, XName node, DateTimeOffset? dateTime)
	{
		return parent.UpsertOptional(node, dateTime.HasValue ? new DateTimeOffset?(dateTime.Value.ToLocalTime()) : ((DateTimeOffset?)null), "yyyy-MM-ddTHH:mm:ss");
	}

	public static bool UpsertOptionalDateTimeUtc24AuditFriendly(this XContainer parent, XName node, DateTimeOffset? dateTime)
	{
		return parent.UpsertOptional(node, dateTime.HasValue ? new DateTimeOffset?(dateTime.Value.ToUniversalTime()) : ((DateTimeOffset?)null), "yyyy-MM-ddTHH:mm:ssZ");
	}

	public static bool UpsertOptionalDateLocal(this XContainer parent, XName node, DateTimeOffset? dateTime)
	{
		return parent.UpsertOptional(node, dateTime.HasValue ? new DateTimeOffset?(dateTime.Value.Date) : ((DateTimeOffset?)null), "yyyy-MM-dd");
	}

	public static bool UpsertOptionalDateUtc(this XContainer parent, XName node, DateTimeOffset? dateTime)
	{
		return parent.UpsertOptional(node, dateTime.HasValue ? new DateTimeOffset?(dateTime.Value.ToUniversalTime().Date) : ((DateTimeOffset?)null), "yyyy-MM-dd");
	}

	public static bool UpsertOptional(this XContainer parent, XName node, DateTimeOffset? value, string format)
	{
		XElement xElement = parent.Element(node);
		if (!value.HasValue)
		{
			if (xElement != null)
			{
				xElement.Remove();
				return true;
			}
		}
		else
		{
			string text = XmlConvert.ToString(value.Value, format);
			if (xElement == null)
			{
				parent.Add(new XElement(node, text));
				return true;
			}
			if (xElement.Value != text)
			{
				xElement.Value = text;
				return true;
			}
		}
		return false;
	}

	public static bool UpsertOptionalCData(this XContainer parent, XName node, string value)
	{
		XElement xElement = parent.Element(node);
		if (string.IsNullOrEmpty(value))
		{
			if (xElement != null)
			{
				xElement.Remove();
				return true;
			}
			return false;
		}
		if (xElement == null)
		{
			parent.Add(new XElement(node, new XCData(value)));
			return true;
		}
		xElement.AddAfterSelf(new XElement(node, new XCData(value)));
		xElement.Remove();
		return true;
	}

	public static XElement UpsertRequired(this XContainer parent, XName node)
	{
		XElement xElement = parent.Element(node);
		if (xElement == null)
		{
			xElement = new XElement(node);
			parent.Add(xElement);
		}
		return xElement;
	}

	public static bool UpsertRequired(this XContainer parent, XName node, XContainer sourceParent)
	{
		return parent.UpsertRequired(node, (string)sourceParent.SafeElement(node));
	}

	public static bool UpsertRequired(this XContainer parent, XName node, char value)
	{
		return parent.UpsertRequired(node, $"{value}");
	}

	public static bool UpsertRequired(this XContainer parent, XName node, string value)
	{
		Guard.RequireIsNotNull(value, "value");
		XElement xElement = parent.Element(node);
		if (xElement == null)
		{
			parent.Add(new XElement(node, value));
			return true;
		}
		if (xElement.Value != value)
		{
			xElement.Value = value;
			return true;
		}
		return false;
	}

	public static bool UpsertRequiredOrSelfCloseTag(this XContainer parent, XName node, string value = null, bool selfCloseEmptyString = true)
	{
		if (value == null || (string.IsNullOrEmpty(value) & selfCloseEmptyString))
		{
			parent.UpsertRequired(node);
			return true;
		}
		return parent.UpsertRequired(node, value);
	}

	public static bool UpsertRequired(this XElement parent, XAttribute attribute)
	{
		XAttribute xAttribute = parent.Attribute(attribute.Name);
		if (xAttribute == null)
		{
			parent.Add(attribute);
			return true;
		}
		xAttribute.SetValue(attribute.Value);
		return true;
	}

	public static bool UpsertRequired(this XElement parent, XName node, XAttribute attribute)
	{
		XElement xElement = parent.Element(node);
		if (xElement == null)
		{
			xElement = new XElement(node);
			parent.Add(xElement);
		}
		return xElement.UpsertRequired(attribute);
	}

	public static bool UpsertRequired(this XContainer parent, XName node, Enum value)
	{
		XElement xElement = parent.Element(node);
		if (xElement == null)
		{
			parent.Add(new XElement(node, value.ToString()));
			return true;
		}
		if (xElement.Value != value.ToString())
		{
			xElement.Value = value.ToString();
			return true;
		}
		return false;
	}

	public static bool UpsertRequiredFromXmlEnumSerializationAttribute(this XContainer parent, XName node, Enum value)
	{
		XElement xElement = parent.Element(node);
		string text = value.FromEnumByXmlEnumSerializationAttribute();
		if (xElement == null)
		{
			parent.Add(new XElement(node, text));
			return true;
		}
		if (xElement.Value != text)
		{
			xElement.Value = text;
			return true;
		}
		return false;
	}

	public static bool UpsertRequired(this XContainer parent, XName node, bool value)
	{
		XElement xElement = parent.Element(node);
		string text = XmlConvert.ToString(value);
		if (xElement == null)
		{
			parent.Add(new XElement(node, text));
			return true;
		}
		if (xElement.Value != text)
		{
			xElement.Value = text;
			return true;
		}
		return false;
	}

	public static bool UpsertRequired(this XContainer parent, XName node, byte value)
	{
		XElement xElement = parent.Element(node);
		string text = XmlConvert.ToString((short)value);
		if (xElement == null)
		{
			parent.Add(new XElement(node, text));
			return true;
		}
		if (xElement.Value != text)
		{
			xElement.Value = text;
			return true;
		}
		return false;
	}

	public static bool UpsertRequired(this XContainer parent, XName node, short value)
	{
		XElement xElement = parent.Element(node);
		string text = XmlConvert.ToString(value);
		if (xElement == null)
		{
			parent.Add(new XElement(node, text));
			return true;
		}
		if (xElement.Value != text)
		{
			xElement.Value = text;
			return true;
		}
		return false;
	}

	public static bool UpsertRequired(this XContainer parent, XName node, int value, string format = null)
	{
		XElement xElement = parent.Element(node);
		string text = ((format == null) ? XmlConvert.ToString(value) : string.Format(format, new object[1] { value }));
		if (xElement == null)
		{
			parent.Add(new XElement(node, text));
			return true;
		}
		if (xElement.Value != text)
		{
			xElement.Value = text;
			return true;
		}
		return false;
	}

	public static bool UpsertRequiredAsEstimatingPrice(this XContainer parent, XName node, decimal value, bool formatted = true)
	{
		int num = (int)(value * 100.00m);
		if (formatted)
		{
			return parent.UpsertRequired(node, $"{num:0.00}");
		}
		return parent.UpsertRequired(node, num);
	}

	public static bool UpsertRequiredFromEstimatingPrice(this XContainer parent, XName node, int value, bool formatted = true)
	{
		decimal num = (decimal)value * 1.00m / 100.00m;
		if (formatted)
		{
			return parent.UpsertRequired(node, $"{num:0.00}");
		}
		return parent.UpsertRequired(node, num);
	}

	public static bool UpsertRequiredAsEstimatingHours(this XContainer parent, XName node, decimal value, bool formatted = true)
	{
		int num = (int)(value * 10.0m);
		if (formatted)
		{
			return parent.UpsertRequired(node, $"{num:0.0}");
		}
		return parent.UpsertRequired(node, num);
	}

	public static bool UpsertRequiredFromEstimatingHours(this XContainer parent, XName node, int value, bool formatted = true)
	{
		decimal num = (decimal)value * 1.0m / 10.0m;
		if (formatted)
		{
			return parent.UpsertRequired(node, $"{num:0.0}");
		}
		return parent.UpsertRequired(node, num);
	}

	public static bool UpsertRequired(this XContainer parent, XName node, decimal value, string format = null)
	{
		XElement xElement = parent.Element(node);
		string text = ((format == null) ? XmlConvert.ToString(value) : string.Format(format, new object[1] { value }));
		if (xElement == null)
		{
			parent.Add(new XElement(node, text));
			return true;
		}
		if (xElement.Value != text)
		{
			xElement.Value = text;
			return true;
		}
		return false;
	}

	public static bool UpsertRequired(this XContainer parent, XName node, decimal? value, DecimalFormat decimalFormat)
	{
		string format;
		switch (decimalFormat)
		{
		case DecimalFormat.RemoveTrailingZeros:
			format = ((!value.HasValue || value == (decimal?)0m) ? "{0:0}" : "{0:0.####################}");
			break;
		case DecimalFormat.RemoveTrailingZerosIfChanged:
			if (value.HasValue)
			{
				decimal? num2 = (parent as XElement).OptionalElementValueAsDecimal(node);
				if (num2.HasValue && value == num2)
				{
					return false;
				}
			}
			format = "{0:0.####################}";
			break;
		case DecimalFormat.FixedOneDecimal:
			format = "{0:0.0}";
			break;
		case DecimalFormat.FixedTwoDecimals:
			format = "{0:0.00}";
			break;
		case DecimalFormat.FixedTwoDecimalsIfChanged:
			if (value.HasValue)
			{
				decimal? num = (parent as XElement).OptionalElementValueAsDecimal(node);
				if (num.HasValue && value == num)
				{
					return false;
				}
			}
			format = "{0:0.00}";
			break;
		case DecimalFormat.ZeroFixedOneDecimalElseRemoveTrailingZeros:
			format = ((!value.HasValue || value == (decimal?)0m) ? "{0:0.0}" : "{0:0.####################}");
			break;
		case DecimalFormat.ZeroFixedOneDecimalElseUseAsIs:
			format = ((!value.HasValue || value == (decimal?)0m) ? "{0:0.0}" : null);
			break;
		case DecimalFormat.ZeroFixedOneDecimalElseFixedTwoDecimals:
			format = ((!value.HasValue || value == (decimal?)0m) ? "{0:0.0}" : "{0:0.00}");
			break;
		case DecimalFormat.ZeroFixedTwoDecimalElseUseAsIs:
			format = ((!value.HasValue || value == (decimal?)0m) ? "{0:0.00}" : null);
			break;
		case DecimalFormat.FixedFourDecimals:
			format = "{0:0.0000}";
			break;
		case DecimalFormat.CommaNoDecimals:
			format = "{0:###,##0}";
			break;
		default:
			format = null;
			break;
		}
		return parent.UpsertRequired(node, value ?? 0m, format);
	}

	public static bool UpsertRequiredValue(this XElement child, decimal value, string format = null)
	{
		Guard.RequireIsNotNull(child, "element");
		string text = ((format == null) ? XmlConvert.ToString(value) : string.Format(format, new object[1] { value }));
		if (child.Value != text)
		{
			child.Value = text;
			return true;
		}
		return false;
	}

	public static bool UpsertRequiredDateTimeLocalNoTimezone(this XContainer parent, XName node, DateTimeOffset dateTime)
	{
		return parent.UpsertRequired(node, dateTime.ToLocalTime(), "yyyy-MM-ddTHH:mm:ss");
	}

	public static bool UpsertRequiredDateTimeUtc(this XContainer parent, XName node, DateTimeOffset dateTime)
	{
		return parent.UpsertRequired(node, dateTime.ToUniversalTime(), "yyyy-MM-ddTHH:mm:ssZ");
	}

	public static bool UpsertRequiredDateLocal(this XContainer parent, XName node, DateTimeOffset dateTime)
	{
		return parent.UpsertRequired(node, dateTime.ToLocalTime(), "yyyy-MM-dd");
	}

	public static bool UpsertRequiredDateYearMonthLocal(this XContainer parent, XName node, DateTimeOffset dateTime)
	{
		return parent.UpsertRequired(node, dateTime.ToLocalTime(), "yyyy-MM");
	}

	public static bool UpsertRequiredDateUtc(this XContainer parent, XName node, DateTimeOffset dateTime)
	{
		return parent.UpsertRequired(node, dateTime.ToUniversalTime(), "yyyy-MM-dd");
	}

	public static bool UpsertRequired(this XContainer parent, XName node, DateTimeOffset value, string format)
	{
		string text = XmlConvert.ToString(value, format);
		XElement xElement = parent.Element(node);
		if (xElement == null)
		{
			parent.Add(new XElement(node, text));
			return true;
		}
		if (xElement.Value != text)
		{
			xElement.Value = text;
			return true;
		}
		return false;
	}

	public static bool UpsertRequiredAttribute(this XElement element, XName name, bool value)
	{
		string value2 = XmlConvert.ToString(value);
		return element.UpsertRequiredAttribute(name, value2);
	}

	public static bool UpsertRequiredAttribute(this XElement element, XName name, string value)
	{
		XAttribute xAttribute = element.Attributes().FirstOrDefault((XAttribute x) => x.Name == name);
		if (xAttribute != null)
		{
			if (xAttribute.Value == value)
			{
				return false;
			}
			xAttribute.Value = value;
		}
		else
		{
			xAttribute = new XAttribute(name, value);
			element.Add(xAttribute);
		}
		return true;
	}

	public static bool UpsertRequiredAttribute(this XElement parent, XName node, XName name, bool value)
	{
		string value2 = XmlConvert.ToString(value);
		return parent.UpsertRequiredAttribute(node, name, value2);
	}

	public static bool UpsertRequiredAttribute(this XContainer parent, XName node, XName name, string value)
	{
		XElement xElement = parent.Element(node);
		if (xElement == null)
		{
			xElement = new XElement(node);
			parent.Add(xElement);
		}
		XAttribute xAttribute = xElement.Attributes().FirstOrDefault((XAttribute x) => x.Name == name);
		if (xAttribute != null)
		{
			if (xAttribute.Value == value)
			{
				return false;
			}
			xAttribute.Value = value;
		}
		else
		{
			xAttribute = new XAttribute(name, value);
			xElement.Add(xAttribute);
		}
		return true;
	}

	public static XElement ElementOrCreate(this XElement element, XName name)
	{
		XElement xElement = element.Element(name);
		if (xElement == null)
		{
			xElement = new XElement(name);
			element.Add(xElement);
		}
		return xElement;
	}

	public static XElement UpsertOrExisting(this XElement parent, XElement existing, XName node)
	{
		if (existing != null)
		{
			return existing;
		}
		return parent.ElementOrCreate(node);
	}

	public static void WriteOptionalElementFromXmlEnumSerializationAttribute(this XElement element, XName name, Enum value)
	{
		if (value != null)
		{
			string value2 = value.FromEnumByXmlEnumSerializationAttribute();
			element.ElementOrCreate(name).SetValue(value2);
		}
	}

	public static void WriteRequiredElement(this XElement element, XName name, string value)
	{
		element.ElementOrCreate(name).SetValue(value);
	}

	public static void WriteRequiredElement(this XElement element, XName name, Enum value)
	{
		element.ElementOrCreate(name).SetValue(value.ToString());
	}

	public static void WriteRequiredElementFromXmlEnumSerializationAttribute(this XElement element, XName name, Enum value)
	{
		string value2 = value.FromEnumByXmlEnumSerializationAttribute();
		element.ElementOrCreate(name).SetValue(value2);
	}

	public static void WriteRequiredElement(this XElement element, XName name, DateTime value)
	{
		element.ElementOrCreate(name).SetValue(XmlConvert.ToString((DateTimeOffset)value));
	}

	public static void WriteRequiredElement(this XElement element, XName name, DateTime value, string format)
	{
		element.ElementOrCreate(name).SetValue(XmlConvert.ToString((DateTimeOffset)value, format));
	}

	public static void WriteRequiredElement(this XElement element, XName name, TimeSpan value)
	{
		element.ElementOrCreate(name).SetValue(XmlConvert.ToString(value));
	}

	public static void WriteRequiredElement(this XElement element, XName name, Guid value)
	{
		element.WriteRequiredElement(name, value, assertOnEmpty: false);
	}

	public static void WriteRequiredElement(this XElement element, XName name, Guid value, bool assertOnEmpty)
	{
		if (assertOnEmpty && value == Guid.Empty)
		{
			throw new CCCException($"Required GUID element, {name}, cannot be Empty");
		}
		element.ElementOrCreate(name).SetValue(XmlConvert.ToString(value));
	}

	public static void WriteRequiredElement(this XElement element, XName name, short value)
	{
		element.ElementOrCreate(name).SetValue(XmlConvert.ToString(value));
	}

	public static void WriteRequiredElement(this XElement element, XName name, ushort value)
	{
		element.ElementOrCreate(name).SetValue(XmlConvert.ToString((int)value));
	}

	public static void WriteRequiredElement(this XElement element, XName name, int value)
	{
		element.ElementOrCreate(name).SetValue(XmlConvert.ToString(value));
	}

	public static void WriteRequiredElement(this XElement element, XName name, uint value)
	{
		element.ElementOrCreate(name).SetValue(XmlConvert.ToString(value));
	}

	public static void WriteRequiredElement(this XElement element, XName name, long value)
	{
		element.ElementOrCreate(name).SetValue(XmlConvert.ToString(value));
	}

	public static void WriteRequiredElement(this XElement element, XName name, ulong value)
	{
		element.ElementOrCreate(name).SetValue(XmlConvert.ToString(value));
	}

	public static void WriteRequiredElement(this XElement element, XName name, decimal value)
	{
		element.ElementOrCreate(name).SetValue(XmlConvert.ToString(value));
	}

	public static void WriteRequiredElement(this XElement element, XName name, bool value)
	{
		element.ElementOrCreate(name).SetValue(XmlConvert.ToString(value));
	}

	public static void WriteRequiredElement(this XElement element, XName name, byte value)
	{
		element.ElementOrCreate(name).SetValue(XmlConvert.ToString((short)value));
	}

	public static void WriteRequiredElement(this XElement element, XName name, char value)
	{
		element.ElementOrCreate(name).SetValue(XmlConvert.ToString(value));
	}

	public static void WriteRequiredElement(this XElement element, XName name, byte[] value)
	{
		if (value == null)
		{
			element.ElementOrCreate(name).SetValue(string.Empty);
		}
		else
		{
			element.ElementOrCreate(name).SetValue(Convert.ToBase64String(value));
		}
	}

	public static void WriteRequiredElementAsCData(this XElement element, XName name, string value)
	{
		element.ElementOrCreate(name).Add(new XCData(value));
	}

	public static void FixNamespace(this XElement element, XNamespace ns)
	{
		if (!string.IsNullOrEmpty(element.GetDefaultNamespace().ToString()))
		{
			return;
		}
		foreach (XElement item in element.DescendantsAndSelf())
		{
			item.Name = ns.GetName(item.Name.LocalName);
			List<XAttribute> list = item.Attributes().ToList();
			item.Attributes().Remove();
			foreach (XAttribute item2 in list)
			{
				item.Add(new XAttribute(ns.GetName(item2.Name.LocalName), item2.Value));
			}
		}
		element.Add(new XAttribute(XNamespace.Xmlns + "ns", ns.ToString()));
	}
}
