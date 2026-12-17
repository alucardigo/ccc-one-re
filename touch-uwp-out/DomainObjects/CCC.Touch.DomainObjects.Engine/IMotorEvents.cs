using System.Collections.Generic;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects.Estimating;

namespace CCC.Touch.DomainObjects.Engine;

public interface IMotorEvents
{
	bool OnNoRITime(int defaultHours, out bool defaultRRTime);

	bool OnCheckRI(List<PromptInfo> entries, out int indexNumber);

	bool OnCheckMultipleSections(List<PromptInfo> entries, out int indexNumber);

	bool OnCheckDrillTime(out bool forNewPanel);

	bool OnCheckRearBumperRI(decimal curRITime, List<PromptInfo> entries, out int indexNumber);

	bool OnCheckBackGlassRI(decimal curRITime, List<PromptInfo> entries, out int indexNumber);

	bool OnCheckLaborAdds(List<PromptInfo> entries, out List<int> selectedIndexes);

	bool OnPostCheck(IStdDBPart part, ref IEstimateLineProperty property, ref List<IEstimateLineProperty> adds);

	bool OnNoSectionTime();

	bool OnCheckLineStatus(int position, LineStatus reason, ref int newPosition);

	bool OnAddForEdging(IEstimateLineProperty property, out bool add, out bool withClearCoat);

	bool OnAddForLockPillar(IEstimateLineProperty property, out bool add, out bool withClearCoat);

	bool OnAddForInside(IEstimateLineProperty property, out bool add, out bool withClearCoat);

	bool OnAddforUnderside(IEstimateLineProperty property, bool onlyComplete, out bool add, out bool withClearCoat, out bool usePerimeter);

	bool OnAddTwoTone(out bool add);

	void OnAssemblyPartExist();

	bool OnBumperRefOffCar(out bool refinishOffCar);

	bool OnCheckCVA(CvaCheckType type, int reconditionRecoreType, out bool result);

	bool OnCheckReconditioned(string partDescription, out bool apply, ref IEstimateLineProperty property);

	void OnClearCoatRecalc(bool overCap, int totalClearCoatHours);

	bool OnDoPaintLogic();

	bool OnDuplicatePartFound(MotorPart part, DuplicatePartCheckType duplicate);

	decimal OnGetClearCoatCap();

	bool OnMisMatchVehicle(bool yearMismatch, bool makeMismatch, bool modelMismatch, bool engineMismatch, bool optionsMismatch);

	bool OnOptionalRefinish(IEstimateLineProperty property, out bool refinish);

	bool OnReplaceAssemblyPart(decimal cost, out bool result);

	bool OnCheckPartLocation(EstimateLocationType locationType, out EstimateLocationIndicator locationID, ref IEstimateLineProperty property);

	bool OnSelectNewAssemblyPart(List<PromptInfo> entries, decimal totalCost, out int indexNumber);

	bool OnCheckAltDatabase(MotorPart motorPart, ref IEstimateLineProperty property, ref EstimatePartType partType, out List<IStdDBProperty> stdDbProperties, out List<IEstimateLineProperty> estLineProperties);

	void OnUpdateApplicationLineData(ref IEstimateLine estimateLine);

	void OnUpdateApplicationLineProperty(ref IEstimateLineProperty estimateLineProperty);

	int GetReconditionRecoreType();

	void OnGetBlendPercentages(out int percentageClearCoat, out int percentageThreeStage);

	BlendRules OnGetBlendRules();
}
