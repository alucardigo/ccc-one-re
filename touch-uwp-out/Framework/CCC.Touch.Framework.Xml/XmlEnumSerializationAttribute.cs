using System;
using System.Collections.Concurrent;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.Framework.Xml;

[AttributeUsage(AttributeTargets.Field)]
public class XmlEnumSerializationAttribute : Attribute
{
	public static ConcurrentDictionary<string, string> _enumXmlAttributeDictionary = new ConcurrentDictionary<string, string>();

	public string XmlValue { get; set; }

	public XmlEnumSerializationAttribute(string xmlValue)
	{
		XmlValue = xmlValue;
	}

	public static string GetCachedValue(Type type, string xmlValue)
	{
		string key = type.FullName + xmlValue;
		if (_enumXmlAttributeDictionary.TryGetValue(key, out var value))
		{
			return value;
		}
		foreach (object enumValue in Enum.GetValues(type))
		{
			XmlEnumSerializationAttribute attribute = ((Enum)enumValue).GetAttribute<XmlEnumSerializationAttribute>();
			if (attribute == null)
			{
				throw new CCCException(string.Format("Unable to find XmlEnumAttribute on enum type {0} value {1}.  All {0} enums must be attributed with XmlEnumAttribute in order to use this function.", new object[2] { type.FullName, xmlValue }));
			}
			string key2 = type.FullName + attribute.XmlValue;
			_enumXmlAttributeDictionary.AddOrUpdate(key2, enumValue.ToString(), (string x, string y) => enumValue.ToString());
		}
		Guard.Require(_enumXmlAttributeDictionary.TryGetValue(key, out value), string.Format("Unable to find XmlEnumAttribute value {0} on enum type {1}.  All values in enum {1} must be attributed with XmlEnumAttribute in order to use this function.", new object[2] { xmlValue, type.FullName }));
		return value;
	}
}
