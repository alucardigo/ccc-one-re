namespace CCC.Touch.DomainObjects.EventLog;

public class PredefinedEvent : EventBase
{
	public EventOriginType Origin { get; set; }

	public string Code { get; set; }

	public string Description { get; set; }

	public long Sequence { get; set; }

	public bool IsMandatory { get; set; }

	public bool IsRoutable { get; set; }
}
