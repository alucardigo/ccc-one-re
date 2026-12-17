using System;
using CCC.Touch.DomainObjects.EventLog;
using CCC.Touch.Framework;
using Newtonsoft.Json;
using Newtonsoft.Json.Linq;

namespace CCC.Touch.Estimating.Services.Workfile.AutoSave;

public sealed class AutoSaveEventJsonConverter : JsonConverter
{
	public override bool CanWrite => false;

	public override void WriteJson(JsonWriter writer, object value, JsonSerializer serializer)
	{
		throw new NotImplementedException();
	}

	public override object ReadJson(JsonReader reader, Type objectType, object existingValue, JsonSerializer serializer)
	{
		JObject jObject = JObject.Load(reader);
		string text = jObject["serializationType"].Value<string>();
		return text switch
		{
			"ClaimEvent" => (object)jObject.ToObject<ClaimEvent>(), 
			"HistoryEvent" => jObject.ToObject<HistoryEvent>(), 
			"PredefinedEvent" => jObject.ToObject<PredefinedEvent>(), 
			_ => throw new CCCEnumSwitchException(text), 
		};
	}

	public override bool CanConvert(Type objectType)
	{
		return (object)objectType == typeof(EventBase);
	}
}
