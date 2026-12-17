using System.Collections.Generic;

namespace CCC.Touch.Estimating.Services.Analytics;

public class AnalyticsEventParameterItemsBuilder
{
	private readonly GAEventParameterItem _items;

	internal AnalyticsEventParameterItemsBuilder()
	{
		_items = new GAEventParameterItem();
	}

	public AnalyticsEventParameterItemsBuilder AddItem(string itemName, object itemValue)
	{
		if (_items.Values == null)
		{
			_items.Values = new Dictionary<string, object>();
		}
		AnalyticsEventBuilderValidation.ValidateValueType(itemValue);
		_items.Values.Add(itemName, itemValue);
		return this;
	}

	internal GAEventParameterItem Build()
	{
		return _items;
	}
}
