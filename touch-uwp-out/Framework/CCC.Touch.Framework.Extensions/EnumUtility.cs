using System;

namespace CCC.Touch.Framework.Extensions;

public static class EnumUtility
{
	public static bool TryGetFromValue<T>(byte value, out T result)
	{
		if (!TypeExtensions.IsEnum(typeof(T)))
		{
			throw new ArgumentException(string.Concat(typeof(T), " is not an Enum"));
		}
		foreach (byte value2 in Enum.GetValues(typeof(T)))
		{
			if (value == value2)
			{
				result = (T)Enum.Parse(typeof(T), value.ToString());
				return true;
			}
		}
		result = default;
		return false;
	}

	public static bool TryGetFromValue<T>(short value, out T result)
	{
		if (!TypeExtensions.IsEnum(typeof(T)))
		{
			throw new ArgumentException(string.Concat(typeof(T), " is not an Enum"));
		}
		foreach (short value2 in Enum.GetValues(typeof(T)))
		{
			if (value == value2)
			{
				result = (T)Enum.Parse(typeof(T), value.ToString());
				return true;
			}
		}
		result = default;
		return false;
	}

	public static bool TryGetFromValue<T>(int value, out T result)
	{
		if (!TypeExtensions.IsEnum(typeof(T)))
		{
			throw new ArgumentException(string.Concat(typeof(T), " is not an Enum"));
		}
		foreach (int value2 in Enum.GetValues(typeof(T)))
		{
			if (value == value2)
			{
				result = (T)Enum.Parse(typeof(T), value.ToString());
				return true;
			}
		}
		result = default;
		return false;
	}

	public static bool TryResolveFromDisplayShortName<T>(string value, out T result)
	{
		result = default;
		if (!TypeExtensions.IsEnum(typeof(T)))
		{
			throw new ArgumentException(string.Concat(typeof(T), " is not an Enum"));
		}
		object obj = null;
		bool flag = false;
		foreach (Enum value2 in Enum.GetValues(typeof(T)))
		{
			if (value2.GetShortName() == value)
			{
				obj = value2;
				flag = true;
				break;
			}
		}
		if (flag)
		{
			result = (T)obj;
		}
		return flag;
	}

	public static T FromDisplayShortName<T>(string value)
	{
		if (!TypeExtensions.IsEnum(typeof(T)))
		{
			throw new ArgumentException(string.Concat(typeof(T), " is not an Enum"));
		}
		object obj = null;
		foreach (Enum value2 in Enum.GetValues(typeof(T)))
		{
			if (value2.GetShortName() == value)
			{
				obj = value2;
				break;
			}
		}
		return (T)obj;
	}

	public static bool TryParseFromDisplayShortName<T>(string value, out T result)
	{
		if (!TypeExtensions.IsEnum(typeof(T)))
		{
			throw new ArgumentException(string.Concat(typeof(T), " is not an Enum"));
		}
		object obj = null;
		foreach (Enum value2 in Enum.GetValues(typeof(T)))
		{
			if (value2.GetShortName() == value)
			{
				obj = value2;
				break;
			}
		}
		if (obj == null)
		{
			result = default;
			return false;
		}
		result = (T)obj;
		return true;
	}

	public static bool TryParseFromEnumMemberValue<T>(string value, out T result)
	{
		if (!TypeExtensions.IsEnum(typeof(T)))
		{
			throw new ArgumentException(string.Concat(typeof(T), " is not an Enum"));
		}
		object obj = null;
		foreach (Enum value2 in Enum.GetValues(typeof(T)))
		{
			if (value2.GetEnumMemberValue() == value)
			{
				obj = value2;
				break;
			}
		}
		if (obj == null)
		{
			result = default;
			return false;
		}
		result = (T)obj;
		return true;
	}

	public static T FromDisplayGroupName<T>(string value)
	{
		if (!TypeExtensions.IsEnum(typeof(T)))
		{
			throw new ArgumentException(string.Concat(typeof(T), " is not an Enum"));
		}
		object obj = null;
		foreach (Enum value2 in Enum.GetValues(typeof(T)))
		{
			if (value2.GetGroupName() == value)
			{
				if (obj != null)
				{
					throw new CCCException($"More than a single Matching GroupName for [{value}] found while parsing.");
				}
				obj = value2;
			}
		}
		return (T)obj;
	}

	public static T FromDisplayName<T>(string value)
	{
		if (!TypeExtensions.IsEnum(typeof(T)))
		{
			throw new ArgumentException(string.Concat(typeof(T), " is not an Enum"));
		}
		object obj = null;
		foreach (Enum value2 in Enum.GetValues(typeof(T)))
		{
			if (value2.GetDisplayName() == value)
			{
				obj = value2;
				break;
			}
		}
		return (T)obj;
	}

	public static T FromValue<T>(byte value)
	{
		if (!TypeExtensions.IsEnum(typeof(T)))
		{
			throw new ArgumentException(string.Concat(typeof(T), " is not an Enum"));
		}
		foreach (byte value2 in Enum.GetValues(typeof(T)))
		{
			if (value == value2)
			{
				return (T)Enum.Parse(typeof(T), value.ToString());
			}
		}
		throw new CCCException(string.Format("Undefined enum value for type [{0}]: {1}", new object[2]
		{
			typeof(T).Name,
			value
		}));
	}

	public static T FromValue<T>(short value)
	{
		if (!TypeExtensions.IsEnum(typeof(T)))
		{
			throw new ArgumentException(string.Concat(typeof(T), " is not an Enum"));
		}
		foreach (short value2 in Enum.GetValues(typeof(T)))
		{
			if (value == value2)
			{
				return (T)Enum.Parse(typeof(T), value.ToString());
			}
		}
		throw new CCCException(string.Format("Undefined enum value for type [{0}]: {1}", new object[2]
		{
			typeof(T).Name,
			value
		}));
	}

	public static T FromValue<T>(int value)
	{
		if (!TypeExtensions.IsEnum(typeof(T)))
		{
			throw new ArgumentException(string.Concat(typeof(T), " is not an Enum"));
		}
		foreach (int value2 in Enum.GetValues(typeof(T)))
		{
			if (value == value2)
			{
				return (T)Enum.Parse(typeof(T), value.ToString());
			}
		}
		throw new CCCException(string.Format("Undefined enum value for type [{0}]: {1}", new object[2]
		{
			typeof(T).Name,
			value
		}));
	}

	public static T ExplicitParse<T>(string value)
	{
		if (!TypeExtensions.IsEnum(typeof(T)))
		{
			throw new ArgumentException(string.Concat(typeof(T), " is not an Enum"));
		}
		if (!Enum.IsDefined(typeof(T), value))
		{
			throw new CCCException("Undefined value: [" + value + "]");
		}
		return (T)Enum.Parse(typeof(T), value);
	}
}
