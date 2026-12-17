using System;
using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Patterns.Graphs;

namespace CCC.Touch.Framework.Patterns.Chaining;

public abstract class DependencyChainBase<T> : IChain<T> where T : ChainStateBase
{
	private readonly object _syncRoot = new object();

	private readonly Dictionary<string, IChainStep<T>> _steps;

	private IChainStep<T> _head;

	private bool _isExecuting;

	private bool _isFrozen;

	public bool IsFrozen => _isFrozen;

	public string Name => GetType().Name;

	protected DependencyChainBase(IEnumerable<IChainStep<T>> steps)
	{
		_steps = new Dictionary<string, IChainStep<T>>();
		foreach (IChainStep<T> step in steps)
		{
			RegisterStep(step);
		}
	}

	public void Freeze()
	{
		_isFrozen = true;
	}

	public async Task ExecuteAsync(T state)
	{
		try
		{
			lock (_syncRoot)
			{
				Guard.Require(!_isExecuting, $"Chain [{Name}] was executed while already executing.");
				_isExecuting = true;
			}
			IChainStep<T> chainStep;
			if (_isFrozen && _head != null)
			{
				chainStep = _head;
			}
			else
			{
				chainStep = computeChainSequence();
				if (_isFrozen)
				{
					_head = chainStep;
				}
			}
			if (chainStep != null)
			{
				Guard.Require(state.ExecutionCount == 0, $"Chain [{Name}] is trying to reuse the same state instance.");
				await chainStep.ExecuteAsync(state);
				short executionCount = state.ExecutionCount;
				state.ExecutionCount = (short)(executionCount + 1);
			}
		}
		catch (Exception exception)
		{
			state.Exception = exception;
		}
		finally
		{
			lock (_syncRoot)
			{
				_isExecuting = false;
			}
		}
	}

	public IChain<T> RegisterStep<TStep>(TStep step) where TStep : class, IChainStep<T>
	{
		lock (_syncRoot)
		{
			if (_isExecuting)
			{
				throw new Exception("Cannot add chainsteps while the chain is executing.");
			}
			if (_isFrozen)
			{
				throw new Exception("Chainsteps must be registered before the chain is frozen.");
			}
			step.Chain = this;
			_steps.Add(step.Name, step);
			return this;
		}
	}

	public bool UnregisterStep<TStep>() where TStep : class, IChainStep<T>
	{
		lock (_syncRoot)
		{
			if (_isExecuting)
			{
				throw new Exception("Cannot remove chainsteps while the chain is executing.");
			}
			if (_isFrozen)
			{
				throw new Exception("Cannot unregister a chainstep after the chain has been frozen.");
			}
			IChainStep<T> chainStep = _steps.Values.FirstOrDefault((IChainStep<T> step) => (object)step.GetType() == typeof(TStep));
			return _steps.Remove(chainStep.Name);
		}
	}

	private IChainStep<T> computeChainSequence()
	{
		DirectedAcyclicGraph<IChainStep<T>> directedAcyclicGraph = new DirectedAcyclicGraph<IChainStep<T>>();
		foreach (IChainStep<T> value in _steps.Values)
		{
			directedAcyclicGraph.AddNode(new GraphNode<IChainStep<T>>(value.Name, value));
		}
		foreach (IChainStep<T> value2 in _steps.Values)
		{
			GraphNode<IChainStep<T>> node = directedAcyclicGraph.GetNode(value2.Name);
			ChainDependency[] dependencies = value2.Dependencies;
			foreach (ChainDependency chainDependency in dependencies)
			{
				if (chainDependency.MustExist)
				{
					Guard.Require(_steps.ContainsKey(chainDependency.Name), string.Format("Cannot execute chain '{0}' because step '{1}' has a mandatory dependency on step '{2}' and '{2}' cannot be found in the {0} chain.", new object[3] { Name, value2.Name, chainDependency.Name }));
				}
				GraphNode<IChainStep<T>> node2 = directedAcyclicGraph.GetNode(chainDependency.Name);
				node.AddDependent(node2);
			}
		}
		IChainStep<T>[] array = (from graphNode in directedAcyclicGraph.ComputeDependencyOrderedList()
			select graphNode.Item).ToArray();
		if (array.Length == 0)
		{
			return null;
		}
		if (array.Length == 1)
		{
			return array[0];
		}
		for (int num = 0; num < array.Length - 1; num++)
		{
			array[num + 1].Successor = array[num];
		}
		return array[array.Length - 1];
	}
}
