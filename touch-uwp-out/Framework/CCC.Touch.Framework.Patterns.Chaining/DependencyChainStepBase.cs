using System;
using System.Collections.Generic;
using System.Threading.Tasks;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Framework.Patterns.Chaining;

public abstract class DependencyChainStepBase<T> : IChainStep<T> where T : ChainStateBase
{
	private readonly List<ChainDependency> _dependencies;

	private IChainStep<T> _successor;

	public virtual string Name => GetType().Name;

	public IChain<T> Chain { get; set; }

	public bool CancelExecution { get; set; }

	public IChainStep<T> Successor
	{
		get
		{
			return _successor;
		}
		set
		{
			Guard.Require<ArgumentNullException>(value != null, "value");
			if (_successor == null)
			{
				_successor = value;
				return;
			}
			IChainStep<T> successor = _successor;
			_successor = value;
			value.Successor = successor;
		}
	}

	public ChainDependency[] Dependencies => _dependencies.ToArray();

	protected DependencyChainStepBase()
	{
		_dependencies = new List<ChainDependency>();
	}

	public async Task ExecuteAsync(T state)
	{
		_ = 1;
		try
		{
			await ExecuteOverrideAsync(state);
			if (!CancelExecution && _successor != null)
			{
				await _successor.ExecuteAsync(state);
			}
		}
		catch (Exception exception)
		{
			CancelExecution = true;
			state.Exception = exception;
		}
		finally
		{
			state.WasCancelled = CancelExecution || (_successor?.CancelExecution ?? false);
		}
	}

	public void AddDepenency(string name, bool mustExist)
	{
		_dependencies.Add(new ChainDependency(name, mustExist));
	}

	protected abstract Task ExecuteOverrideAsync(T state);
}
