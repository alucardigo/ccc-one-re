using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Services.Messages.EstimateLock;

public sealed class EstimateLockCompletedMessage : AsyncMessageBase
{
	public Estimate Estimate { get; private set; }

	public EstimateLockCompletedMessage(object sender, Estimate currentEstimate)
		: base(sender)
	{
		Estimate = currentEstimate;
	}
}
