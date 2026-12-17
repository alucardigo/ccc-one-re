using System.Threading.Tasks;

namespace CCC.Touch.Framework.Patterns.Chaining;

public interface IChain<T> where T : ChainStateBase
{
	string Name { get; }

	Task ExecuteAsync(T state);

	IChain<T> RegisterStep<TStep>(TStep step) where TStep : class, IChainStep<T>;

	void Freeze();
}
