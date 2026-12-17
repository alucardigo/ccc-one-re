namespace CCC.Touch.DomainObjects.Profiles;

public sealed class PredefinedEventsProfileComponent
{
	public PredefinedEventProfileElementCollection PredefinedEvents { get; set; }

	public PredefinedEventsProfileComponent()
	{
		PredefinedEvents = new PredefinedEventProfileElementCollection();
	}
}
