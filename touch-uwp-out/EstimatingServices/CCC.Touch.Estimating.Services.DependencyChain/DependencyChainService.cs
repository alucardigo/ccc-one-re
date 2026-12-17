using System;
using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;
using CCC.Touch.Framework.Patterns.Chaining;
using CCC.Touch.Framework.Patterns.IoC;
using CCC.Touch.Framework.Threading;

namespace CCC.Touch.Estimating.Services.DependencyChain;

public sealed class DependencyChainService : IDependencyChainService
{
	private readonly Dictionary<string, List<Type>> _chainDefinitions = new Dictionary<string, List<Type>>();

	private readonly IContainer _container;

	public DependencyChainService(IContainer container)
	{
		_container = container;
	}

	public async Task ExecuteAsync<TChain, TState>(TState state, string chainName = null) where TChain : class, IChain<TState> where TState : ChainStateBase
	{
		try
		{
			Type typeFromHandle = typeof(TChain);
			if (string.IsNullOrWhiteSpace(chainName))
			{
				chainName = typeFromHandle.FullName;
			}
			await _container.Resolve<IChain<TState>>(chainName, new NamedParameterOverloads { { "chainName", chainName } }).ExecuteAsync(state);
		}
		catch (Exception exception)
		{
			state.Exception = exception;
		}
	}

	public Task RegisterStepAsync<TChain, TState, TChainStep>(string chainName = null) where TChain : class, IChain<TState> where TState : ChainStateBase where TChainStep : class, IChainStep<TState>
	{
		return RegisterStepAsync<TChain, TChain, TState, TChainStep>(chainName);
	}

	public Task RegisterStepAsync<TChainType, TChainImplementation, TState, TChainStep>(string chainName = null) where TChainType : class, IChain<TState> where TChainImplementation : class, TChainType where TState : ChainStateBase where TChainStep : class, IChainStep<TState>
	{
		Type typeFromHandle = typeof(TChainType);
		if (string.IsNullOrWhiteSpace(chainName))
		{
			chainName = typeFromHandle.FullName;
		}
		if (!_container.TryResolve<IChainStep<TState>>(out var _, chainName))
		{
			_container.Register((Container container, NamedParameterOverloads parameters) =>
			{
				string name = (string)parameters["chainName"];
				return (IChain<TState>)Activator.CreateInstance(typeof(TChainImplementation), _chainDefinitions[name].Select((Type stepType) => _container.Resolve(stepType, name)).ToArray());
			}, chainName);
		}
		_container.Register<TChainStep>(chainName).AsMultiInstance();
		if (!_chainDefinitions.TryGetValue(chainName, out var value))
		{
			_chainDefinitions.Add(chainName, value = new List<Type>());
		}
		Type chainStepType = typeof(TChainStep);
		if (value.All((Type d) => d.FullName != chainStepType.FullName))
		{
			value.Add(chainStepType);
		}
		return TaskResult.Complete;
	}
}
