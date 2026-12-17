using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Estimating.Services.Analytics;

public class EventParameter
{
	public string Name { get; }

	public object Value { get; }

	public EventParameterItem[] Items { get; set; }

	public EventParameter(string name, object value, params EventParameterItem[] items)
	{
		Guard.RequireIsNotNull(name, "name");
		Guard.RequireIsNotNull(value, "value");
		Name = name;
		Value = value;
		Items = items;
	}
}
