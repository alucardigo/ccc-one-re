using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Services.Messages;

public sealed class RatesUpdatedMessage : AsyncMessageBase
{
	public EstimateType EffectiveEstimateStage { get; private set; }

	public EstimateType CurrentEstimateStage { get; private set; }

	public RatesUpdateType RatesUpdateType { get; private set; }

	public bool? PdrMatrixChargeTypeChanged { get; private set; }

	public RatesUpdatedMessage(object sender, EstimateType effectiveEstimateStage, EstimateType currentEstimateStage, RatesUpdateType ratesUpdateType, bool? pdrMatrixChargeTypeChanged = null)
		: base(sender)
	{
		EffectiveEstimateStage = effectiveEstimateStage;
		CurrentEstimateStage = currentEstimateStage;
		RatesUpdateType = ratesUpdateType;
		PdrMatrixChargeTypeChanged = pdrMatrixChargeTypeChanged;
	}
}
