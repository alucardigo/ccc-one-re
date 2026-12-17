using System.Collections.Generic;
using Newtonsoft.Json;

namespace CCC.Touch.Estimating.Services.Analytics;

public class GAEventParameterItem
{
	[JsonExtensionData]
	public Dictionary<string, object> Values { get; set; }
}
