using CCC.Touch.DomainObjects.Dashboard;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class SearchLaborDashboardRequest
{
	public LaborDashboardType DashboardType { get; set; }

	public DashboardSearchCriteria SearchCriteria { get; set; }
}
