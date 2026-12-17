using System;
using System.Collections.Generic;
using System.Threading.Tasks;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Estimating.Utility;
using CCC.Touch.DomainObjects.Frame;
using CCC.Touch.DomainObjects.Insurance;
using CCC.Touch.DomainObjects.Motor;
using CCC.Touch.DomainObjects.Profiles;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.DomainObjects.RepairMethods;
using CCC.Touch.DomainObjects.Rules;
using CCC.Touch.Estimating.Services.EstimatingService;

namespace CCC.Touch.Estimating.Services;

public interface IWorkfileEstimatingService
{
	Estimate CurrentEstimate { get; }

	Estimate LastEstimate { get; }

	IEnumerable<IEstimateLine> EstimateLines { get; }

	bool EstimateLinesExist { get; }

	IEnumerable<Estimate> Estimates { get; }

	List<BlendRules> BlendRules { get; }

	bool IsChanged { get; }

	RepairFacilityEstimatics EstimatingConfig { get; }

	EstimateRules EstimateRules { get; }

	bool IsFrameSheetLine(IEstimateLineProperty property);

	Task<EstimateComp> GetEstimateCompAsync();

	IEstimateLineProperty CreateLineProperties();

	IEstimateLineProperty CreateLineProperties(IEstimateLine estimateLine, short estimateId);

	Task<EstimateTotals> ComputeLineCostAsync(IEstimateLineProperty estimateLineProperty, Action<IEstimateLine> action);

	Task UpsertChargesAsync(IEnumerable<EstimateOtherCharge> updatedOtherCharges);

	Task UpsertFrameSheetAsync(FrameSheet frameSheet, bool applyToEndEstimate = true);

	Task<MotorInsertLineResult> InsertManualLineAsync(int insertPosition, bool silent = false);

	Task<Dictionary<PartCodeProfileElement, MotorInsertLineResult>> InsertPartCodeLinesAsync(IEnumerable<PartCodeProfileElement> partCodes, int insertPosition, bool insertPartCodes);

	Task<MotorInsertLineResult> InsertLineAsync(IMotorEventPrompts motorEventPrompts, EstimateOperationType operation, GlassData glassData, MotorGroup motorGroup, MotorPart motorPart, int insertPosition, ChargeCategorySubType? chargeCategory = null);

	Task<MotorInsertLineResult> InsertLineAsync(IMotorEventPrompts motorEventPrompts, EstimateOperationType operation, IUpdateEstimateLineProperties updater, MotorGroup motorGroup, MotorPart motorPart, int insertPosition);

	Task<MotorInsertLineResult> InsertLineAsync(IMotorEventPrompts motorEventPrompts, MotorGroup motorGroup, MotorPart motorPart, EstimateLinePdr estimateLinePdr, int insertPosition);

	Task<MotorModifyLineResult> ModifyLineAsync(IEstimateLineProperty estimateLineProperty);

	Task<MotorModifyLineResult> SilentModifyLineAsync(IEstimateLineProperty estimateLineProperty);

	Task<bool> DeleteLineAllowedAsync(IEstimateLine estimateLine);

	Task<bool> UpdateInsertOrderAsync(EstimateSequenceType orderType, short estimateId);

	Task DeleteLineAsync(int entryNumber);

	Task DeleteFrameSheetAsync();

	Task ResetLineLevelDiscountAsync();

	Task ClearEstimateAsync(Estimate estimate);

	Task ClearAllEstimateDataAsync();

	Task DeleteEstimateAsync(Estimate estimate);

	void SetCurrentEstimate(short estimateId);

	Estimate GetEstimate(short estimateId);

	EstimateDecorator GetEstimateDecorator(short estimateId);

	EstimateDecorator GetEstimateDecorator(Estimate estimate);

	Task UpdateEstimateForRuleSourceTypeAsync(EstimateRuleSourceType estimateRuleSourceType);

	Task<Dictionary<EstimateLockLockErrors, string>> DoLockAsync();

	Task<Estimate> CreateSupplementAsync();

	Task<EstimateRestorePoint> CreateEstimateRestorePointAsync(short estimateId);

	Task RestoreEstimateAsync(EstimateRestorePoint restorePoint);

	Task<decimal> ComputeDeductibleAsync(InsuranceDeductibleType deductibleType, decimal deductibleAmount);

	double ComputeTotallossThresholdPercent();

	Task UpdateManagementReportAsync(IEnumerable<Tuple<EstimatePartType, int>> partCounts);

	Task AddBookmarkAsync(long bookmark, MotorGroup group, MotorSubGroup subGroup, RepairMethodData data, string content);

	Task RefreshEstimateForVehicleOptionChangeAsync(short estimateId);

	bool GetOptionChangedAfterEstimateLocked();

	void SetOptionChangedAfterEstimateLocked(bool value);
}
