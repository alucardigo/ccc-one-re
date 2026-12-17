using System.Collections.Generic;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.Estimating.Services.EstimatingService;

namespace CCC.Touch.Estimating.Services.Messages;

public sealed class PerformEstimateLockMessage : BaseEstimateLockMessage
{
	public PerformEstimateLockMessage(object sender, Estimate currentEstimate, Dictionary<string, RestoreDataContext> dataContexts)
		: base(sender, currentEstimate, dataContexts)
	{
	}
}
