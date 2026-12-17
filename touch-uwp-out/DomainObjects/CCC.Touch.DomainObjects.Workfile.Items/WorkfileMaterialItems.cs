using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Workfile.Items;

public sealed class WorkfileMaterialItems : List<WorkfileMaterial>
{
	public WorkfileMaterial Find(long workfileItemId)
	{
		return Find((WorkfileMaterial x) => x.WorkfileItemId == workfileItemId);
	}
}
