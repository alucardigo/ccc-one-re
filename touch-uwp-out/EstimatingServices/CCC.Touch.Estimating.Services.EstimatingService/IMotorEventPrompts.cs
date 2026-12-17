using System.Collections.Generic;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Rates;

namespace CCC.Touch.Estimating.Services.EstimatingService;

public interface IMotorEventPrompts : IRepairVsReplacePrompt
{
	void VerifyAction(string actionDescription, PromptResult promptResult);

	void SelectOverlapTime(IEnumerable<PromptInfo> entries, GenericPromptResult<int> promptResult);

	void CheckDrillTime(GenericPromptResult<bool> promptResult);

	void CheckNoRiTime(GenericPromptResult<bool> promptResult);

	void CheckRiTime(IEnumerable<PromptInfo> entries, GenericPromptResult<int> promptResult);

	void CheckReplaceManual(GenericPromptResult<IEstimateLineProperty, EstimatePartType> promptResult);

	void SelectSectionTime(IEnumerable<PromptInfo> entries, GenericPromptResult<int> promptResult);

	void SelectOverlapRiTime(IEnumerable<PromptInfo> entries, GenericPromptResult<int> selectionPromptResult);

	void CheckLaborAdds(IEnumerable<PromptInfo> entries, GenericPromptResult<IEnumerable<int>> selectionPromptResult);

	void CheckRecycledLaborAdds(GenericPromptResult<IEnumerable<IEstimateLineProperty>> promptResults);

	void GetLineInsertPosition(GenericPromptResult<int> insertPositionResult);

	void CheckAddForEdging(GenericPromptResult<AddOnLineResult> promptResult);

	void CheckAddForUnderside(GenericPromptResult<AddOnLineResult> promptResult);

	void CheckAddForPerimeterUnderside(GenericPromptResult<AddOnLineResult> promptResult);

	void CheckAddTwoTone(GenericPromptResult<bool> promptResult);

	void CheckAddForLockPillar(GenericPromptResult<AddOnLineResult> promptResult);

	void CheckAddForInside(GenericPromptResult<AddOnLineResult> promptResult);

	void NotifyAssemblyPartExist();

	void CheckRefinishBumperOffVehicle(bool p, GenericPromptResult<bool> promptResult);

	void CheckCva(GenericPromptResult<bool> promptResult);

	void QueryLeftRightPartLocation(EstimateLocationType locationType, GenericPromptResult<EstimateLocationIndicator> promptResult);

	void NotifyVehicleMismatch(bool yearMismatch, bool makeMismatch, bool modelMismatch, bool engineMismatch, bool optionsMismatch, PromptResult promptResult);

	void QueryRefinishPart(GenericPromptResult<bool> promptResult, string message = null);

	void SelectAssembly(decimal totalCost, IEnumerable<PromptInfo> entries, GenericPromptResult<int> promptResult);

	void QueryReplaceAssemblyPart(decimal cost, GenericPromptResult<bool> promptResult);

	void CheckAddDuplicatePart(DuplicatePartCheckType duplicate, string description, PromptResult promptResult);

	void SelectRepairTime(bool isRefinishHidden, GenericPromptResult<int, int, ChargeCategorySubType> promptResult);

	void SelectRiTime(bool isRefinishHidden, GenericPromptResult<int, int, ChargeCategorySubType> promptResult);

	void SelectRefinishTime(GenericPromptResult<int> promptResult);

	void SelectSubletInformation(GenericPromptResult<decimal, ChargeCategorySubType> promptResult);

	void SelectPriceInformation(GenericPromptResult<decimal, ChargeCategorySubType> promptResult);

	void SelectPartInformation(GenericPromptResult<decimal, ChargeCategorySubType, EstimatePartType> promptResult);

	void QueryDiscontinuedPart(GenericPromptResult<bool> promptResult);

	void CheckLineNotes(GenericPromptResult<string> promptResult);
}
