using System;
using System.Collections.Generic;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects.ReferenceData.Bundle;

namespace CCC.Touch.DomainObjects.Engine;

public interface IMotorDataStorageProxy
{
	bool HasRepairMethods { get; }

	bool IsMotorChapterLoaded { get; }

	IEnumerable<MotorGroup> Groups { get; }

	IEnumerable<MotorSubGroup> SubGroups { get; }

	IEnumerable<MotorPart> Parts { get; }

	IEnumerable<MotorCva> CvaList { get; }

	List<MotorPart> GetPartsByGroup(short[] groupIds);

	List<MotorPart> GetParts(short groupID, short subGroupID, short componentId, short? attachmentId, string locationId, string positionId);

	List<MotorPart> GetPartsByAssembly(HashSet<int> assemblyIds);

	DateTime GetChapterDate();

	byte GetChapterVersion();

	List<MotorOperation> GetOperationsForOperationID(string operationType, short operationPrimaryID, short groupID, short subGroupID, string leftRight, short operationHours);

	List<MotorOperation> GetOperations(string operationType, int operationPrimaryID, short? operationRelatedID = null);

	List<MotorOperation> GetOperations(string operationType, short groupId, int operationPrimaryID, short? operationRelatedID = null);

	List<MotorOperation> GetOperations(short groupId, int operationPrimaryId, short? operationRelatedId = null);

	List<MotorPPage> GetPpages(int operationPrimaryID, short? operationRelatedID, short groupID, short subGroupID, string operationType, string leftRight, string postionID);

	List<MotorPPage> GetPpagesForID(int ppageID);

	List<MotorCva> GetCVAs(string operationType, int primaryID, short? relatedID, short groupID, short subGroupID, string leftRight, string postionID);

	List<MotorOverlap> GetBodyOverlaps();

	bool ArePanelsAdjancent(short overlapIndex1, short overlapIndex2);

	string GetVehicleOptions();

	bool IsOptionSelected(string optionCode);

	bool IsValidYear(short modelYearBegin, short modelYearEnd);

	bool IsValidModelCode(int compressedCode);

	bool IsValidEngineCode(int compressedCode);

	bool IsValidMakeCode(short compressedCode);

	short GetClearCoatCap();

	RefinishStagesData GetRefinishStagesInfo();

	PaintOverlapDeduction GetPOLDeductionInfo();

	List<StandardGroupSequence> GetStandardGroupSequence();
}
