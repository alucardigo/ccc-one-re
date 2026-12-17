using System.Threading.Tasks;
using CCC.Touch.Framework.Patterns.Chaining;

namespace CCC.Touch.Estimating.Services;

public interface IDependencyChainService
{
	Task ExecuteAsync<TChain, TState>(TState state, string chainName = null) where TChain : class, IChain<TState> where TState : ChainStateBase;

	Task RegisterStepAsync<TChain, TState, TChainStep>(string chainName = null) where TChain : class, IChain<TState> where TState : ChainStateBase where TChainStep : class, IChainStep<TState>;

	Task RegisterStepAsync<TChainType, TChainImplementation, TState, TChainStep>(string chainName = null) where TChainType : class, IChain<TState> where TChainImplementation : class, TChainType where TState : ChainStateBase where TChainStep : class, IChainStep<TState>;
}
