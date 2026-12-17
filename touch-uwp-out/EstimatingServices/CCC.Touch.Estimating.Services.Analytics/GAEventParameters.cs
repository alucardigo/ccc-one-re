using System.Collections.Generic;
using Newtonsoft.Json;

namespace CCC.Touch.Estimating.Services.Analytics;

public class GAEventParameters
{
	[JsonProperty("items")]
	public List<GAEventParameterItem> Items { get; set; }

	[JsonExtensionData]
	public Dictionary<string, object> Values { get; set; }
}
