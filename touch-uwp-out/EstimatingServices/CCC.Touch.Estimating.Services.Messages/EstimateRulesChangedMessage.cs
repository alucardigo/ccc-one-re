using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Services.Messages;

public sealed class EstimateRulesChangedMessage : AsyncMessageBase
{
	public short EstimateId { get; private set; }

	public EstimateRulesChangedMessage(object sender, short estimateId)
		: base(sender)
	{
		EstimateId = estimateId;
	}
}
