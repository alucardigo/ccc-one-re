using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Services.Messages;

public sealed class EstimateRecomputedMessage : AsyncMessageBase
{
	public short EstimateId { get; private set; }

	public decimal PreviousNetCost { get; private set; }

	public EstimateType EstimateType { get; private set; }

	public EstimateRecomputedMessage(object sender, short estimateId, EstimateType estimateType, decimal previousNetCost)
		: base(sender)
	{
		EstimateType = estimateType;
		PreviousNetCost = previousNetCost;
		EstimateId = estimateId;
	}
}
