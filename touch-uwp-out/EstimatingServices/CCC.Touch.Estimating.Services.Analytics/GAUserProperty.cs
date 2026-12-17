using Newtonsoft.Json;

namespace CCC.Touch.Estimating.Services.Analytics;

public class GAUserProperty
{
	[JsonProperty("value")]
	public string Value { get; set; }
}
