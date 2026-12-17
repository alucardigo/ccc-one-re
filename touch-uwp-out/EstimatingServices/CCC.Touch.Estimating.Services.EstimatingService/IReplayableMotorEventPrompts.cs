using System.Collections.Generic;
using System.Runtime.CompilerServices;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Rates;

namespace CCC.Touch.Estimating.Services.EstimatingService;

public interface IReplayableMotorEventPrompts : IMotorEventPrompts, IRepairVsReplacePrompt
{
	void VerifyAction(string actionDescription, PromptResult promptResult, [CallerMemberName] string methodName = null);

	void SelectOverlapTime(IEnumerable<PromptInfo> entries, GenericPromptResult<int> promptResult, [CallerMemberName] string methodName = null);

	void CheckDrillTime(GenericPromptResult<bool> promptResult, [CallerMemberName] string methodName = null);

	void CheckNoRiTime(GenericPromptResult<bool> promptResult, [CallerMemberName] string methodName = null);

	void CheckRiTime(IEnumerable<PromptInfo> entries, GenericPromptResult<int> promptResult, [CallerMemberName] string methodName = null);

	void CheckReplaceManual(GenericPromptResult<IEstimateLineProperty, EstimatePartType> promptResult, [CallerMemberName] string methodName = null);

	void SelectSectionTime(IEnumerable<PromptInfo> entries, GenericPromptResult<int> promptResult, [CallerMemberName] string methodName = null);

	void SelectOverlapRiTime(IEnumerable<PromptInfo> entries, GenericPromptResult<int> selectionpromptResult, [CallerMemberName] string methodName = null);

	void CheckLaborAdds(IEnumerable<PromptInfo> entries, GenericPromptResult<IEnumerable<int>> selectionpromptResult, [CallerMemberName] string methodName = null);

	void CheckRecycledLaborAdds(GenericPromptResult<IEnumerable<IEstimateLineProperty>> promptResult, [CallerMemberName] string methodName = null);

	void GetLineInsertPosition(GenericPromptResult<int> insertPositionResult, [CallerMemberName] string methodName = null);

	void CheckAddForEdging(GenericPromptResult<AddOnLineResult> promptResult, [CallerMemberName] string methodName = null);

	void CheckAddForUnderside(GenericPromptResult<AddOnLineResult> promptResult, [CallerMemberName] string methodName = null);

	void CheckAddForPerimeterUnderside(GenericPromptResult<AddOnLineResult> promptResult, [CallerMemberName] string methodName = null);

	void CheckAddTwoTone(GenericPromptResult<bool> promptResult, [CallerMemberName] string methodName = null);

	void CheckAddForLockPillar(GenericPromptResult<AddOnLineResult> promptResult, [CallerMemberName] string methodName = null);

	void CheckAddForInside(GenericPromptResult<AddOnLineResult> promptResult, [CallerMemberName] string methodName = null);

	void CheckRefinishBumperOffVehicle(bool p, GenericPromptResult<bool> promptResult, [CallerMemberName] string methodName = null);

	void CheckCva(GenericPromptResult<bool> promptResult, [CallerMemberName] string methodName = null);

	void QueryLeftRightPartLocation(EstimateLocationType locationType, GenericPromptResult<EstimateLocationIndicator> promptResult, [CallerMemberName] string methodName = null);

	void NotifyVehicleMismatch(bool yearMismatch, bool makeMismatch, bool modelMismatch, bool engineMismatch, bool optionsMismatch, PromptResult promptResult, [CallerMemberName] string methodName = null);

	void QueryRefinishPart(GenericPromptResult<bool> promptResult, [CallerMemberName] string methodName = null, string message = null);

	void SelectAssembly(decimal totalCost, IEnumerable<PromptInfo> entries, GenericPromptResult<int> promptResult, [CallerMemberName] string methodName = null);

	void QueryReplaceAssemblyPart(decimal cost, GenericPromptResult<bool> promptResult, [CallerMemberName] string methodName = null);

	void CheckAddDuplicatePart(DuplicatePartCheckType duplicate, string description, PromptResult promptResult, [CallerMemberName] string methodName = null);

	void SelectRepairTime(bool isRefinishHidden, GenericPromptResult<int, int, ChargeCategorySubType> promptResult, [CallerMemberName] string methodName = null);

	void SelectRiTime(bool isRefinishHidden, GenericPromptResult<int, int, ChargeCategorySubType> promptResult, [CallerMemberName] string methodName = null);

	void SelectSubletInformation(GenericPromptResult<decimal, ChargeCategorySubType> promptResult, [CallerMemberName] string methodName = null);

	void SelectPriceInformation(GenericPromptResult<decimal, ChargeCategorySubType> promptResult, [CallerMemberName] string methodName = null);

	void SelectPartInformation(GenericPromptResult<decimal, ChargeCategorySubType, EstimatePartType> promptResult, [CallerMemberName] string methodName = null);

	void QueryDiscontinuedPart(GenericPromptResult<bool> promptResult, [CallerMemberName] string methodName = null);
}
