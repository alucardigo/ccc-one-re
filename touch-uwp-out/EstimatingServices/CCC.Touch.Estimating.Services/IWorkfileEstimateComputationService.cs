using System.Threading.Tasks;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Estimating.Utility;

namespace CCC.Touch.Estimating.Services;

public interface IWorkfileEstimateComputationService
{
	Task RecomputeEstimateAsync(EstimateType estimateId, bool signalRecomputedMessage = true);

	Task RecomputeEstimateAsync(Estimate estimate, EstimateDecorator estimateDecorator, bool signalRecomputedMessage = true);

	Task<ReportEstimateTotals> GetReportTotalsAsync(Estimate estimate);
}
