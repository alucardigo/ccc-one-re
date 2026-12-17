using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Workfile.Items;

public class WorkfileChargeItems : List<WorkfileCharge>
{
	public WorkfileCharge Find(long workfileItemId)
	{
		return Find((WorkfileCharge x) => x.WorkfileItemId == workfileItemId);
	}
}
