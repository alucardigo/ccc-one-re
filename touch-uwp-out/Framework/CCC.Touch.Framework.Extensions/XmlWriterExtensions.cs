using System;
using System.Xml;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.Framework.Extensions;

public static class XmlWriterExtensions
{
	public static void WriteRequiredElement(this XmlWriter xmlWriter, string name, string value)
	{
		xmlWriter.WriteElementString(name, value);
	}

	public static void WriteRequiredElement(this XmlWriter xmlWriter, string name, Enum value)
	{
		xmlWriter.WriteElementString(name, value.ToString());
	}

	public static void WriteRequiredElement(this XmlWriter xmlWriter, string name, DateTime value)
	{
		xmlWriter.WriteElementString(name, XmlConvert.ToString((DateTimeOffset)value));
	}

	public static void WriteRequiredElement(this XmlWriter xmlWriter, string name, DateTime value, string format)
	{
		xmlWriter.WriteElementString(name, XmlConvert.ToString((DateTimeOffset)value, format));
	}

	public static void WriteRequiredElement(this XmlWriter xmlWriter, string name, TimeSpan value)
	{
		xmlWriter.WriteElementString(name, XmlConvert.ToString(value));
	}

	public static void WriteRequiredElement(this XmlWriter xmlWriter, string name, Guid value)
	{
		xmlWriter.WriteRequiredElement(name, value, assertOnEmpty: false);
	}

	public static void WriteRequiredElement(this XmlWriter xmlWriter, string name, Guid value, bool assertOnEmpty)
	{
		if (assertOnEmpty && value == Guid.Empty)
		{
			throw new CCCException($"Required GUID element, {name}, cannot be Empty");
		}
		xmlWriter.WriteElementString(name, XmlConvert.ToString(value));
	}

	public static void WriteRequiredElement(this XmlWriter xmlWriter, string name, short value)
	{
		xmlWriter.WriteElementString(name, XmlConvert.ToString(value));
	}

	public static void WriteRequiredElement(this XmlWriter xmlWriter, string name, ushort value)
	{
		xmlWriter.WriteElementString(name, XmlConvert.ToString((int)value));
	}

	public static void WriteRequiredElement(this XmlWriter xmlWriter, string name, int value)
	{
		xmlWriter.WriteElementString(name, XmlConvert.ToString(value));
	}

	public static void WriteRequiredElement(this XmlWriter xmlWriter, string name, uint value)
	{
		xmlWriter.WriteElementString(name, XmlConvert.ToString(value));
	}

	public static void WriteRequiredElement(this XmlWriter xmlWriter, string name, long value)
	{
		xmlWriter.WriteElementString(name, XmlConvert.ToString(value));
	}

	public static void WriteRequiredElement(this XmlWriter xmlWriter, string name, ulong value)
	{
		xmlWriter.WriteElementString(name, XmlConvert.ToString(value));
	}

	public static void WriteRequiredElement(this XmlWriter xmlWriter, string name, decimal value)
	{
		xmlWriter.WriteElementString(name, XmlConvert.ToString(value));
	}

	public static void WriteRequiredElement(this XmlWriter xmlWriter, string name, bool value)
	{
		xmlWriter.WriteElementString(name, XmlConvert.ToString(value));
	}

	public static void WriteRequiredElement(this XmlWriter xmlWriter, string name, byte value)
	{
		xmlWriter.WriteElementString(name, XmlConvert.ToString((short)value));
	}

	public static void WriteRequiredElement(this XmlWriter xmlWriter, string name, char value)
	{
		xmlWriter.WriteElementString(name, XmlConvert.ToString(value));
	}

	public static void WriteRequiredElement(this XmlWriter xmlWriter, string name, byte[] value)
	{
		if (value == null)
		{
			xmlWriter.WriteElementString(name, string.Empty);
		}
		else
		{
			xmlWriter.WriteElementString(name, Convert.ToBase64String(value));
		}
	}

	public static void WriteRequiredElementAsCData(this XmlWriter xmlWriter, string name, string value)
	{
		xmlWriter.WriteStartElement(name);
		xmlWriter.WriteCData(value);
		xmlWriter.WriteEndElement();
	}

