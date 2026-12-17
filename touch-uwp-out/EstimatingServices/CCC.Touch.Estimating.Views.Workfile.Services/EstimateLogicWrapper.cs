using CCC.APD.Estimating;
using CCC.Touch.DomainObjects.Engine;

namespace CCC.Touch.Estimating.Views.Workfile.Services;

internal sealed class EstimateLogicWrapper
{
	internal IEstimate Estimate { get; set; }

	internal MotorLogic MotorLogic { get; set; }

	internal PartCodeLogic PartCodeLogic { get; set; }
}
