using System;

namespace CCC.Touch.DomainObjects.EventLog;

public class ClaimEvent : EventBase
{
	public string Code { get; set; }

	public string Description { get; set; }

	public string Note { get; set; }

	public EventOriginType Origin { get; set; }

	public EventType Type { get; set; }

	public DateTime? CreatedTime { get; set; }

	public DateTime? CreatedTimeUtc { get; set; }

	public DateTime? ManualTime { get; set; }

	public DateTime? ManualTimeUtc { get; set; }

	public DateTime? LastUpdateTime { get; set; }

	public DateTime? LastUpdateTimeUtc { get; set; }

	public EventAuthor EventAuthor { get; set; }

	public bool Active { get; set; }
}
