using System.Threading.Tasks;
using Newtonsoft.Json;
using Newtonsoft.Json.Converters;
using Newtonsoft.Json.Serialization;

namespace CCC.Touch.Framework.Serialization;

public static class JsonSerializer
{
	public static string Serialize(object obj)
	{
		JsonSerializerSettings jsonSerializerSettings = new JsonSerializerSettings
		{
			ContractResolver = new CamelCasePropertyNamesContractResolver(),
			NullValueHandling = NullValueHandling.Ignore
		};
		jsonSerializerSettings.DateFormatHandling = DateFormatHandling.IsoDateFormat;
		jsonSerializerSettings.DateParseHandling = DateParseHandling.DateTimeOffset;
		jsonSerializerSettings.DateTimeZoneHandling = DateTimeZoneHandling.Local;
		return JsonConvert.SerializeObject(obj, Formatting.None, jsonSerializerSettings);
	}

	public static Task<string> SerializeAsync(object obj)
	{
		JsonSerializerSettings jsonSerializerSettings = new JsonSerializerSettings
		{
			ContractResolver = new CamelCasePropertyNamesContractResolver(),
			NullValueHandling = NullValueHandling.Ignore
		};
		jsonSerializerSettings.DateFormatHandling = DateFormatHandling.IsoDateFormat;
		jsonSerializerSettings.DateParseHandling = DateParseHandling.DateTimeOffset;
		jsonSerializerSettings.DateTimeZoneHandling = DateTimeZoneHandling.Local;
		return JsonConvert.SerializeObjectAsync(obj, Formatting.None, jsonSerializerSettings);
	}

	public static string SerializeWithVersion(object obj, short serializationVersion)
	{
		JsonSerializerSettings jsonSerializerSettings = new JsonSerializerSettings
		{
			ContractResolver = SerializationVersions.ContractResolvers[serializationVersion],
			NullValueHandling = NullValueHandling.Ignore
		};
		jsonSerializerSettings.DateFormatHandling = DateFormatHandling.IsoDateFormat;
		jsonSerializerSettings.DateParseHandling = DateParseHandling.DateTimeOffset;
		jsonSerializerSettings.DateTimeZoneHandling = DateTimeZoneHandling.Local;
		return JsonConvert.SerializeObject(obj, Formatting.None, jsonSerializerSettings);
	}

	public static T Deserialize<T>(string json, params JsonConverter[] converters)
	{
		JsonSerializerSettings jsonSerializerSettings = new JsonSerializerSettings
		{
			ContractResolver = new CamelCasePropertyNamesContractResolver(),
			NullValueHandling = NullValueHandling.Ignore
		};
		jsonSerializerSettings.Converters.Add(new IsoDateTimeConverter());
		foreach (JsonConverter item in converters)
		{
			jsonSerializerSettings.Converters.Add(item);
		}
		return JsonConvert.DeserializeObject<T>(json, jsonSerializerSettings);
	}

	public static Task<T> DeserializeAsync<T>(string json, params JsonConverter[] converters)
	{
		JsonSerializerSettings jsonSerializerSettings = new JsonSerializerSettings
		{
			ContractResolver = new CamelCasePropertyNamesContractResolver(),
			NullValueHandling = NullValueHandling.Ignore
		};
		jsonSerializerSettings.Converters.Add(new IsoDateTimeConverter());
		foreach (JsonConverter item in converters)
		{
			jsonSerializerSettings.Converters.Add(item);
		}
		return JsonConvert.DeserializeObjectAsync<T>(json, jsonSerializerSettings);
	}
}
