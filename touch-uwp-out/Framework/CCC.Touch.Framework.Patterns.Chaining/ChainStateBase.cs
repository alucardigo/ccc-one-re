using System;
using CCC.Touch.Framework.Patterns.IoC;

namespace CCC.Touch.Framework.Patterns.Chaining;

public abstract class ChainStateBase : IDisposable
{
	public short ExecutionCount { get; set; }

	public IContainer StateContainer { get; private set; }

	public Exception Exception { get; set; }

	public bool WasCancelled { get; internal set; }

	protected ChainStateBase(IContainer parent)
	{
		StateContainer = parent.CreateChildContainer();
	}

	public void Dispose()
	{
		if (StateContainer != null)
		{
			StateContainer.Dispose();
			StateContainer = null;
		}
	}
}
