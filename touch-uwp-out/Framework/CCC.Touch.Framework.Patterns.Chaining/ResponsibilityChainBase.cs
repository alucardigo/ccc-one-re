using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Framework.Patterns.Chaining;

public abstract class ResponsibilityChainBase
{
	private bool _isExecuted;

	private ChainStepBase _firstStep;

	private int _numSteps;

	public bool IsExecuted => _isExecuted;

	public int Count => _numSteps;

	protected ChainStepBase firstStep => _firstStep;

	public virtual void AppendStep(ChainStepBase step)
	{
		Guard.Require(!_isExecuted, "Cannot append a step to the chain if the IsExecuted flag = TRUE.");
		_numSteps++;
		if (_firstStep == null)
		{
			_firstStep = step;
		}
		else
		{
			_firstStep.Append(step);
		}
	}
}
