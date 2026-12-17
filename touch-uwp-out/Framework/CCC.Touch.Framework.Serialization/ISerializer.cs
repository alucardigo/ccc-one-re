using System.Threading.Tasks;

namespace CCC.Touch.Framework.Serialization;

public interface ISerializer<TInput, TOutput>
{
	Task<TOutput> SerializeAsync(TInput value, TOutput parent);

	Task<TInput> DeserializeAsync(TOutput value);
}
