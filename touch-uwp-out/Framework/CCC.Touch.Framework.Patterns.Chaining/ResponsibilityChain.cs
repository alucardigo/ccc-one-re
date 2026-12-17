using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Patterns.Context;

namespace CCC.Touch.Framework.Patterns.Chaining;

public sealed class ResponsibilityChain : ResponsibilityChainBase
{
	public void Execute(ContextBase context)
	{
		Guard.Require(!IsExecuted, "Cannot execute chain, because it has already been executed.");
		context.ValidateParameters();
		context.ExecutionHistory.Clear();
		if (firstStep != null)
		{
			firstStep.Execute(context);
		}
	}
}
