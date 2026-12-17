using System.Collections.Generic;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.Estimating.Services.EstimatingService;
using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Services.Messages;

public abstract class BaseEstimateLockMessage : AsyncMessageBase
{
	private readonly Dictionary<string, RestoreDataContext> _dataContexts;

	public Dictionary<string, RestoreDataContext> DataContexts => _dataContexts;

	public Estimate Estimate { get; private set; }

	protected BaseEstimateLockMessage(object sender, Estimate currentEstimate, Dictionary<string, RestoreDataContext> dataContexts)
		: base(sender)
	{
		Estimate = currentEstimate;
		_dataContexts = dataContexts;
	}
}
