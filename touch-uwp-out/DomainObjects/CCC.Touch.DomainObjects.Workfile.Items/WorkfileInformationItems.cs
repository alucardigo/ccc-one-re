using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Workfile.Items;

public sealed class WorkfileInformationItems : List<WorkfileInformation>
{
	public WorkfileInformation Find(long workfileItemId)
	{
		return Find((WorkfileInformation x) => x.WorkfileItemId == workfileItemId);
	}
}
