using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Estimating.Services.Analytics;

public class EventParameterItem
{
	public string Name { get; }

	public object Value { get; }

	public EventParameterItem(string name, object value)
	{
		Guard.RequireIsNotNull(name, "name");
		Guard.RequireIsNotNull(value, "value");
		Name = name;
		Value = value;
	}
}
