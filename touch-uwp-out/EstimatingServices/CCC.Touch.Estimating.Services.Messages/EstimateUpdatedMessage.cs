using System.Collections.Generic;
using System.Linq;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Services.Messages;

public sealed class EstimateUpdatedMessage : AsyncMessageBase
{
	public EstimateTotals EstimateTotals { get; private set; }

	public IEnumerable<IEstimateLine> EstimateLines { get; private set; }

	public IEnumerable<EstimateOtherCharge> OtherCharges { get; private set; }

	public EstimateState State { get; private set; }

	public short EstimateId { get; private set; }

	public EstimateUpdatedMessage(object sender, EstimateTotals estimateTotals, IEnumerable<IEstimateLine> estimateLines, IEnumerable<EstimateOtherCharge> otherCharges, EstimateState state, short estimateId)
		: base(sender)
	{
		Guard.RequireIsNotNull(estimateTotals, "estimateTotals");
		EstimateTotals = estimateTotals;
		Guard.RequireIsNotNull(estimateLines, "estimateLines");
		EstimateLines = estimateLines.ToList();
		Guard.RequireIsNotNull(otherCharges, "otherCharges");
		OtherCharges = otherCharges.ToList();
		State = state;
		EstimateId = estimateId;
	}
}
