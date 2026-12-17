using System;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.Framework;

public class Flags<T> where T : struct
{
	private readonly object _syncRoot = new object();

	private ulong _value;

	public T Value
	{
		get
		{
			lock (_syncRoot)
			{
				return (T)(object)_value;
			}
		}
	}

	public event EventHandler ValueChanged;

	public Flags()
		: this(default(T))
	{
	}

	public Flags(T initialValue)
	{
		Guard.Require<ArgumentException>(TypeExtensions.IsEnum(typeof(T)), "Type (T) must be Enum");
		_value = (ulong)(object)initialValue;
	}

	public void SetFlag(T flag, bool value)
	{
		lock (_syncRoot)
		{
			ulong num = (ulong)(object)flag;
			if (value)
			{
				_value |= num;
			}
			else
			{
				_value &= ~num;
			}
			onValueChanged();
		}
	}

	public bool HasFlag(T flag)
	{
		lock (_syncRoot)
		{
			ulong num = (ulong)(object)flag;
			return (_value & num) == num;
		}
	}

	private void onValueChanged()
	{
		ValueChanged?.Invoke(this, EventArgs.Empty);
	}
}
