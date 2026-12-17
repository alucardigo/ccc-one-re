using System;
using System.Linq;
using System.Threading.Tasks;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects;
using CCC.Touch.DomainObjects.EstimateCalculator;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Estimating.Utility;
using CCC.Touch.DomainObjects.Insurance;
using CCC.Touch.Estimating.Services;
using CCC.Touch.Estimating.Services.Messages;
using CCC.Touch.Estimating.Views.Workfile.Sections.Contacts;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Diagnostics.Tracing;
using CCC.Touch.Framework.Patterns.IoC;
using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Views.Workfile.Services.EstimatingService;

public sealed class WorkfileEstimateComputationService(IContainer container) : WorkfileServiceBase(container), IWorkfileEstimateComputationService
{
	private DateTime _lastRecomputeDateTime = DateTime.MinValue;

	private IMessengerHub MessengerHub { get; set; }

	private IWorkfileRatesService RatesService { get; set; }

	private IWorkfileVehicleOptionService VehicleOptionService { get; set; }

	private IWorkfileEstimatingService WorkfileEstimatingService { get; set; }

	private IWorkfileMotorChapterService WorkfileMotorChapterService { get; set; }

	private IWorkfileStandardVehicleService WorkfileStandardVehicleService { get; set; }

	public Task RecomputeEstimateAsync(Estimate estimate, EstimateDecorator estimateDecorator, bool signalRecomputedMessage = true)
	{
		initializeServices();
		return recomputeEstimateAsync(estimate, estimateDecorator, signalRecomputedMessage);
	}

	public async Task<ReportEstimateTotals> GetReportTotalsAsync(Estimate estimate)
	{
		initializeServices();
		EstimateDecorator estimateDecorator = WorkfileEstimatingService.GetEstimateDecorator(estimate.EstimateId);
		EstimateComputations estimateComputations = EstimateTotalCalculator.Calculate(await getEstimateTotalCalculatorMetadataAsync(estimate, estimateDecorator));
		return new ReportEstimateTotals(estimateComputations.EstimateReportTotals, estimateComputations.EstimateCalculations);
	}

	public Task RecomputeEstimateAsync(EstimateType estimateType, bool signalRecomputedMessage = true)
	{
		try
		{
			initializeServices();
			Estimate estimate = WorkfileEstimatingService.Estimates.Single((Estimate x) => x.EstimateType == estimateType);
			EstimateDecorator estimateDecorator = WorkfileEstimatingService.GetEstimateDecorator(estimate.EstimateId);
			return recomputeEstimateAsync(estimate, estimateDecorator, signalRecomputedMessage);
		}
		catch (InvalidOperationException ex)
		{
			if (ex.Message.Contains("Container is disposed"))
			{
				Tracer.Warn(ex);
				return Task.FromResult(result: true);
			}
			throw;
		}
	}

	private async Task recomputeEstimateAsync(Estimate estimate, EstimateDecorator estimateDecorator, bool signalRecomputedMessage)
	{
		Guard.RequireIsNotNull(estimate, "estimate");
		Guard.RequireIsNotNull(estimateDecorator, "estimateDecorator");
		EstimateTotalCalculatorMetadata metadata = await getEstimateTotalCalculatorMetadataAsync(estimate, estimateDecorator);
		decimal netCost = estimate.Totals.NetCost;
		EstimateComputations estimateComputations = EstimateTotalCalculator.Calculate(metadata);
		estimate.Totals.Set(estimateComputations.EstimateReportTotals);
		estimate.Calculations.Set(estimateComputations.EstimateCalculations);
		if (signalRecomputedMessage)
		{
			await signalEstimateRecomputedAsync(estimate.EstimateId, estimate.EstimateType, netCost);
		}
	}