	public static void WriteRequiredElementVersionXml(this XmlWriter xmlWriter, string elementName, int versionNumber, int introducedVersionNumber, string elementValue)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteRequiredElement(elementName, elementValue);
		}
	}

	public static void WriteRequiredElementVersionXml(this XmlWriter xmlWriter, string elementName, int versionNumber, int introducedVersionNumber, Enum elementValue)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteRequiredElement(elementName, elementValue);
		}
	}

	public static void WriteRequiredElementVersionXml(this XmlWriter xmlWriter, string elementName, int versionNumber, int introducedVersionNumber, DateTime elementValue)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteRequiredElement(elementName, elementValue);
		}
	}

	public static void WriteRequiredElementVersionXml(this XmlWriter xmlWriter, string elementName, int versionNumber, int introducedVersionNumber, DateTime elementValue, string format)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteRequiredElement(elementName, XmlConvert.ToString((DateTimeOffset)elementValue, format));
		}
	}

	public static void WriteRequiredElementVersionXml(this XmlWriter xmlWriter, string elementName, int versionNumber, int introducedVersionNumber, TimeSpan elementValue)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteRequiredElement(elementName, elementValue);
		}
	}

	public static void WriteRequiredElementVersionXml(this XmlWriter xmlWriter, string elementName, int versionNumber, int introducedVersionNumber, Guid elementValue)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteRequiredElement(elementName, elementValue);
		}
	}

	public static void WriteRequiredElementVersionXml(this XmlWriter xmlWriter, string elementName, int versionNumber, int introducedVersionNumber, short elementValue)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteRequiredElement(elementName, elementValue);
		}
	}

	public static void WriteRequiredElementVersionXml(this XmlWriter xmlWriter, string elementName, int versionNumber, int introducedVersionNumber, ushort elementValue)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteRequiredElement(elementName, elementValue);
		}
	}

	public static void WriteRequiredElementVersionXml(this XmlWriter xmlWriter, string elementName, int versionNumber, int introducedVersionNumber, int elementValue)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteRequiredElement(elementName, elementValue);
		}
	}

	public static void WriteRequiredElementVersionXml(this XmlWriter xmlWriter, string elementName, int versionNumber, int introducedVersionNumber, uint elementValue)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteRequiredElement(elementName, elementValue);
		}
	}

	public static void WriteRequiredElementVersionXml(this XmlWriter xmlWriter, string elementName, int versionNumber, int introducedVersionNumber, long elementValue)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteRequiredElement(elementName, elementValue);
		}
	}

	public static void WriteRequiredElementVersionXml(this XmlWriter xmlWriter, string elementName, int versionNumber, int introducedVersionNumber, ulong elementValue)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteRequiredElement(elementName, elementValue);
		}
	}

	public static void WriteRequiredElementVersionXml(this XmlWriter xmlWriter, string elementName, int versionNumber, int introducedVersionNumber, decimal elementValue)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteRequiredElement(elementName, elementValue);
		}
	}

	public static void WriteRequiredElementVersionXml(this XmlWriter xmlWriter, string elementName, int versionNumber, int introducedVersionNumber, bool elementValue)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteRequiredElement(elementName, elementValue);
		}
	}

	public static void WriteRequiredElementVersionXml(this XmlWriter xmlWriter, string elementName, int versionNumber, int introducedVersionNumber, byte elementValue)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteRequiredElement(elementName, elementValue);
		}
	}

	public static void WriteRequiredElementVersionXml(this XmlWriter xmlWriter, string elementName, int versionNumber, int introducedVersionNumber, char elementValue)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteRequiredElement(elementName, elementValue);
		}
	}

	public static void WriteRequiredElementVersionXml(this XmlWriter xmlWriter, string elementName, int versionNumber, int introducedVersionNumber, byte[] elementValue)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteRequiredElement(elementName, elementValue);
		}
	}

	public static void WriteRequiredElementVersionXmlAsCData(this XmlWriter xmlWriter, string elementName, int versionNumber, int introducedVersionNumber, string elementValue)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteRequiredElement(elementName, elementValue);
		}
	}

	public static void WriteOptionalElementVersionXml(this XmlWriter xmlWriter, string name, int versionNumber, int introducedVersionNumber, string value)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteOptionalElement(name, value);
		}
	}

	public static void WriteOptionalElementVersionXml(this XmlWriter xmlWriter, string name, int versionNumber, int introducedVersionNumber, Enum value)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteOptionalElement(name, value);
		}
	}

	public static void WriteOptionalElementVersionXml(this XmlWriter xmlWriter, string name, int versionNumber, int introducedVersionNumber, DateTime? value)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteOptionalElement(name, value);
		}
	}

	public static void WriteOptionalElementVersionXml(this XmlWriter xmlWriter, string name, int versionNumber, int introducedVersionNumber, DateTime? value, string format)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteOptionalElement(name, value, format);
		}
	}

	public static void WriteOptionalElementVersionXml(this XmlWriter xmlWriter, string name, int versionNumber, int introducedVersionNumber, TimeSpan? value)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteOptionalElement(name, value);
		}
	}

	public static void WriteOptionalElementVersionXml(this XmlWriter xmlWriter, string name, int versionNumber, int introducedVersionNumber, Guid? value)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteOptionalElement(name, value);
		}
	}

	public static void WriteOptionalElementVersionXml(this XmlWriter xmlWriter, string name, int versionNumber, int introducedVersionNumber, short? value)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteOptionalElement(name, value);
		}
	}

	public static void WriteOptionalElementVersionXml(this XmlWriter xmlWriter, string name, int versionNumber, int introducedVersionNumber, ushort? value)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteOptionalElement(name, value);
		}
	}

	public static void WriteOptionalElementVersionXml(this XmlWriter xmlWriter, string name, int versionNumber, int introducedVersionNumber, int? value)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteOptionalElement(name, value);
		}
	}

	public static void WriteOptionalElementVersionXml(this XmlWriter xmlWriter, string name, int versionNumber, int introducedVersionNumber, uint? value)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteOptionalElement(name, value);
		}
	}

	public static void WriteOptionalElementVersionXml(this XmlWriter xmlWriter, string name, int versionNumber, int introducedVersionNumber, long? value)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteOptionalElement(name, value);
		}
	}

	public static void WriteOptionalElementVersionXml(this XmlWriter xmlWriter, string name, int versionNumber, int introducedVersionNumber, ulong? value)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteOptionalElement(name, value);
		}
	}

	public static void WriteOptionalElementVersionXml(this XmlWriter xmlWriter, string name, int versionNumber, int introducedVersionNumber, decimal? value)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteOptionalElement(name, value);
		}
	}

	public static void WriteOptionalElementVersionXml(this XmlWriter xmlWriter, string name, int versionNumber, int introducedVersionNumber, bool? value)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteOptionalElement(name, value);
		}
	}

	public static void WriteOptionalElementVersionXml(this XmlWriter xmlWriter, string name, int versionNumber, int introducedVersionNumber, byte? value)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteOptionalElement(name, value);
		}
	}

	public static void WriteOptionalElementVersionXml(this XmlWriter xmlWriter, string name, int versionNumber, int introducedVersionNumber, char? value)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteOptionalElement(name, value);
		}
	}

	public static void WriteOptionalElementVersionXml(this XmlWriter xmlWriter, string name, int versionNumber, int introducedVersionNumber, byte[] value)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteOptionalElement(name, value);
		}
	}

	public static void WriteOptionalElementVersionXmlAsCData(this XmlWriter xmlWriter, string name, int versionNumber, int introducedVersionNumber, string value)
	{
		if (introducedVersionNumber <= versionNumber)
		{
			xmlWriter.WriteOptionalElementAsCData(name, value);
		}
	}

	public static void WriteOptionalElement(this XmlWriter xmlWriter, string name, string value)
	{
		if (!string.IsNullOrEmpty(value))
		{
			xmlWriter.WriteElementString(name, XmlConverter.ToText(value));
		}
	}

	public static void WriteOptionalElement(this XmlWriter xmlWriter, string name, Enum value)
	{
		if (value != null)
		{
			xmlWriter.WriteElementString(name, XmlConverter.ToText(value.ToString()));
		}
	}

	public static void WriteOptionalElement(this XmlWriter xmlWriter, string name, DateTime? value)
	{
		if (value.HasValue)
		{
			xmlWriter.WriteElementString(name, XmlConvert.ToString((DateTimeOffset)value.Value));
		}
	}

	public static void WriteOptionalElement(this XmlWriter xmlWriter, string name, DateTime? value, string format)
	{
		if (value.HasValue)
		{
			xmlWriter.WriteElementString(name, XmlConvert.ToString((DateTimeOffset)value.Value, format));
		}
	}

	public static void WriteOptionalElement(this XmlWriter xmlWriter, string name, TimeSpan? value)
	{
		if (value.HasValue)
		{
			xmlWriter.WriteElementString(name, XmlConvert.ToString(value.Value));
		}
	}

	public static void WriteOptionalElement(this XmlWriter xmlWriter, string name, Guid? value)
	{
		if (value.HasValue)
		{
			xmlWriter.WriteElementString(name, XmlConverter.ToText(value.ToString()));
		}
	}

	public static void WriteOptionalElement(this XmlWriter xmlWriter, string name, short? value)
	{
		if (value.HasValue)
		{
			xmlWriter.WriteElementString(name, XmlConvert.ToString(value.Value));
		}
	}

	public static void WriteOptionalElement(this XmlWriter xmlWriter, string name, ushort? value)
	{
		if (value.HasValue)
		{
			xmlWriter.WriteElementString(name, XmlConvert.ToString((int)value.Value));
		}
	}

	public static void WriteOptionalElement(this XmlWriter xmlWriter, string name, int? value)
	{
		if (value.HasValue)
		{
			xmlWriter.WriteElementString(name, XmlConvert.ToString(value.Value));
		}
	}

	public static void WriteOptionalElement(this XmlWriter xmlWriter, string name, uint? value)
	{
		if (value.HasValue)
		{
			xmlWriter.WriteElementString(name, XmlConvert.ToString(value.Value));
		}
	}

	public static void WriteOptionalElement(this XmlWriter xmlWriter, string name, long? value)
	{
		if (value.HasValue)
		{
			xmlWriter.WriteElementString(name, XmlConvert.ToString(value.Value));
		}
	}

	public static void WriteOptionalElement(this XmlWriter xmlWriter, string name, ulong? value)
	{
		if (value.HasValue)
		{
			xmlWriter.WriteElementString(name, XmlConvert.ToString(value.Value));
		}
	}

	public static void WriteOptionalElement(this XmlWriter xmlWriter, string name, decimal? value)
	{
		if (value.HasValue)
		{
			xmlWriter.WriteElementString(name, XmlConvert.ToString(value.Value));
		}
	}

	public static void WriteOptionalElement(this XmlWriter xmlWriter, string name, bool? value)
	{
		if (value.HasValue)
		{
			xmlWriter.WriteElementString(name, XmlConvert.ToString(value.Value));
		}
	}

	public static void WriteOptionalElement(this XmlWriter xmlWriter, string name, byte? value)
	{
		if (value.HasValue)
		{
			xmlWriter.WriteElementString(name, XmlConvert.ToString((short)value.Value));
		}
	}

	public static void WriteOptionalElement(this XmlWriter xmlWriter, string name, char? value)
	{
		if (value.HasValue)
		{
			xmlWriter.WriteElementString(name, XmlConvert.ToString(value.Value));
		}
	}

	public static void WriteOptionalElement(this XmlWriter xmlWriter, string name, byte[] value)
	{
		if (value != null)
		{
			xmlWriter.WriteElementString(name, Convert.ToBase64String(value));
		}
	}

	public static void WriteOptionalElementAsCData(this XmlWriter xmlWriter, string name, string value)
	{
		if (!string.IsNullOrEmpty(value))
		{
			xmlWriter.WriteStartElement(name);
			xmlWriter.WriteCData(value);
			xmlWriter.WriteEndElement();
		}
	}
}
