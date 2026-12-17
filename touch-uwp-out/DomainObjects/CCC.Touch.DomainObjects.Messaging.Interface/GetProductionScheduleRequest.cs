using CCC.Touch.DomainObjects.ProdSchedule;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class GetProductionScheduleRequest
{
	public ProductionScheduleSearchCriteria SearchCriteria { get; set; }
}
