using System.Collections.Generic;
using CCC.Touch.DomainObjects.Estimating;

namespace CCC.Touch.DomainObjects.Engine;

public interface IEstimate
{
	IEnumerable<IEstimateLine> EstimateLines { get; }

	bool IsDirty { get; }

	void ClearLogicComponents();

	int LogicComponentAdvise(IStdLogic stdLogic);

	void LogicComponentUnadvise(int key);

	void InsertLine(IEstimateLine estimateLine, int groupNumber, string groupDescription, ref int insertPosition);

	void AppendLine(IEstimateLine estimateLine, int groupNumber, string groupDescription, out int insertPosition);

	IEstimateLine ModifyLine(IEstimateLineProperty property);

	IEstimateLine ModifyLine(int lineIndex, int groupNumber, ref IEstimateLineProperty property);

	void DeleteLine(int lineIndex, int groupNumber);

	void DeleteLine(int entryNumber);

	bool CanDeleteLine(IEstimateLine estimateLine, out LineStatus reason);

	bool CanDeleteLine(int lineIndex, int groupNumber, out LineStatus reason);

	bool CanModifyLine(int lineIndex, int groupNumber, ref IEstimateLineProperty property);

	bool CanModifyLine(IEstimateLineProperty property);

	bool CanAddLine(ref int lineIndex, int groupNumber, out LineStatus reason);

	bool CheckInsertPosition(ref int lineIndex, int groupNumber, out LineStatus status);

	IEstimateLine InsertDatabaseLine(IStdDBPart part, EstimateOperationType operation, string groupDescription, int groupNumber, IStdDBLine data, ref int insertPosition);

	void CreateAndInsertLines(int groupNumber, int blockID, int insertPosition, List<IEstimateLineProperty> adds);

	bool PartNumberExists(string oemPartNumber);

	int GetGlobalEntryNumber();

	void SetGlobalEntryNumber(int entryNumber);

	int GetGlobalLineBlockID();

	void SetGlobalLineBlockID(int blockID);

	int GetNextGlobalLineBlockID();

	void RecalcOnOptionChange();

	void InitManualLine(IEstimateLine line);

	IEstimateLine CreateLine();

	void DeleteAllLines();

	int Entries();

	List<IEstimateLine> GetEstimateLines();

	bool TryFindLine(int lineIndex, out IEstimateLine estimateLine);

	bool FindPosition(IEstimateLine estimateLine, out int lineIndex);

	bool FindLineByEntryNumber(int entryNumber, out int lineIndex, out IEstimateLine estimateLine);

	bool TryFindLineByEntryNumber(int entryNumber, out IEstimateLine estimateLine);

	List<int> GetAddedLines(out short lineCount);

	List<int> GetDeletedLines(out short lineCount);

	void ClearAddsDeletesList();

	IEstimate Clone();

	void CopyLines(List<IEstimateLine> other);

	void ResetDirtyFlag();

	bool SetInsertOrder(EstimateSequenceType sequence);

	void AddAnEstimateLine(IEstimateLine line);
}
