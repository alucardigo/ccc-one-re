using System.Collections.Generic;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.Estimating.Services.EstimatingService;

namespace CCC.Touch.Estimating.Services.Messages.EstimateLock;

public sealed class RollbackEstimateLockMessage : BaseEstimateLockMessage
{
	public RollbackEstimateLockMessage(object sender, Estimate currentEstimate, Dictionary<string, RestoreDataContext> dataContexts)
		: base(sender, currentEstimate, dataContexts)
	{
	}
}
