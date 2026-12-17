using System;

namespace CCC.Touch.Framework;

public sealed class SetOnce<T>
{
	private T _value;

	private bool _hasValue;

	public T Value
	{
		get
		{
			if (!_hasValue)
			{
				throw new InvalidOperationException("Value not set");
			}
			return _value;
		}
		set
		{
			if (_hasValue)
			{
				throw new InvalidOperationException("Value already set");
			}
			_value = value;
			_hasValue = true;
		}
	}

	public T ValueOrDefault => _value;

	public SetOnce()
	{
	}

	public SetOnce(T value)
	{
		_value = value;
	}

	public override string ToString()
	{
		if (!_hasValue)
		{
			return "";
		}
		return Convert.ToString(_value);
	}

	public static implicit operator T(SetOnce<T> value)
	{
		return value.Value;
	}
}
