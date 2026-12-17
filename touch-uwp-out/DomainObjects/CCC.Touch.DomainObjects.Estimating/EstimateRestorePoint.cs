using CCC.Touch.DomainObjects.Engine;

namespace CCC.Touch.DomainObjects.Estimating;

public class EstimateRestorePoint
{
	private IEstimate _estimate;

	private short _estimateId;

	public short EstimateId => _estimateId;

	public IEstimate Estimate => _estimate;

	public EstimateRestorePoint(short estimateId, IEstimate estimate)
	{
		_estimateId = estimateId;
		_estimate = estimate;
	}
}
