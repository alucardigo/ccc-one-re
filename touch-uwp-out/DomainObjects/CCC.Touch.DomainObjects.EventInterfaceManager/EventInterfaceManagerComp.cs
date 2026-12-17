using System;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects.EventInterfaceManager;

public class EventInterfaceManagerComp
{
	public Guid ClientID { get; set; }

	public TrackableFlag TrackingFlag { get; set; }

	public int? RoutedEventCount { get; set; }

	public EventInterfaceManagerComp()
	{
		ClientID = Guid.NewGuid();
	}
}
