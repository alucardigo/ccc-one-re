using CCC.Touch.Estimating.Services.Analytics;

namespace CCC.Touch.Estimating.Services;

public interface IAnalyticsService
{
	void SetCustomDimension(string key, string value);

	ITimingEvent CreateTimingEvent(string categoryName, string eventName, params EventParameter[] parameters);

	void LogPageView(string screenName, params EventParameter[] parameters);

	void LogEvent(string categoryName, string eventName, params EventParameter[] parameters);
}
