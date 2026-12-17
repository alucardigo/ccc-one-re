using System;

namespace CCC.Touch.DomainObjects.EventLog;

public class HistoryEvent : EventBase
{
	public EventAuthor EventAuthor { get; set; }

	public DateTime CreatedDateTime { get; set; }

	public string Description { get; set; }

	public string ItemName { get; set; }
}
