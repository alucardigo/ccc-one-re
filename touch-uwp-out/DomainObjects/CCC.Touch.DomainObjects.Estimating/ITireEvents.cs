using CCC.Touch.DomainObjects.Engine;

namespace CCC.Touch.DomainObjects.Estimating;

public interface ITireEvents
{
	void OnCheckLineStatus(int insertPosition, LineStatus reason, ref int newPosition, out bool cancelOperation);

	void OnUpdateApplicationLineData(ref IEstimateLine estimateLine);

	void OnUpdateApplicationLineProperty(ref IEstimateLineProperty estimateLineProperty);

	void OnPostCheck(IStdDBPart part, ref IEstimateLineProperty estimateLineProperty, out bool cancelOperation);
}
