using System;
using System.Collections.Generic;
using System.Diagnostics;
using System.Linq;
using System.Reactive.Disposables;
using System.Threading.Tasks;
using CCC.Touch.Estimating.Services.Messages;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Diagnostics.Tracing;
using CCC.Touch.Framework.Exceptions;
using CCC.Touch.Framework.Patterns.IoC;
using CCC.Touch.Framework.Patterns.Messaging;
using CCC.Touch.Framework.Threading;
using Newtonsoft.Json;
using Windows.ApplicationModel;
using Windows.Security.ExchangeActiveSyncProvisioning;
using Windows.Storage;
using Windows.Web.Http;
using Windows.Web.Http.Headers;

namespace CCC.Touch.Estimating.Services.Analytics;

public sealed class AnalyticsService : IAnalyticsService
{
	private class TimingEvent : ITimingEvent, IDisposable
	{
		private readonly Action<TimeSpan> _action;

		private readonly Stopwatch _stopwatch;

		private TimeSpan _totalSuspendTime;

		private Stopwatch _suspendStopwatch;

		public readonly List<EventParameter> Parameters = new List<EventParameter>();

		public bool IsCancelled { get; set; }

		public static TimingEvent Create(Action<TimeSpan> action)
		{
			return new TimingEvent(action);
		}

		private TimingEvent(Action<TimeSpan> action)
		{
			_totalSuspendTime = TimeSpan.Zero;
			_action = action;
			_stopwatch = Stopwatch.StartNew();
		}

		public IDisposable Suspend()
		{
			_suspendStopwatch = Stopwatch.StartNew();
			return Disposable.Create(() =>
			{
				_suspendStopwatch.Stop();
				_totalSuspendTime += _suspendStopwatch.Elapsed;
			});
		}

		public void AppendParameter(string name, object value)
		{
			Parameters.Add(new EventParameter(name, value));
		}

		public void Dispose()
		{
			if (!IsCancelled)
			{
				_stopwatch.Stop();
				TimeSpan obj = _stopwatch.Elapsed - _totalSuspendTime;
				_action(obj);
			}
		}
	}

	private readonly Dictionary<string, string> _customDimensions = new Dictionary<string, string>();

	private readonly object _syncRoot = new object();

	private readonly IGlobalSettingsService _globalSettings;

	private bool _hasGoogleAnalyticsEnabled;

	private int _analyticsCount;

	private DateTime? _startTime;

	private string _clientId;

	private DateTime? _lastEngagementTimeSent;

	private DateTime _engagementStartTime = DateTime.Now;

	private TimeSpan _pollingTimeSpan = TimeSpan.FromMinutes(5.0);

	private readonly TimeSpan _resetTimeSpan = TimeSpan.FromMinutes(30.0);

	private readonly string _configPath = "ms-appx:///Resources/analytics.json";

	private AnalyticsConfig _config;

	public AnalyticsService(IContainer container)
	{
		//IL_00de: Unknown result type (might be due to invalid IL or missing references)
		//IL_00e4: Expected Obj, but got Unknown
		//IL_0116: Unknown result type (might be due to invalid IL or missing references)
		//IL_011b: Unknown result type (might be due to invalid IL or missing references)
		_globalSettings = container.Resolve<IGlobalSettingsService>();
		_hasGoogleAnalyticsEnabled = _globalSettings.GetValue("HasGoogleAnalyticsEnabled", defaultValue: true);
		_clientId = getCachedGAClientID() ?? createGAClientID();
		container.Resolve<IMessengerHub>().Subscribe(this, (AnalyticsService service, ReferenceDataUpdatedMessage message) => service.onReferenceDataUpdated(message));
		Task.Run(async () =>
		{
			Tracer.Info("Loading Analytics Config file from : {0}", _configPath);
			_config = JsonConvert.DeserializeObject<AnalyticsConfig>(await FileIO.ReadTextAsync((IStorageFile)(object)(await StorageFile.GetFileFromApplicationUriAsync(new Uri(_configPath)).AsTask<StorageFile>().ConfigureAwait(continueOnCapturedContext: false))).AsTask<string>().ConfigureAwait(continueOnCapturedContext: false));
		}).Wait();
		EasClientDeviceInformation val = new EasClientDeviceInformation();
		SetCustomDimension("system_manufacture", val.SystemManufacturer);
		SetCustomDimension("system_product_name", val.SystemProductName);
		SetCustomDimension("processor_architecture", ((object)Package.Current.Id.Architecture/*cast due to constrained. prefix*/).ToString());
	}

