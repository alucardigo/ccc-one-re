using System.Collections.Generic;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Estimating.Utility;
using CCC.Touch.DomainObjects.Insurance;
using CCC.Touch.DomainObjects.Loss;
using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.DomainObjects.Rules;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.EstimateCalculator;

public sealed class EstimateTotalCalculatorMetadata
{
	public EstimateType LastEstimateId { get; private set; }

	public Estimate Estimate { get; private set; }

	public EstimateDecorator EstimateLogic { get; private set; }

	public EstimateRules EstimateRules { get; private set; }

	public RateStruct RateStruct { get; private set; }

	public IEnumerable<Estimate> Estimates { get; private set; }

	public decimal? TotalLossThresholdPercent { get; set; }

	public bool IsCustomerPayOnly { get; set; }

	public bool IsTwoStagePaint { get; set; }

	public bool IsThreeStagePaint { get; set; }

	public bool IsTwoTonePaint { get; set; }

	public MotorChapterOrigin ChapterOrigin { get; set; }

	public decimal RegionalValue { get; set; }

	public bool IsVehicleOwnerInsured { get; set; }

	public decimal? DeductibleAmount { get; set; }

	public decimal? DeductibleCreditAmount { get; set; }

	public InsuranceDeductibleType DeductibleType { get; set; }

	public LossType? LossType { get; set; }

	public bool? ReplacementCostOption { get; set; }

	public AssignmentType InsuranceAssignmentType { get; set; }

	public string InsuranceCarrierCode { get; set; }

	public EstimateTotalCalculatorMetadata(Estimate estimate, EstimateDecorator estimateLogic, EstimateRules estimateRules, RateStruct rateStruct, IEnumerable<Estimate> estimates, EstimateType lastEstimateId)
	{
		Guard.RequireIsNotNull(estimate, "estimate");
		Estimate = estimate;
		Guard.RequireIsNotNull(estimateLogic, "estimateLogic");
		EstimateLogic = estimateLogic;
		Guard.RequireIsNotNull(estimateRules, "estimateRules");
		EstimateRules = estimateRules;
		Guard.RequireIsNotNull(rateStruct, "rateStruct");
		RateStruct = rateStruct;
		Guard.RequireIsNotNull(estimates, "estimates");
		Estimates = estimates;
		LastEstimateId = lastEstimateId;
	}
}
