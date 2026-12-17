using Newtonsoft.Json;

namespace CCC.Touch.Estimating.Services.Analytics;

public class GAEvent
{
	[JsonProperty("name")]
	public string Name { get; set; }

	[JsonProperty("params")]
	public GAEventParameters Parameters { get; set; }
}
