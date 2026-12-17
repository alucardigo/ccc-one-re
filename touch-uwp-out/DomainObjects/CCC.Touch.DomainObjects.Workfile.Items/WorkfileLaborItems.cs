using System.Collections.Generic;
using System.Linq;
using CCC.Touch.DomainObjects.Labor;

namespace CCC.Touch.DomainObjects.Workfile.Items;

public sealed class WorkfileLaborItems : List<WorkfileLabor>
{
	public WorkfileLabor Find(long workfileItemId)
	{
		return Find((WorkfileLabor x) => x.WorkfileItemId == workfileItemId);
	}

	public bool SupplementRateChangeExistsByLaborType(LaborType laborType)
	{
		return (from item in this
			where item.LaborType == laborType && !item.IsAdjustmentItem
			select item.SaleUnitRateAmount).Distinct().ToArray().Length > 1;
	}
}
