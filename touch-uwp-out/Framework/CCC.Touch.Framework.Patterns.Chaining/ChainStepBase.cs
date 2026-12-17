using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Patterns.Context;

namespace CCC.Touch.Framework.Patterns.Chaining;

public abstract class ChainStepBase
{
	private string _stepName;

	private ChainStepBase _successor;

	private ContextBase _context;

	public string StepName => _stepName;

	protected internal ChainStepBase Successor => _successor;

	protected ContextBase Context => _context;

	protected bool IsTerminalStep => _successor == null;

	protected ChainStepBase(string stepName)
	{
		Guard.RequireIsNotNull(stepName, "StepName");
		_stepName = stepName;
	}

	protected void SetSucessor(ChainStepBase successor)
	{
		Guard.RequireIsNotNull(successor, "successor");
		_successor = successor;
	}

	protected bool TryGetSuccessor(out ChainStepBase successor)
	{
		if (_successor == null)
		{
			successor = null;
			return false;
		}
		successor = _successor;
		return true;
	}

	protected void Terminate()
	{
		_successor = null;
	}

	protected void InjectSuccessor(ChainStepBase step)
	{
		Guard.RequireIsNotNull(step, "injectedStep");
		if (IsTerminalStep)
		{
			SetSucessor(step);
			return;
		}
		step.SetSucessor(_successor);
		_successor = step;
	}

	protected internal void Execute(ContextBase context)
	{
		Guard.RequireIsNotNull(context, "context");
		_context = context;
		ExecuteCustomStepLogic();
		_context.ExecutionHistory.Add(StepName);
		ExecuteSucessor();
	}

	protected abstract void ExecuteCustomStepLogic();

	protected virtual void ExecuteSucessor()
	{
		if (!IsTerminalStep)
		{
			_successor.Execute(_context);
		}
	}

	protected internal void Append(ChainStepBase step)
	{
		if (!TryGetSuccessor(out var successor))
		{
			SetSucessor(step);
		}
		else
		{
			successor.Append(step);
		}
	}
}
