using CCC.Touch.DomainObjects.Estimating;

namespace CCC.Touch.DomainObjects.Workfile.Items;

public class WorkfileCharge : WorkfileItemBase
{
	public ChargeType ChargeType { get; set; }

	public bool IsCustomerCredit => ChargeType == ChargeType.AA;

	public WorkfileCharge()
		: base(WorkfileItemType.Charge)
	{
	}
}
