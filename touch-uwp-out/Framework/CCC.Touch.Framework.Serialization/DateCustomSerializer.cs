using Newtonsoft.Json;

namespace CCC.Touch.Framework.Serialization;

public sealed class DateCustomSerializer : ICustomSerializer
{
	public JsonConverter CustomConverter => new DateJsonConverter();
}
