namespace CCC.Touch.DomainObjects.Workfile;

public class DealerManagementRepairOrderLink
{
	public long? Id { get; set; }

	public long RepairOrderId { get; set; }

	public DealerManagementType DealerManagementType { get; set; }

	public DealerManagementRepairOrderLinkStatus ROLinkStatus { get; set; }

	public string LinkStatusMessage { get; set; }
}
