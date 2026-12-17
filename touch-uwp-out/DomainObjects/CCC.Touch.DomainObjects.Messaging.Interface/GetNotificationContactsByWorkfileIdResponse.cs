using CCC.Touch.DomainObjects.Contacts;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class GetNotificationContactsByWorkfileIdResponse
{
	public Contact[] Contacts { get; set; }
}
