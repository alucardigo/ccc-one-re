namespace CCC.Touch.Estimating.Services.Analytics;

public class AnalyticsEventBuilder
{
	private readonly string _eventName;

	public AnalyticsEventParametersBuilder Parameters { get; }

	private AnalyticsEventBuilder(string eventName)
	{
		_eventName = eventName;
		Parameters = new AnalyticsEventParametersBuilder(this);
	}

	public static AnalyticsEventBuilder New(string eventName)
	{
		return new AnalyticsEventBuilder(eventName);
	}

	public GAEvent Build()
	{
		GAEvent gAEvent = new GAEvent
		{
			Name = _eventName
		};
		GAEventParameters gAEventParameters = Parameters.Build();
		if (gAEventParameters != null)
		{
			gAEvent.Parameters = gAEventParameters;
		}
		return gAEvent;
	}
}
