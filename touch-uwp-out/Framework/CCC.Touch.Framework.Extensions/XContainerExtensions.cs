using System;
using System.Collections.Generic;
using System.Linq;
using System.Reflection;
using System.Xml;
using System.Xml.Linq;

namespace CCC.Touch.Framework.Extensions;

public static class XContainerExtensions
{
	public static XContainer GetElement(this XContainer element, string elementName)
	{
		return (from e in element.Elements()
			where e.Name.LocalName == elementName
			select e).SingleOrDefault();
	}

	public static XContainer GetElement(this XContainer element, XNamespace elementName)
	{
		return (from e in element.Elements()
			where e.Name.LocalName == elementName
			select e).SingleOrDefault();
	}

	public static XContainer GetElementByLocalName(this XContainer element, string elementName)
	{
		return (from d in element.Descendants()
			where d.Name.LocalName == elementName
			select d).SingleOrDefault();
	}

	public static XContainer GetElementList(this XContainer element, string elementName)
	{
		return (from d in element.Descendants(elementName)
			select (d)) as XElement;
	}

	public static XContainer GetElementListByLocalName(this XContainer element, string elementName)
	{
		return (from d in element.Elements()
			where d.Name.LocalName == elementName
			select d) as XContainer;
	}

	public static string GetStringValueByLocalName(this XContainer element, string elementName)
	{
		return element?.Descendants().Where((XElement a) => a.Name.LocalName == elementName).SingleOrDefault()?.Value;
	}

	public static string GetStringValue(this XContainer element, string elementName)
	{
		if (element == null)
		{
			return null;
		}
		string result = (from a in element.Descendants()
			where a.Name == elementName
			select a.Value).SingleOrDefault();
		element.RemoveElement(elementName);
		return result;
	}

	public static string GetValueWithNameSpace(this XContainer element, XName elementName)
	{
		if (element == null)
		{
			return null;
		}
		string result = ((element.Element(elementName) == null) ? null : element.Element(elementName).Value);
		element.RemoveElement(elementName.LocalName);
		return result;
	}

	public static string GetValue(this XContainer element, string elementName)
	{
		if (element == null)
		{
			return null;
		}
		string result = ((element.Element(elementName) == null) ? null : element.Element(elementName).Value);
		element.RemoveElement(elementName);
		return result;
	}

	public static short GetShortValue(this XContainer element, string elementName)
	{
		if (element == null)
		{
			return 0;
		}
		string text = (from a in element.Descendants()
			where a.Name.LocalName == elementName
			select a.Value).SingleOrDefault();
		element.RemoveElement(elementName);
		if (text == null)
		{
			return 0;
		}
		short.TryParse(text, out var result);
		return result;
	}

	public static float GetFloatValue(this XContainer element, string elementName)
	{
		if (element == null)
		{
			return 0f;
		}
		string text = (from a in element.Descendants()
			where a.Name.LocalName == elementName
			select a.Value).SingleOrDefault();
		element.RemoveElement(elementName);
		if (text == null)
		{
			return 0f;
		}
		float.TryParse(text, out var result);
		return result;
	}

	public static int GetIntValue(this XContainer element, string elementName)
	{
		if (element == null)
		{
			return 0;
		}
		string text = (from a in element.Descendants()
			where a.Name.LocalName == elementName
			select a.Value).SingleOrDefault();
		element.RemoveElement(elementName);
		if (text == null)
		{
			return 0;
		}
		int.TryParse(text, out var result);
		return result;
	}

	public static int? GetIntOrNullValue(this XContainer element, string elementName)
	{
		if (element == null)
		{
			return null;
		}
		string text = (from a in element.Descendants()
			where a.Name.LocalName == elementName
			select a.Value).SingleOrDefault();
		element.RemoveElement(elementName);
		if (text == null)
		{
			return null;
		}
		return int.Parse(text);
	}

	public static long? GetLongOrNullValue(this XContainer element, string elementName)
	{
		if (element == null)
		{
			return null;
		}
		string text = (from a in element.Descendants()
			where a.Name.LocalName == elementName
			select a.Value).SingleOrDefault();
		element.RemoveElement(elementName);
		if (text == null)
		{
			return null;
		}
		return long.Parse(text);
	}

	public static long GetLongValue(this XContainer element, string elementName)
	{
		if (element == null)
		{
			return 0L;
		}
		string text = (from a in element.Descendants()
			where a.Name.LocalName == elementName
			select a.Value).SingleOrDefault();
		element.RemoveElement(elementName);
		if (text == null)
		{
			return 0L;
		}
		long.TryParse(text, out var result);
		return result;
	}

	public static bool GetBoolValue(this XContainer element, string elementName)
	{
		bool result = false;
		if (element == null)
		{
			return false;
		}
		string text = (from a in element.Descendants()
			where a.Name.LocalName == elementName
			select a.Value).SingleOrDefault();
		element.RemoveElement(elementName);
		if (text != null && text.ToLower() == "true")
		{
			result = true;
		}
		return result;
	}

	public static bool GetBoolFromIntValue(this XContainer element, string elementName)
	{
		bool result = false;
		if (element == null)
		{
			return false;
		}
		string text = (from a in element.Descendants()
			where a.Name.LocalName == elementName
			select a.Value).SingleOrDefault();
		element.RemoveElement(elementName);
		if (text != null && text == "1")
		{
			result = true;
		}
		return result;
	}

