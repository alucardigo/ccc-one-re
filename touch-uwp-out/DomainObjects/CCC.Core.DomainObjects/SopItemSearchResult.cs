using System.Collections.Generic;

namespace CCC.Core.DomainObjects;

public class SopItemSearchResult
{
	public int TotalCount;

	public readonly List<SopItem> SopItems = new List<SopItem>();

	public SopItemSearchResult(int totalCount, IEnumerable<SopItem> sopItems)
	{
		TotalCount = totalCount;
		SopItems.AddRange(sopItems);
	}
}
