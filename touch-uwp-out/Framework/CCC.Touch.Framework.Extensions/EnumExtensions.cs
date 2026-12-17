using System;
using System.Collections.Concurrent;
using System.Collections.Generic;
using System.ComponentModel.DataAnnotations;
using System.Linq;
using System.Reflection;
using System.Runtime.Serialization;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.Framework.Extensions;

public static class EnumExtensions
{
	private static readonly ConcurrentDictionary<string, List<Attribute>> _typeAttributes = new ConcurrentDictionary<string, List<Attribute>>();

	public static T GetAttribute<T>(this Enum enumValue) where T : Attribute
	{
		Type attributeType = typeof(T);
		string key = string.Format("{0}~{1}", new object[2]
		{
			enumValue.GetType().FullName,
			enumValue
		});
		if (_typeAttributes.TryGetValue(key, out var value))
		{
			return (T)value.FirstOrDefault((Attribute x) => (object)attributeType == x.GetType());
		}
		value = enumValue.GetType().GetTypeInfo().GetDeclaredField(enumValue.ToString())
			.GetCustomAttributes()
			.ToList();
		_typeAttributes.TryAdd(key, value);
		return (T)value.FirstOrDefault((Attribute x) => (object)attributeType == x.GetType());
	}

	public static string GetXmlSerializationAttributeValue(this Enum e, bool throwWhenNotExists = true)
	{
		XmlEnumSerializationAttribute attribute = e.GetAttribute<XmlEnumSerializationAttribute>();
		if ((attribute == null) & throwWhenNotExists)
		{
			throw new CCCException($"Unable to find XmlEnumAttribute on enum type {e} .");
		}
		if (attribute != null)
		{
			return attribute.XmlValue;
		}
		return string.Empty;
	}

	public static string GetDisplayDescription(this Enum e)
	{
		DisplayAttribute attribute = e.GetAttribute<DisplayAttribute>();
		if (attribute != null)
		{
			return attribute.Description;
		}
		return string.Empty;
	}

	public static string GetDisplayGroupName(this Enum e)
	{
		DisplayAttribute attribute = e.GetAttribute<DisplayAttribute>();
		if (attribute != null)
		{
			return attribute.GroupName;
		}
		return string.Empty;
	}

	public static string GetDisplayName(this Enum e)
	{
		DisplayAttribute attribute = e.GetAttribute<DisplayAttribute>();
		if (attribute != null)
		{
			return attribute.Name;
		}
		return string.Empty;
	}

	public static int GetDisplayOrder(this Enum e)
	{
		return e.GetAttribute<DisplayAttribute>()?.Order ?? 0;
	}

	public static string GetEnumMemberValue(this Enum e)
	{
		EnumMemberAttribute attribute = e.GetAttribute<EnumMemberAttribute>();
		if (attribute != null)
		{
			return attribute.Value;
		}
		return string.Empty;
	}

	public static string GetShortName(this Enum e)
	{
		DisplayAttribute attribute = e.GetAttribute<DisplayAttribute>();
		if (attribute != null)
		{
			return attribute.ShortName;
		}
		return string.Empty;
	}

	public static string GetGroupName(this Enum e)
	{
		DisplayAttribute attribute = e.GetAttribute<DisplayAttribute>();
		if (attribute != null)
		{
			return attribute.GroupName;
		}
		return string.Empty;
	}
}
