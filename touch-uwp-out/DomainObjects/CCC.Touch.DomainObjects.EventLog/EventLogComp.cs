using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.EventLog;

public class EventLogComp
{
	public List<ClaimEvent> ClaimEvents { get; set; }

	public List<PredefinedEvent> PredefinedEvents { get; set; }

	public EventLogComp()
	{
		ClaimEvents = new List<ClaimEvent>();
		PredefinedEvents = new List<PredefinedEvent>();
	}
}
