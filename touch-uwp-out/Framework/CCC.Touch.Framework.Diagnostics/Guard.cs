using System;
using System.Text;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.Framework.Diagnostics;

public static class Guard
{
	public static void Require(bool condition, string message, params object[] parameters)
	{
		if (!condition)
		{
			if (parameters.Length != 0)
			{
				throw new ArgumentException(string.Format(message, parameters));
			}
			throw new ArgumentException(message);
		}
	}

	public static void Require<TException>(bool condition, string message = null) where TException : Exception
	{
		if (!condition)
		{
			if (string.IsNullOrEmpty(message))
			{
				throw (TException)Activator.CreateInstance(typeof(TException));
			}
			throw (TException)Activator.CreateInstance(typeof(TException), message);
		}
	}

	public static void RequireIsNotNull(object obj, string message)
	{
		if (obj == null)
		{
			throw new ArgumentException(message);
		}
	}

	public static void RequireIsNotNullOrEmpty(string obj, string message)
	{
		if (string.IsNullOrEmpty(obj))
		{
			throw new ArgumentException(message);
		}
	}

	public static void RequireIsNotNullOrWhitespace(string obj, string message)
	{
		if (string.IsNullOrWhiteSpace(obj))
		{
			throw new ArgumentException(message);
		}
	}

	public static void AssertXElementName(string expectedName, string localName)
	{
		if (expectedName != localName)
		{
			throw new ArgumentException(string.Format("Expected {0}, but found {1}", new object[2] { expectedName, localName }));
		}
	}

	public static void AssertEnumValue<T>(string parameterName, byte actualValue) where T : struct
	{
		if (!EnumUtility.TryGetFromValue<T>(actualValue, out var _))
		{
			throw new ArgumentException(string.Format("Parameter [{0}] value [{1}] is not defined in enum [{2}]", new object[3]
			{
				parameterName,
				actualValue,
				typeof(T).FullName
			}));
		}
	}

	public static void AssertEnumValue<T>(string parameterName, short actualValue) where T : struct
	{
		if (!EnumUtility.TryGetFromValue<T>(actualValue, out var _))
		{
			throw new ArgumentException(string.Format("Parameter [{0}] value [{1}] is not defined in enum [{2}]", new object[3]
			{
				parameterName,
				actualValue,
				typeof(T).FullName
			}));
		}
	}

	public static void AssertEnumValue<T>(string parameterName, int actualValue) where T : struct
	{
		if (!EnumUtility.TryGetFromValue<T>(actualValue, out var _))
		{
			throw new ArgumentException(string.Format("Parameter [{0}] value [{1}] is not defined in enum [{2}]", new object[3]
			{
				parameterName,
				actualValue,
				typeof(T).FullName
			}));
		}
	}

	public static void AssertRange(string parameterName, byte actualValue, byte? minimumValue = 0, byte? maximumValue = byte.MaxValue)
	{
		if (minimumValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException("minimumValue", "Min value is greater than Max value");
		}
		if (actualValue < minimumValue || actualValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException(parameterName);
		}
	}

	public static void AssertRange(string parameterName, byte? actualValue, byte? minimumValue = 0, byte? maximumValue = byte.MaxValue)
	{
		if (minimumValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException("minimumValue", "Min value is greater than Max value");
		}
		if (actualValue < minimumValue || actualValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException(parameterName);
		}
	}

	public static void AssertRange(string parameterName, short actualValue, short? minimumValue = 0, short? maximumValue = short.MaxValue)
	{
		if (minimumValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException("minimumValue", "Min value is greater than Max value");
		}
		if (actualValue < minimumValue || actualValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException(parameterName);
		}
	}

	public static void AssertRange(string parameterName, short? actualValue, short? minimumValue = 0, short? maximumValue = short.MaxValue)
	{
		if (minimumValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException("minimumValue", "Min value is greater than Max value");
		}
		if (actualValue < minimumValue || actualValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException(parameterName);
		}
	}

	public static void AssertRange(string parameterName, ushort actualValue, ushort? minimumValue = 0, ushort? maximumValue = ushort.MaxValue)
	{
		if (minimumValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException("minimumValue", "Min value is greater than Max value");
		}
		if (actualValue < minimumValue || actualValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException(parameterName);
		}
	}

