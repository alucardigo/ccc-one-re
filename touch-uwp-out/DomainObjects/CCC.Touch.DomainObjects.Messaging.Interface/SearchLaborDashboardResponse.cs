using System.Collections.Generic;
using CCC.Touch.DomainObjects.Labor;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class SearchLaborDashboardResponse
{
	public List<ILaborDashboardSearchResult> SearchResults { get; set; }
}
