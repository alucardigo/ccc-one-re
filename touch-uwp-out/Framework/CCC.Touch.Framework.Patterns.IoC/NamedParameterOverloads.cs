using System.Collections.Generic;

namespace CCC.Touch.Framework.Patterns.IoC;

public sealed class NamedParameterOverloads : Dictionary<string, object>
{
	private static readonly NamedParameterOverloads _default = new NamedParameterOverloads();

	public static NamedParameterOverloads Default => _default;

	public static NamedParameterOverloads FromIDictionary(IDictionary<string, object> data)
	{
		return (data as NamedParameterOverloads) ?? new NamedParameterOverloads(data);
	}

	public NamedParameterOverloads()
	{
	}

	public NamedParameterOverloads(IDictionary<string, object> data)
		: base(data)
	{
	}

	public T GetValue<T>(string key)
	{
		return (T)base[key];
	}

	public void SetValue<T>(string key, T value)
	{
		base[key] = value;
	}

	public bool TryGetValue<T>(string key, out T value)
	{
		value = default;
		if (!TryGetValue(key, out var value2) || !(value2 is T))
		{
			return false;
		}
		value = (T)value2;
		return true;
	}
}
