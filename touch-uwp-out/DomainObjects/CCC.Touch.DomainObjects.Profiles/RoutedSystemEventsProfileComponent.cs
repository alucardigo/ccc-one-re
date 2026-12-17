namespace CCC.Touch.DomainObjects.Profiles;

public sealed class RoutedSystemEventsProfileComponent
{
	public RoutedSystemEventProfileElementCollection RoutedSystemEvents { get; set; }

	public RoutedSystemEventsProfileComponent()
	{
		RoutedSystemEvents = new RoutedSystemEventProfileElementCollection();
	}
}
