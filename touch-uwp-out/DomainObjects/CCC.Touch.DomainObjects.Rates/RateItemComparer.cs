using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Rates;

public class RateItemComparer : IComparer<RateItem>
{
	public int Compare(RateItem item1, RateItem item2)
	{
		if (item1 == null && item2 == null)
		{
			return 0;
		}
		if (item1 == null)
		{
			return -1;
		}
		if (item2 == null)
		{
			return 1;
		}
		if (item1.OriginalStage > item2.OriginalStage)
		{
			return 1;
		}
		if (item1.OriginalStage == item2.OriginalStage)
		{
			if (item1.EffectiveStage == item2.EffectiveStage)
			{
				return 0;
			}
			if (item1.EffectiveStage > item2.EffectiveStage)
			{
				return 1;
			}
		}
		return -1;
	}
}
