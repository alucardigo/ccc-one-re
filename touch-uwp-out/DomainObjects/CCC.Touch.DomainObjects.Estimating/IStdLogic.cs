using System.Collections.Generic;
using CCC.Touch.DomainObjects.Engine;

namespace CCC.Touch.DomainObjects.Estimating;

public interface IStdLogic
{
	IEstimateLine SelectPart(IStdDBPart part, EstimateOperationType operation, IEstimate estimate, string groupDescription, int groupNumber, IStdDBLine itemData, ref int insertPosition);

	void AddEstimateLine(IEstimate estimate, ref int lineIndex);

	void DeleteEstimateLine(IEstimate estimate, IEstimateLine line);

	void ModifyEstimateLine(IEstimate estimate, ref int lineIndex);

	bool CanAddEstimateLine(IEstimate estimate, ref int lineIndex, int groupNumber);

	bool CanDeleteEstimateLine(IEstimate estimate, int lineIndex, int groupNumber, ref LineStatus reason);

	bool CanModifyEstimateLine(IEstimate estimate, int lineIndex, int groupNumber, ref IEstimateLineProperty property);

	void RecalcOnOptionChange(IEstimate estimate);

	void InitManualLine(IEstimateLine line);

	bool IsLogicLine(IEstimateLine line);

	List<int> GetInsertOrderList(EstimateSequenceType sequence);
}
