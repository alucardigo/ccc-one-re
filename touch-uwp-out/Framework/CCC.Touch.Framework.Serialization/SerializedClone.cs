using System.Threading.Tasks;
using Newtonsoft.Json;

namespace CCC.Touch.Framework.Serialization;

public static class SerializedClone
{
	public static async Task<T> CreateAsync<T>(T obj)
	{
		return await JsonSerializer.DeserializeAsync<T>(await JsonSerializer.SerializeAsync(obj).ConfigureAwait(continueOnCapturedContext: false), new JsonConverter[0]);
	}
}
