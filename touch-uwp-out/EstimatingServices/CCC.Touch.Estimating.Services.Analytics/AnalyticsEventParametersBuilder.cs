using System;
using System.Collections.Generic;

namespace CCC.Touch.Estimating.Services.Analytics;

public class AnalyticsEventParametersBuilder
{
	private readonly GAEventParameters _parameters;

	private readonly List<AnalyticsEventParameterItemsBuilder> _items = new List<AnalyticsEventParameterItemsBuilder>();

	public AnalyticsEventBuilder Event { get; }

	internal AnalyticsEventParametersBuilder(AnalyticsEventBuilder eventBuilder)
	{
		Event = eventBuilder;
		_parameters = new GAEventParameters();
	}

	public AnalyticsEventParameterItemsBuilder NextItemSet()
	{
		if (_parameters.Values == null || _parameters.Values.Count == 0)
		{
			throw new Exception("At least 1 parameter must exist.");
		}
		AnalyticsEventParameterItemsBuilder analyticsEventParameterItemsBuilder = new AnalyticsEventParameterItemsBuilder();
		_items.Add(analyticsEventParameterItemsBuilder);
		return analyticsEventParameterItemsBuilder;
	}

	public AnalyticsEventParametersBuilder Add(string parameterName, object parameterValue)
	{
		if (_parameters.Values == null)
		{
			_parameters.Values = new Dictionary<string, object>();
		}
		AnalyticsEventBuilderValidation.ValidateValueType(parameterValue);
		_parameters.Values.Add(parameterName, parameterValue);
		return this;
	}

	internal GAEventParameters Build()
	{
		if (_parameters.Values == null)
		{
			return null;
		}
		if (_items.Count > 0)
		{
			_parameters.Items = new List<GAEventParameterItem>();
			foreach (AnalyticsEventParameterItemsBuilder item in _items)
			{
				_parameters.Items.Add(item.Build());
			}
		}
		return _parameters;
	}
}
