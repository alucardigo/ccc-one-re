using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Messages;

public sealed class EstimateDeletedMessage : AsyncMessageBase
{
	public Estimate DeletedEstimate { get; private set; }

	public EstimateDeletedMessage(object sender, Estimate deletedEstimate)
		: base(sender)
	{
		Guard.RequireIsNotNull(deletedEstimate, "estimateToDelete");
		DeletedEstimate = deletedEstimate;
	}
}
