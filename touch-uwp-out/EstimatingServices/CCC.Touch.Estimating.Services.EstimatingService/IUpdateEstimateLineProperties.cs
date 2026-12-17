using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating;

namespace CCC.Touch.Estimating.Services.EstimatingService;

public interface IUpdateEstimateLineProperties
{
	EstimatePartType GetPartType();

	void UpdateOriginalValues(IEstimateLineProperty estimateLineProperties);

	void UpdateEstimateLineProperties(IEstimateLineProperty estimateLineProperties);

	void UpdateDescription(IEstimateLineProperty property);
}