	public void SetCustomDimension(string key, string value)
	{
		_customDimensions[key] = value;
	}

	public ITimingEvent CreateTimingEvent(string categoryName, string eventName, params EventParameter[] parameters)
	{
		TimingEvent timingEvent = null;
		timingEvent = TimingEvent.Create((TimeSpan elapsed) =>
		{
			parameters = appendParameter(parameters, timingEvent?.Parameters.ToArray() ?? new EventParameter[0]);
			sendTiming(elapsed, categoryName, eventName, parameters);
		});
		return timingEvent;
	}

	public void LogPageView(string screenName, params EventParameter[] parameters)
	{
		try
		{
			parameters = appendParameter(parameters, new EventParameter("page_title", screenName));
			sendEvent("page_view", skipInternalAnalytics: false, parameters);
		}
		catch (ArgumentException ex)
		{
			if (ex.StackTrace.Contains("GetRequiredPayloadData"))
			{
				Tracer.Warn(ex);
			}
			else
			{
				Tracer.Error(ex);
			}
		}
		catch (InvalidOperationException ex2)
		{
			if (ex2.StackTrace.Contains("GetRequiredPayloadData"))
			{
				Tracer.Warn(ex2);
			}
			else
			{
				Tracer.Error(ex2);
			}
		}
		catch (Exception ex3)
		{
			Tracer.Error(ex3);
		}
	}

	public void LogEvent(string categoryName, string eventName, params EventParameter[] parameters)
	{
		try
		{
			parameters = appendParameter(parameters, new EventParameter("category", categoryName));
			sendEvent(eventName, skipInternalAnalytics: false, parameters);
		}
		catch (ArgumentException ex)
		{
			if (ex.StackTrace.Contains("GetRequiredPayloadData"))
			{
				Tracer.Warn(ex);
			}
			else
			{
				Tracer.Error(ex);
			}
		}
		catch (InvalidOperationException ex2)
		{
			if (ex2.StackTrace.Contains("GetRequiredPayloadData"))
			{
				Tracer.Warn(ex2);
			}
			else
			{
				Tracer.Error(ex2);
			}
		}
		catch (Exception ex3)
		{
			Tracer.Error(ex3);
		}
	}

	private EventParameter[] appendParameter(EventParameter[] parameters, params EventParameter[] eventParameters)
	{
		Guard.RequireIsNotNull(eventParameters, "eventParameters");
		return eventParameters.Union(parameters ?? new EventParameter[0]).ToArray();
	}

	private void sendTiming(TimeSpan loadTime, string categoryName, string eventName, params EventParameter[] parameters)
	{
		try
		{
			parameters = appendParameter(parameters, new EventParameter("category", categoryName), new EventParameter("total_seconds", loadTime.TotalSeconds));
			sendEvent(eventName, skipInternalAnalytics: false, parameters);
		}
		catch (ArgumentException ex)
		{
			if (ex.StackTrace.Contains("GetRequiredPayloadData"))
			{
				Tracer.Warn(ex);
			}
			else
			{
				Tracer.Error(ex);
			}
		}
		catch (InvalidOperationException ex2)
		{
			if (ex2.StackTrace.Contains("GetRequiredPayloadData"))
			{
				Tracer.Warn(ex2);
			}
			else
			{
				Tracer.Error(ex2);
			}
		}
		catch (Exception ex3)
		{
			Tracer.Error(ex3);
		}
	}

	private async void sendEvent(string eventName, bool skipInternalAnalytics, params EventParameter[] parameters)
	{
		if (!_hasGoogleAnalyticsEnabled)
		{
			Tracer.Info("Google Analytics is not enabled.  Will not send event.");
			return;
		}
		if (!skipInternalAnalytics)
		{
			updateInternalAnalytics();
		}
		GAEventRequest value = createEventRequest(eventName, parameters);
		try
		{
			HttpClient client = new HttpClient();
			try
			{
				Uri uri = new Uri("https://www.google-analytics.com/mp/collect?measurement_id=" + _config.MeasurementId + "&api_secret=" + _config.ApiSecret);
				HttpStringContent val = new HttpStringContent(JsonConvert.SerializeObject(value, new JsonSerializerSettings
				{
					NullValueHandling = NullValueHandling.Ignore
				}));
				val.Headers.put_ContentType(new HttpMediaTypeHeaderValue("application/json"));
				HttpResponseMessage val2 = await client.PostAsync(uri, (IHttpContent)(object)val);
				if (!val2.IsSuccessStatusCode)
				{
					throw ExceptionFactory.Create((int)val2.StatusCode);
				}
				_lastEngagementTimeSent = DateTime.Now;
			}
			finally
			{
				((IDisposable)client)?.Dispose();
			}
		}
		catch (Exception ex)
		{
			Tracer.Error(ex);
		}
	}

