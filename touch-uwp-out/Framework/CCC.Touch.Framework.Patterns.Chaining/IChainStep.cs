using System.Threading.Tasks;

namespace CCC.Touch.Framework.Patterns.Chaining;

public interface IChainStep<T> where T : ChainStateBase
{
	string Name { get; }

	bool CancelExecution { get; set; }

	IChainStep<T> Successor { get; set; }

	IChain<T> Chain { get; set; }

	ChainDependency[] Dependencies { get; }

	Task ExecuteAsync(T state);
}
