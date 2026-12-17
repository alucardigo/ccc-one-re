using System;
using System.Collections.Generic;
using System.Linq;
using System.Reflection;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.Framework.Data;

public static class FixedLengthTextParser
{
	public enum LineGroupType
	{
		NewLine,
		FixedLength
	}

	private class PropertyFixedLengthField
	{
		public PropertyInfo Property { get; private set; }

		public short Order { get; private set; }

		public short Length { get; private set; }

		public PropertyFixedLengthField(FixedLengthFieldAttribute attribute, PropertyInfo property)
		{
			Guard.RequireIsNotNull(property, "property");
			Property = property;
			Order = attribute.Order;
			Length = attribute.Length;
		}
	}

	public static List<T> Parse<T>(string data, LineGroupType lineGroupType = LineGroupType.FixedLength)
	{
		List<PropertyFixedLengthField> list = new List<PropertyFixedLengthField>();
		PropertyInfo[] array = TypeExtensions.GetProperties(typeof(T)).ToArray();
		foreach (PropertyInfo propertyInfo in array)
		{
			FixedLengthFieldAttribute fixedLengthFieldAttribute = (FixedLengthFieldAttribute)propertyInfo.GetCustomAttribute(typeof(FixedLengthFieldAttribute), inherit: true);
			if (fixedLengthFieldAttribute != null)
			{
				list.Add(new PropertyFixedLengthField(fixedLengthFieldAttribute, propertyInfo));
			}
		}
		if (list.Count == 0)
		{
			throw new CCCException($"No FixedLength properties found on [{typeof(T).FullName}]");
		}
		string[] array2;
		switch (lineGroupType)
		{
		case LineGroupType.FixedLength:
		{
			int num = 0;
			int num2 = list.Sum((PropertyFixedLengthField x) => x.Length);
			List<string> list2 = new List<string>();
			for (; num < data.Length; num += num2)
			{
				list2.Add(data.Substring(num, num2));
			}
			array2 = list2.ToArray();
			break;
		}
		case LineGroupType.NewLine:
			array2 = data.Split(new string[1] { Environment.NewLine }, StringSplitOptions.None);
			break;
		default:
			throw new CCCEnumSwitchException(lineGroupType);
		}
		List<T> list3 = new List<T>();
		list = list.OrderBy((PropertyFixedLengthField x) => x.Order).ToList();
		for (int num3 = 0; num3 < array2.Length; num3++)
		{
			int num4 = 0;
			string text = array2[num3];
			object obj = typeof(T).GetDefaultConstructor().Invoke(new object[0]);
			list3.Add((T)obj);
			for (int num5 = 0; num5 < list.Count; num5++)
			{
				PropertyFixedLengthField propertyFixedLengthField = list[num5];
				if (propertyFixedLengthField.Order != num5)
				{
					throw new CCCException($"Fixed length field [{propertyFixedLengthField.Property.Name}] out of order on line [{num3 + 1}].  Index = [{propertyFixedLengthField.Order}], Expected Index [{num5}]");
				}
				if (num4 + propertyFixedLengthField.Length > text.Length)
				{
					throw new CCCException($"Invalid data detected on line [{num3 + 1}] while reading property [{propertyFixedLengthField.Property.Name}].  Length of [{num4 + propertyFixedLengthField.Length}] exceeds data length of [{text.Length}]");
				}
				string value = text.Substring(num4, propertyFixedLengthField.Length);
				object value2;
				try
				{
					value2 = Convert.ChangeType(value, propertyFixedLengthField.Property.PropertyType);
				}
				catch (Exception innerException)
				{
					throw new CCCException(string.Format("Could not convert data on line [{0}] into property [{1}] of type [{2}]", new object[3]
					{
						num3 + 1,
						propertyFixedLengthField.Property.Name,
						propertyFixedLengthField.Property.PropertyType.FullName
					}), innerException);
				}
				propertyFixedLengthField.Property.SetValue(obj, value2);
				num4 += propertyFixedLengthField.Length;
			}
		}
		return list3;
	}
}
