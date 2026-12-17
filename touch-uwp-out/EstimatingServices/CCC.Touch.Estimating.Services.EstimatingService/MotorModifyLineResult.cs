using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Estimating.Services.EstimatingService;

public sealed class MotorModifyLineResult
{
	public IEstimateLine EstimateLine { get; private set; }

	public MotorModifyLineResult(IEstimateLine estimateLine)
	{
		Guard.RequireIsNotNull(estimateLine, "estimateLine");
		EstimateLine = estimateLine;
	}
}
