using System;
using System.Xml;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Framework.Extensions;

public static class XmlReaderExtensions
{
	public static string ReadElementString(this XmlReader reader)
	{
		Guard.Require<ArgumentNullException>(reader != null, "reader");
		string result = null;
		if (reader.IsEmptyElement)
		{
			reader.Read();
			reader.MoveToContent();
		}
		else
		{
			reader.Read();
			result = reader.Value;
			reader.Read();
			reader.ReadEndElement();
		}
		return result;
	}

	public static string ReadRequiredElement(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName != name)
		{
			throw new CCCException(string.Format("Unexpected element encountered. \"{0}\" expected, but \"{1}\" found.", new object[2] { name, xmlReader.LocalName }));
		}
		return ReadElementString(xmlReader);
	}

	public static bool ReadRequiredElementAsBoolean(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName != name)
		{
			throw new CCCException(string.Format("Unexpected element encountered. \"{0}\" expected, but \"{1}\" found.", new object[2] { name, xmlReader.LocalName }));
		}
		return XmlConvert.ToBoolean(ReadElementString(xmlReader));
	}

	public static byte ReadRequiredElementAsByte(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName != name)
		{
			throw new CCCException(string.Format("Unexpected element encountered. \"{0}\" expected, but \"{1}\" found.", new object[2] { name, xmlReader.LocalName }));
		}
		return XmlConvert.ToByte(ReadElementString(xmlReader));
	}

	public static byte[] ReadRequiredElementAsByteArray(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName != name)
		{
			throw new CCCException(string.Format("Unexpected element encountered. \"{0}\" expected, but \"{1}\" found.", new object[2] { name, xmlReader.LocalName }));
		}
		string text = ReadElementString(xmlReader);
		if (string.IsNullOrEmpty(text))
		{
			return null;
		}
		return Convert.FromBase64String(text);
	}

	public static char ReadRequiredElementAsChar(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName != name)
		{
			throw new CCCException(string.Format("Unexpected element encountered. \"{0}\" expected, but \"{1}\" found.", new object[2] { name, xmlReader.LocalName }));
		}
		return XmlConvert.ToChar(ReadElementString(xmlReader));
	}

	public static DateTime ReadRequiredElementAsDateTime(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName != name)
		{
			throw new CCCException(string.Format("Unexpected element encountered. \"{0}\" expected, but \"{1}\" found.", new object[2] { name, xmlReader.LocalName }));
		}
		return XmlConvert.ToDateTimeOffset(ReadElementString(xmlReader)).DateTime;
	}

	public static decimal ReadRequiredElementAsDecimal(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName != name)
		{
			throw new CCCException(string.Format("Unexpected element encountered. \"{0}\" expected, but \"{1}\" found.", new object[2] { name, xmlReader.LocalName }));
		}
		return XmlConvert.ToDecimal(ReadElementString(xmlReader));
	}

	public static T ReadRequiredElementAsEnumID<T>(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName != name)
		{
			throw new CCCException(string.Format("Unexpected element encountered. \"{0}\" expected, but \"{1}\" found.", new object[2] { name, xmlReader.LocalName }));
		}
		string text = ReadElementString(xmlReader);
		if (int.TryParse(text, out var result))
		{
			foreach (int value in Enum.GetValues(typeof(T)))
			{
				if (result == value)
				{
					return (T)Enum.Parse(typeof(T), text);
				}
			}
		}
		throw new CCCException($"Unknown enum value '{text}'");
	}

	public static T ReadRequiredElementAsEnumName<T>(this XmlReader xmlReader, string name, bool ignoreCase = false)
	{
		if (xmlReader.LocalName != name)
		{
			throw new CCCException(string.Format("Unexpected element encountered. \"{0}\" expected, but \"{1}\" found.", new object[2] { name, xmlReader.LocalName }));
		}
		string value = ReadElementString(xmlReader);
		return (T)Enum.Parse(typeof(T), value, ignoreCase);
	}

	public static Guid ReadRequiredElementAsGuid(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName != name)
		{
			throw new CCCException(string.Format("Unexpected element encountered. \"{0}\" expected, but \"{1}\" found.", new object[2] { name, xmlReader.LocalName }));
		}
		return XmlConvert.ToGuid(ReadElementString(xmlReader));
	}

	public static short ReadRequiredElementAsInt16(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName != name)
		{
			throw new CCCException(string.Format("Unexpected element encountered. \"{0}\" expected, but \"{1}\" found.", new object[2] { name, xmlReader.LocalName }));
		}
		return XmlConvert.ToInt16(ReadElementString(xmlReader));
	}

	public static int ReadRequiredElementAsInt32(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName != name)
		{
			throw new CCCException(string.Format("Unexpected element encountered. \"{0}\" expected, but \"{1}\" found.", new object[2] { name, xmlReader.LocalName }));
		}
		return XmlConvert.ToInt32(ReadElementString(xmlReader));
	}

	public static long ReadRequiredElementAsInt64(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName != name)
		{
			throw new CCCException(string.Format("Unexpected element encountered. \"{0}\" expected, but \"{1}\" found.", new object[2] { name, xmlReader.LocalName }));
		}
		return XmlConvert.ToInt64(ReadElementString(xmlReader));
	}

	public static TimeSpan ReadRequiredElementAsTimeSpan(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName != name)
		{
			throw new CCCException(string.Format("Unexpected element encountered. \"{0}\" expected, but \"{1}\" found.", new object[2] { name, xmlReader.LocalName }));
		}
		return XmlConvert.ToTimeSpan(ReadElementString(xmlReader));
	}

	public static ushort ReadRequiredElementAsUInt16(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName != name)
		{
			throw new CCCException(string.Format("Unexpected element encountered. \"{0}\" expected, but \"{1}\" found.", new object[2] { name, xmlReader.LocalName }));
		}
		return XmlConvert.ToUInt16(ReadElementString(xmlReader));
	}

	public static uint ReadRequiredElementAsUInt32(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName != name)
		{
			throw new CCCException(string.Format("Unexpected element encountered. \"{0}\" expected, but \"{1}\" found.", new object[2] { name, xmlReader.LocalName }));
		}
		return XmlConvert.ToUInt32(ReadElementString(xmlReader));
	}

	public static ulong ReadRequiredElementAsUInt64(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName != name)
		{
			throw new CCCException(string.Format("Unexpected element encountered. \"{0}\" expected, but \"{1}\" found.", new object[2] { name, xmlReader.LocalName }));
		}
		return XmlConvert.ToUInt64(ReadElementString(xmlReader));
	}

	public static string ReadOptionalElement(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName == name)
		{
			return ReadElementString(xmlReader);
		}
		return null;
	}

	public static bool? ReadOptionalElementAsBoolean(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName == name)
		{
			return XmlConvert.ToBoolean(ReadElementString(xmlReader));
		}
		return null;
	}

	public static byte? ReadOptionalElementAsByte(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName == name)
		{
			return XmlConvert.ToByte(ReadElementString(xmlReader));
		}
		return null;
	}

	public static byte[] ReadOptionalElementAsByteArray(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName == name)
		{
			string text = ReadElementString(xmlReader);
			if (string.IsNullOrEmpty(text))
			{
				return null;
			}
			return Convert.FromBase64String(text);
		}
		return null;
	}

	public static char? ReadOptionalElementAsChar(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName == name)
		{
			return XmlConvert.ToChar(ReadElementString(xmlReader));
		}
		return null;
	}

	public static DateTime? ReadOptionalElementAsDateTime(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName == name)
		{
			return XmlConvert.ToDateTimeOffset(ReadElementString(xmlReader)).DateTime;
		}
		return null;
	}

	public static decimal? ReadOptionalElementAsDecimal(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName == name)
		{
			return XmlConvert.ToDecimal(ReadElementString(xmlReader));
		}
		return null;
	}

	public static T? ReadOptionalElementAsEnumID<T>(this XmlReader xmlReader, string name) where T : struct
	{
		if (xmlReader.LocalName == name)
		{
			string text = ReadElementString(xmlReader);
			if (int.TryParse(text, out var result))
			{
				foreach (int value in Enum.GetValues(typeof(T)))
				{
					if (result == value)
					{
						return (T)Enum.Parse(typeof(T), text, ignoreCase: true);
					}
				}
			}
			throw new CCCException($"Unknown enum value '{text}'");
		}
		return null;
	}

	public static T? ReadOptionalElementAsEnumName<T>(this XmlReader xmlReader, string name, bool ignoreCase = false) where T : struct
	{
		if (xmlReader.LocalName == name)
		{
			string value = ReadElementString(xmlReader);
			return (T)Enum.Parse(typeof(T), value, ignoreCase);
		}
		return null;
	}

	public static Guid? ReadOptionalElementAsGuid(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName == name)
		{
			return XmlConvert.ToGuid(ReadElementString(xmlReader));
		}
		return null;
	}

	public static double? ReadOptionalElementAsDouble(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName == name)
		{
			return XmlConvert.ToDouble(ReadElementString(xmlReader));
		}
		return null;
	}

	public static short? ReadOptionalElementAsInt16(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName == name)
		{
			return XmlConvert.ToInt16(ReadElementString(xmlReader));
		}
		return null;
	}

	public static int? ReadOptionalElementAsInt32(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName == name)
		{
			return XmlConvert.ToInt32(ReadElementString(xmlReader));
		}
		return null;
	}

	public static long? ReadOptionalElementAsInt64(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName == name)
		{
			return XmlConvert.ToInt64(ReadElementString(xmlReader));
		}
		return null;
	}

	public static string ReadOptionalElementAsText(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName == name)
		{
			return ReadElementString(xmlReader);
		}
		return string.Empty;
	}

	public static TimeSpan? ReadOptionalElementAsTimeSpan(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName == name)
		{
			return XmlConvert.ToTimeSpan(ReadElementString(xmlReader));
		}
		return null;
	}

	public static ushort? ReadOptionalElementAsUInt16(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName == name)
		{
			return XmlConvert.ToUInt16(ReadElementString(xmlReader));
		}
		return null;
	}

	public static uint? ReadOptionalElementAsUInt32(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName == name)
		{
			return XmlConvert.ToUInt32(ReadElementString(xmlReader));
		}
		return null;
	}

	public static ulong? ReadOptionalElementAsUInt64(this XmlReader xmlReader, string name)
	{
		if (xmlReader.LocalName == name)
		{
			return XmlConvert.ToUInt64(ReadElementString(xmlReader));
		}
		return null;
	}

	public static void SkipOptionalNode(this XmlReader reader, string name)
	{
		Guard.Require<ArgumentNullException>(reader != null, "reader");
		if (reader.Name == name)
		{
			reader.ReadOuterXml();
		}
	}

	public static void SkipToEndElement(this XmlReader xmlReader, string name)
	{
		if (!(name == xmlReader.LocalName) || xmlReader.NodeType != XmlNodeType.EndElement)
		{
			int num = xmlReader.Depth - 1;
			while (xmlReader.NodeType != XmlNodeType.EndElement || xmlReader.LocalName != name || xmlReader.Depth != num)
			{
				xmlReader.Skip();
				Guard.Require(xmlReader.Depth >= num, "SkipToEndElement move outside the depth of the parent node.");
				Guard.Require(!xmlReader.EOF, "SkipToEndElement hit the end of the data.");
			}
		}
	}
}