	private GAEventRequest createEventRequest(string eventName, EventParameter[] parameters)
	{
		AnalyticsEventBuilder analyticsEventBuilder = AnalyticsEventBuilder.New(eventName);
		EventParameter[] array = parameters ?? new EventParameter[0];
		foreach (EventParameter eventParameter in array)
		{
			AnalyticsEventParametersBuilder analyticsEventParametersBuilder = analyticsEventBuilder.Parameters.Add(eventParameter.Name, eventParameter.Value);
			if ((eventParameter.Items?.Length ?? 0) > 0)
			{
				AnalyticsEventParameterItemsBuilder analyticsEventParameterItemsBuilder = analyticsEventParametersBuilder.NextItemSet();
				EventParameterItem[] items = eventParameter.Items;
				foreach (EventParameterItem eventParameterItem in items)
				{
					analyticsEventParameterItemsBuilder.AddItem(eventParameterItem.Name, eventParameterItem.Value);
				}
			}
		}
		analyticsEventBuilder.Parameters.Add("engagement_time_msec", calculateEngagementTime());
		analyticsEventBuilder.Parameters.Add("timestamp_micros", DateTime.Now.Ticks);
		GAEventRequest gAEventRequest = new GAEventRequest
		{
			ClientId = _clientId.ToString(),
			TimeStamp = DateTime.Now.Ticks
		};
		gAEventRequest.Events.Add(analyticsEventBuilder.Build());
		if (_customDimensions.Count > 0)
		{
			gAEventRequest.UserProperties = new GAUserProperties();
			foreach (KeyValuePair<string, string> customDimension in _customDimensions)
			{
				gAEventRequest.UserProperties.Add(customDimension.Key, new GAUserProperty
				{
					Value = customDimension.Value
				});
			}
		}
		return gAEventRequest;
	}

	private string createGAClientID()
	{
		Random random = new Random();
		byte[] array = new byte[8];
		random.NextBytes(array);
		int num = Math.Abs(BitConverter.ToInt32(array, 0));
		long num2 = (long)DateTime.Now.ToUniversalTime().Subtract(new DateTime(1970, 1, 1)).TotalSeconds;
		string text = string.Format("GA1.1.{0}.{1}", new object[2] { num, num2 });
		_globalSettings.SetValue("GoogleAnalyticsClientID", text);
		return text;
	}

	private string getCachedGAClientID()
	{
		return _globalSettings.GetValue<string>("GoogleAnalyticsClientID");
	}

	private long calculateEngagementTime()
	{
		TimeSpan timeSpan = DateTime.Now - _engagementStartTime;
		if (_lastEngagementTimeSent.HasValue)
		{
			timeSpan = _lastEngagementTimeSent.Value - _engagementStartTime;
		}
		return Math.Abs(Convert.ToInt64(timeSpan.TotalMilliseconds));
	}

	private void updateInternalAnalytics()
	{
		lock (_syncRoot)
		{
			if (!_startTime.HasValue)
			{
				resetInternalAnalytics();
				return;
			}
			DateTime now = DateTime.Now;
			DateTime? dateTime = _startTime + _resetTimeSpan;
			if (now > dateTime)
			{
				resetInternalAnalytics();
				return;
			}
			now = DateTime.Now;
			DateTime? dateTime2 = _startTime + _pollingTimeSpan;
			if (now > dateTime2)
			{
				double num = (DateTime.Now - _startTime.Value).TotalMinutes / _pollingTimeSpan.TotalMinutes;
				double num2 = (double)_analyticsCount / num;
				List<EventParameter> list = new List<EventParameter>();
				list.Add(new EventParameter("category", "internal_analytics"));
				list.Add(new EventParameter("polling_duration_minutes", _pollingTimeSpan.TotalMinutes));
				list.Add(new EventParameter("total_count", num2));
				sendEvent("analytics_call_count", skipInternalAnalytics: true, list.ToArray());
				resetInternalAnalytics();
			}
			else
			{
				_analyticsCount++;
			}
		}
	}

	private void resetInternalAnalytics()
	{
		_analyticsCount = 0;
		_startTime = DateTime.Now;
	}

	private Task onReferenceDataUpdated(ReferenceDataUpdatedMessage message)
	{
		_hasGoogleAnalyticsEnabled = _globalSettings.GetValue("HasGoogleAnalyticsEnabled", defaultValue: false);
		return TaskResult.Complete;
	}
}
