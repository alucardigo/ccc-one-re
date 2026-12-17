using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Rates;

public class RateCollection : List<RateItem>
{
	public new void Add(RateItem item)
	{
		base.Add(item);
		Sort(new RateItemComparer());
	}
}
