using Newtonsoft.Json;

namespace CCC.Touch.Framework.Serialization;

public interface ICustomSerializer
{
	JsonConverter CustomConverter { get; }
}
