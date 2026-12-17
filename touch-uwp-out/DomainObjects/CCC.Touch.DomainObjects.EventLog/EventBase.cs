namespace CCC.Touch.DomainObjects.EventLog;

public abstract class EventBase
{
	public string SerializationType
	{
		get
		{
			return GetType().Name;
		}
		set
		{
		}
	}
}