	private async Task<EstimateTotalCalculatorMetadata> getEstimateTotalCalculatorMetadataAsync(Estimate estimate, EstimateDecorator estimateDecorator)
	{
		MotorChapterOrigin motorChapterOrigin = MotorChapterOrigin.None;
		IContactDataProvider contactData = Container.Resolve<IContactDataProvider>();
		IInsuranceDataProvider insuranceData = Container.Resolve<IInsuranceDataProvider>();
		IMotorChapterContext motorChapterContext = await WorkfileMotorChapterService.GetMotorChapterContextAsync();
		if (motorChapterContext != null)
		{
			motorChapterOrigin = motorChapterContext.ChapterOrigin;
		}
		EstimateTotalCalculatorMetadata estimateTotalCalculatorMetadata = new EstimateTotalCalculatorMetadata(estimate, estimateDecorator, WorkfileEstimatingService.EstimateRules, RatesService.CurrentRates.RateStruct, WorkfileEstimatingService.Estimates, (EstimateType)WorkfileEstimatingService.LastEstimate.EstimateId);
		if (estimate.VehicleOptions != null)
		{
			estimateTotalCalculatorMetadata.IsTwoTonePaint = estimate.VehicleOptions.Contains("2T");
			estimateTotalCalculatorMetadata.IsTwoStagePaint = estimate.VehicleOptions.Contains("IP");
			estimateTotalCalculatorMetadata.IsThreeStagePaint = estimate.VehicleOptions.Contains("HP");
		}
		estimateTotalCalculatorMetadata.ChapterOrigin = motorChapterOrigin;
		estimateTotalCalculatorMetadata.IsCustomerPayOnly = false;
		estimateTotalCalculatorMetadata.RegionalValue = WorkfileStandardVehicleService.RegionalValue ?? 0m;
		estimateTotalCalculatorMetadata.DeductibleAmount = insuranceData.DeductibleAmount;
		estimateTotalCalculatorMetadata.DeductibleType = (insuranceData.DeductibleType.HasValue ? insuranceData.DeductibleType.Value : ((InsuranceDeductibleType)0));
		estimateTotalCalculatorMetadata.DeductibleCreditAmount = insuranceData.DeductibleCreditAmount;
		estimateTotalCalculatorMetadata.InsuranceAssignmentType = insuranceData.InsuranceAssignmentType;
		estimateTotalCalculatorMetadata.InsuranceCarrierCode = insuranceData.InsuranceCompanyCode;
		estimateTotalCalculatorMetadata.LossType = insuranceData.LossType;
		estimateTotalCalculatorMetadata.ReplacementCostOption = insuranceData.ReplacementCostOption;
		estimateTotalCalculatorMetadata.IsVehicleOwnerInsured = contactData.IsVehicleOwnerInsured;
		estimateTotalCalculatorMetadata.TotalLossThresholdPercent = WorkfileStandardVehicleService.TotalLossThresholdPercent;
		return estimateTotalCalculatorMetadata;
	}

	private void initializeServices()
	{
		if (WorkfileEstimatingService == null)
		{
			MessengerHub = Container.Resolve<IMessengerHub>();
			WorkfileEstimatingService = Container.Resolve<IWorkfileEstimatingService>();
			RatesService = Container.Resolve<IWorkfileRatesService>();
			VehicleOptionService = Container.Resolve<IWorkfileVehicleOptionService>();
			WorkfileMotorChapterService = Container.Resolve<IWorkfileMotorChapterService>();
			WorkfileStandardVehicleService = Container.Resolve<IWorkfileStandardVehicleService>();
		}
	}

	private void assertNoDuplicateCalls()
	{
		_ = DateTime.Now.Subtract(_lastRecomputeDateTime).TotalMilliseconds;
		_ = 200.0;
	}

	private Task signalEstimateRecomputedAsync(short estimateId, EstimateType estimateType, decimal previousNetCost)
	{
		if (Container.IsDisposed)
		{
			return Task.FromResult(result: true);
		}
		return MessengerHub.PublishAsync(new EstimateRecomputedMessage(this, estimateId, estimateType, previousNetCost));
	}
}
