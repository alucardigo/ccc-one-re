using CCC.Touch.DomainObjects.Workfile;

namespace CCC.Touch.DomainObjects;

public sealed class GetDealerManagementRepairOrderLinkRequest
{
	public long RepairOrderId { get; set; }

	public DealerManagementType DealerManagementType { get; set; }
}
