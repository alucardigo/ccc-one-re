using System;
using System.Xml;
using Newtonsoft.Json;

namespace CCC.Touch.Framework.Serialization;

public sealed class DateJsonConverter : JsonConverter
{
	public override bool CanConvert(Type objectType)
	{
		if ((object)objectType != typeof(DateTime))
		{
			return (object)objectType == typeof(DateTime?);
		}
		return true;
	}

	public override object ReadJson(JsonReader reader, Type objectType, object existingValue, Newtonsoft.Json.JsonSerializer serializer)
	{
		if ((object)objectType == typeof(DateTime?))
		{
			string text = (string)reader.Value;
			if (string.IsNullOrEmpty(text))
			{
				return null;
			}
			return XmlConvert.ToDateTimeOffset(text).Date;
		}
		if ((object)objectType == typeof(DateTime))
		{
			return XmlConvert.ToDateTimeOffset((string)reader.Value).Date;
		}
		throw new CCCException($"Cannot custom serialize unrecognized type: {objectType.FullName}");
	}

	public override void WriteJson(JsonWriter writer, object value, Newtonsoft.Json.JsonSerializer serializer)
	{
		if (value is DateTime)
		{
			writer.WriteValue(XmlConvert.ToString((DateTimeOffset)(DateTime)value, "yyyy-MM-dd"));
			return;
		}
		throw new CCCException($"Cannot custom deserialize unrecognized type: {value.GetType().FullName}");
	}
}
