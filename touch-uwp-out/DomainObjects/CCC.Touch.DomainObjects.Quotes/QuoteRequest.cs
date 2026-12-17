using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Quotes;

public class QuoteRequest
{
	public IEstimateLine EstimateLine { get; private set; }

	public MotorPart MotorPart { get; private set; }

	public QuoteRequest(IEstimateLine estimateLine, MotorPart motorPart)
	{
		Guard.RequireIsNotNull(estimateLine, "estimateLine");
		EstimateLine = estimateLine;
		Guard.RequireIsNotNull(motorPart, "motorPart");
		MotorPart = motorPart;
	}
}
