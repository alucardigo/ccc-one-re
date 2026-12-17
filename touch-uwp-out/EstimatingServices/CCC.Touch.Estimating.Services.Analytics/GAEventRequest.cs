using System.Collections.Generic;
using Newtonsoft.Json;

namespace CCC.Touch.Estimating.Services.Analytics;

public class GAEventRequest
{
	[JsonProperty("client_id")]
	public string ClientId { get; set; }

	[JsonProperty("user_id")]
	public string UserId { get; set; }

	[JsonProperty("user_properties")]
	public GAUserProperties UserProperties { get; set; }

	[JsonProperty("non_personalized_ads")]
	public bool NonPersonalizedAds { get; } = true;

	[JsonProperty("events")]
	public List<GAEvent> Events { get; set; } = new List<GAEvent>();

	[JsonProperty("timestamp_micros")]
	public long TimeStamp { get; set; }
}
