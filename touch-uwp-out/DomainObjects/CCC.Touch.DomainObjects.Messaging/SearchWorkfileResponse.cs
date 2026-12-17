using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Messaging;

public sealed class SearchWorkfileResponse
{
	public List<WorkfileSearchResult> SearchResults { get; set; }

	public SearchWorkfileResponse()
	{
		SearchResults = new List<WorkfileSearchResult>();
	}
}
