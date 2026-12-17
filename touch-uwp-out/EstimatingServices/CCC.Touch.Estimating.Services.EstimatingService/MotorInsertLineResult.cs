using CCC.Touch.DomainObjects.Engine;

namespace CCC.Touch.Estimating.Services.EstimatingService;

public sealed class MotorInsertLineResult
{
	public bool IsLineAdded { get; private set; }

	public int InsertPosition { get; private set; }

	public IEstimateLine EstimateLine { get; private set; }

	public MotorInsertLineResult(int insertPosition, IEstimateLine estimateLine)
	{
		InsertPosition = insertPosition;
		IsLineAdded = estimateLine != null;
		EstimateLine = estimateLine;
	}
}