	public static void AssertRange(string parameterName, ushort? actualValue, ushort? minimumValue = 0, ushort? maximumValue = ushort.MaxValue)
	{
		if (minimumValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException("minimumValue", "Min value is greater than Max value");
		}
		if (actualValue < minimumValue || actualValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException(parameterName);
		}
	}

	public static void AssertRange(string parameterName, int actualValue, int? minimumValue = 0, int? maximumValue = int.MaxValue)
	{
		if (minimumValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException("minimumValue", "Min value is greater than Max value");
		}
		if (actualValue < minimumValue || actualValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException(parameterName);
		}
	}

	public static void AssertRange(string parameterName, int? actualValue, int? minimumValue = 0, int? maximumValue = int.MaxValue)
	{
		if (minimumValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException("minimumValue", "Min value is greater than Max value");
		}
		if (actualValue < minimumValue || actualValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException(parameterName);
		}
	}

	public static void AssertRange(string parameterName, uint actualValue, uint? minimumValue = 0u, uint? maximumValue = uint.MaxValue)
	{
		if (minimumValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException("minimumValue", "Min value is greater than Max value");
		}
		if (actualValue < minimumValue || actualValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException(parameterName);
		}
	}

	public static void AssertRange(string parameterName, uint? actualValue, uint? minimumValue = 0u, uint? maximumValue = uint.MaxValue)
	{
		if (minimumValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException("minimumValue", "Min value is greater than Max value");
		}
		if (actualValue < minimumValue || actualValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException(parameterName);
		}
	}

	public static void AssertRange(string parameterName, long actualValue, long? minimumValue = 0L, long? maximumValue = long.MaxValue)
	{
		if (minimumValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException("minimumValue", "Min value is greater than Max value");
		}
		if (actualValue < minimumValue || actualValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException(parameterName);
		}
	}

	public static void AssertRange(string parameterName, long? actualValue, long? minimumValue = 0L, long? maximumValue = long.MaxValue)
	{
		if (minimumValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException("minimumValue", "Min value is greater than Max value");
		}
		if (actualValue < minimumValue || actualValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException(parameterName);
		}
	}

	public static void AssertRange(string parameterName, ulong actualValue, ulong? minimumValue = 0uL, ulong? maximumValue = ulong.MaxValue)
	{
		if (minimumValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException("minimumValue", "Min value is greater than Max value");
		}
		if (actualValue < minimumValue || actualValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException(parameterName);
		}
	}

	public static void AssertRange(string parameterName, ulong? actualValue, ulong? minimumValue = 0uL, ulong? maximumValue = ulong.MaxValue)
	{
		if (minimumValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException("minimumValue", "Min value is greater than Max value");
		}
		if (actualValue < minimumValue || actualValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException(parameterName);
		}
	}

	public static void AssertRange(string parameterName, decimal actualValue, decimal? minimumValue = 0m, decimal? maximumValue = 9223372036854775807m)
	{
		if (minimumValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException("minimumValue", "Min value is greater than Max value");
		}
		if ((decimal?)actualValue < minimumValue || (decimal?)actualValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException(parameterName);
		}
	}

	public static void AssertRange(string parameterName, decimal? actualValue, decimal? minimumValue = 0m, decimal? maximumValue = 9223372036854775807m)
	{
		if (minimumValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException("minimumValue", "Min value is greater than Max value");
		}
		if (actualValue < minimumValue || actualValue > maximumValue)
		{
			throw new ArgumentOutOfRangeException(parameterName);
		}
	}

	public static void AssertIsValidString(string parameterName, string value, int? minimumLength = null, int? maximumLength = null, bool isNullValid = false)
	{
		if (value == null)
		{
			if (!isNullValid)
			{
				throw new ArgumentNullException(parameterName);
			}
		}
		else
		{
			AssertRange(parameterName, value.Length, minimumLength, maximumLength);
		}
	}

	public static void AssertIsValidString(string parameterName, StringBuilder value, int? minimumLength = null, int? maximumLength = null, bool isNullValid = false)
	{
		if (value == null)
		{
			if (!isNullValid)
			{
				throw new ArgumentNullException(parameterName);
			}
		}
		else
		{
			AssertRange(parameterName, value.Length, minimumLength, maximumLength);
		}
	}
}
