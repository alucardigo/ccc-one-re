using System.Collections.Generic;

namespace CCC.Core.DomainObjects;

public class SopRegionSearchResult
{
	private int _totalCount;

	private readonly List<SopRegion> _sops = new List<SopRegion>();

	public List<SopRegion> SopRegions => _sops;

	public int TotalCount => _totalCount;

	public SopRegionSearchResult(int totalCount, IEnumerable<SopRegion> sops)
	{
		_totalCount = totalCount;
		_sops.AddRange(sops);
	}
}
