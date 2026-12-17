using System.Collections.Generic;

namespace CCC.Core.DomainObjects;

public class SopSearchResult
{
	public readonly List<Sop> Sops = new List<Sop>();

	public int TotalCount { get; set; }

	public SopSearchResult(int totalCount, IEnumerable<Sop> sops)
	{
		TotalCount = totalCount;
		Sops.AddRange(sops);
	}
}