	public static bool? GetBoolOrNullValue(this XContainer element, string elementName)
	{
		bool? result = null;
		if (element == null)
		{
			return null;
		}
		string stringValue = element.GetStringValue(elementName);
		element.RemoveElement(elementName);
		if (stringValue != null)
		{
			if (stringValue.ToLower() == "true")
			{
				result = true;
			}
			else if (stringValue.ToLower() == "false")
			{
				result = false;
			}
		}
		return result;
	}

	public static decimal? GetDecimalOrNullValue(this XContainer element, string elementName)
	{
		if (element == null)
		{
			return null;
		}
		string stringValue = element.GetStringValue(elementName);
		element.RemoveElement(elementName);
		if (stringValue == null)
		{
			return null;
		}
		decimal.TryParse(stringValue, out var result);
		return result;
	}

	public static DateTime GetDateTimeValue(this XContainer element, string elementName)
	{
		DateTime result = ((element.Element(elementName) == null) ? DateTime.MinValue : DateTime.Parse(element.Element(elementName).Value));
		element.RemoveElement(elementName);
		return result;
	}

	public static void RemoveElement(this XContainer element, string elementName)
	{
		if (element.Element(elementName) != null)
		{
			element.Element(elementName).Remove();
		}
	}

	public static DateTime? GetDateTimeValue(this XContainer element, string dateElementName, string timeElementName)
	{
		DateTime? result = element.GetDate(dateElementName);
		if (result.HasValue)
		{
			TimeSpan? time = element.GetTime(timeElementName);
			if (time.HasValue)
			{
				result = result.Value.Add(time.Value);
			}
		}
		return result;
	}

	public static DateTime? GetDate(this XContainer element, XName elementName)
	{
		if (element == null)
		{
			return null;
		}
		string text = ((element.Element(elementName) == null) ? null : element.Element(elementName).Value);
		if (string.IsNullOrEmpty(text))
		{
			return null;
		}
		return XmlConvert.ToDateTimeOffset(text).Date;
	}

	public static DateTime GetDateValue(this XContainer element, string elementName)
	{
		DateTime result = DateTime.MinValue;
		string stringValueByLocalName = element.GetStringValueByLocalName(elementName);
		if (!string.IsNullOrEmpty(stringValueByLocalName))
		{
			DateTime.TryParse(stringValueByLocalName, out result);
		}
		return result;
	}

	public static DateTime? GetDate(this XContainer element, string elementName)
	{
		string stringValueByLocalName = element.GetStringValueByLocalName(elementName);
		if (!string.IsNullOrEmpty(stringValueByLocalName))
		{
			return XmlConvert.ToDateTimeOffset(stringValueByLocalName).Date;
		}
		return null;
	}

	public static DateTime? GetDateUtc(this XContainer element, string elementName)
	{
		string stringValue = element.GetStringValue(elementName);
		if (!string.IsNullOrEmpty(stringValue))
		{
			return XmlConvert.ToDateTimeOffset(stringValue).UtcDateTime;
		}
		return null;
	}

	public static DateTime? GetDateLocal(this XContainer element, string elementName)
	{
		string stringValue = element.GetStringValue(elementName);
		if (!string.IsNullOrEmpty(stringValue))
		{
			return XmlConvert.ToDateTimeOffset(stringValue).LocalDateTime;
		}
		return null;
	}

	public static DateTime? GetDateUnspecified(this XContainer element, string elementName)
	{
		string stringValue = element.GetStringValue(elementName);
		if (!string.IsNullOrEmpty(stringValue))
		{
			return XmlConvert.ToDateTimeOffset(stringValue).DateTime;
		}
		return null;
	}

	public static DateTime? GetDateRoundtripKind(this XContainer element, string elementName)
	{
		string stringValue = element.GetStringValue(elementName);
		if (!string.IsNullOrEmpty(stringValue))
		{
			return XmlConvert.ToDateTimeOffset(stringValue).DateTime;
		}
		return null;
	}

	public static TimeSpan? GetTime(this XContainer element, string elementName)
	{
		string stringValueByLocalName = element.GetStringValueByLocalName(elementName);
		if (!string.IsNullOrEmpty(stringValueByLocalName))
		{
			return DateTime.Parse(stringValueByLocalName).TimeOfDay;
		}
		return null;
	}

	public static T ParseAsEnum<T>(this string value)
	{
		if (string.IsNullOrEmpty(value))
		{
			throw new ArgumentNullException("value");
		}
		Type typeFromHandle = typeof(T);
		if (!TypeExtensions.IsEnum(typeFromHandle))
		{
			throw new InvalidOperationException("Invalid enum");
		}
		return (T)Enum.Parse(typeFromHandle, value);
	}

	public static IEnumerable<XElement> AsXElements(this object source)
	{
		foreach (PropertyInfo property in TypeExtensions.GetProperties(source.GetType()))
		{
			object value = property.GetValue(source, null);
			yield return new XElement(property.Name.Replace("_", "-"), value);
		}
	}

	public static XElement RemoveNamespaceFromElement(this XElement xelement)
	{
		if (!xelement.HasElements)
		{
			return new XElement(xelement.Name.LocalName)
			{
				Value = xelement.Value
			};
		}
		return xelement;
	}
}
