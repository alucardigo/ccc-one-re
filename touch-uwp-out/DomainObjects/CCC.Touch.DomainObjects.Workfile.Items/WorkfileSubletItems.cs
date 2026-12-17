using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Workfile.Items;

public sealed class WorkfileSubletItems : List<WorkfileSublet>
{
	public WorkfileSublet Find(long workfileItemId)
	{
		return Find((WorkfileSublet x) => x.WorkfileItemId == workfileItemId);
	}
}
