using CCC.Touch.DomainObjects.Notifications;

namespace CCC.Touch.DomainObjects.Workfile;

public class SendEstimateRequest
{
	public string CustomerName { get; set; }

	public long RepairOrderId { get; set; }

	public int RepairFacilityId { get; set; }

	public string DeliveryDestination { get; set; }

	public NotificationType NotificationType { get; set; }
}
