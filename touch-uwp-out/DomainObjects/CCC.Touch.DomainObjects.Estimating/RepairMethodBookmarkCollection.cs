using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Estimating;

public sealed class RepairMethodBookmarkCollection : List<RepairMethodBookmark>
{
	public RepairMethodBookmarkCollection()
	{
	}

	public RepairMethodBookmarkCollection(IEnumerable<RepairMethodBookmark> values)
		: base(values)
	{
	}
}
