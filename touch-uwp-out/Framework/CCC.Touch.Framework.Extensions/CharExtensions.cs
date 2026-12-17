using System;

namespace CCC.Touch.Framework.Extensions;

public static class CharExtensions
{
	public static char Parse(this string data)
	{
		if (!char.TryParse(data, out var result))
		{
			throw new CCCException($"Could not parse [{data}] into character.");
		}
		return result;
	}

	public static char ParseOrDefault(this string data, char defaultValue)
	{
		if (!string.IsNullOrEmpty(data))
		{
			if (!char.TryParse(data, out var result))
			{
				throw new CCCException($"Could not parse [{data}] into character.");
			}
			return result;
		}
		return defaultValue;
	}

	public static char ShortToChar(this short? value)
	{
		if (value.HasValue)
		{
			return Convert.ToChar(value.Value);
		}
		return '\0';
	}
}
