using System;
using System.Diagnostics;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Framework.Patterns.Context;

[DebuggerDisplay("Parameter: {Name} {Value}")]
public sealed class Parameter
{
	[DebuggerBrowsable(DebuggerBrowsableState.Never)]
	private string _name;

	[DebuggerBrowsable(DebuggerBrowsableState.Never)]
	private object _value;

	[DebuggerBrowsable(DebuggerBrowsableState.Never)]
	private bool _isNull = true;

	public string Name
	{
		[DebuggerStepThrough]
		get
		{
			return _name;
		}
	}

	public object Value
	{
		[DebuggerStepThrough]
		get
		{
			return _value;
		}
		set
		{
			setValue(value);
		}
	}

	public bool IsNull
	{
		[DebuggerStepThrough]
		get
		{
			return _isNull;
		}
	}

	public Parameter(string name)
	{
		Guard.RequireIsNotNull(name, "name");
		_name = name.ToUpper();
	}

	public Parameter(string name, object value)
		: this(name)
	{
		setValue(value);
	}

	public byte ToByte()
	{
		Guard.Require(_value != null, "Cannot convert NULL parameter (" + _name + ") to System.Byte");
		try
		{
			return (byte)_value;
		}
		catch
		{
			throw getDataTypeConversionException(typeof(byte));
		}
	}

	public short ToInt16()
	{
		Guard.Require(_value != null, "Cannot convert NULL parameter (" + _name + ") to System.Int16");
		try
		{
			return (short)_value;
		}
		catch
		{
			throw getDataTypeConversionException(typeof(short));
		}
	}

	public int ToInt32()
	{
		Guard.Require(_value != null, "Cannot convert NULL parameter (" + _name + ") to System.Int32");
		try
		{
			return (int)_value;
		}
		catch
		{
			throw getDataTypeConversionException(typeof(int));
		}
	}

	public long ToInt64()
	{
		Guard.Require(_value != null, "Cannot convert NULL parameter (" + _name + ") to System.Int64");
		try
		{
			return (long)_value;
		}
		catch
		{
			throw getDataTypeConversionException(typeof(long));
		}
	}

	public float ToSingle()
	{
		Guard.Require(_value != null, "Cannot convert NULL parameter (" + _name + ") to System.Single");
		try
		{
			return (float)_value;
		}
		catch
		{
			throw getDataTypeConversionException(typeof(float));
		}
	}

	public double ToDouble()
	{
		Guard.Require(_value != null, "Cannot convert NULL parameter (" + _name + ") to System.Double");
		try
		{
			return (double)_value;
		}
		catch
		{
			throw getDataTypeConversionException(typeof(double));
		}
	}

	public DateTime ToDateTime()
	{
		Guard.Require(_value != null, "Cannot convert NULL parameter (" + _name + ") to System.DateTime");
		try
		{
			return (DateTime)_value;
		}
		catch
		{
			throw getDataTypeConversionException(typeof(DateTime));
		}
	}

	public override string ToString()
	{
		if (_value == null)
		{
			return "Value of parameter (name: {0}) is NULL.";
		}
		return _value.ToString();
	}

	private CCCException getDataTypeConversionException(Type type)
	{
		string text = "NULL";
		if (_value != null)
		{
			if (text.ToString().Length > 30)
			{
				_value = text.ToString().Substring(0, 30);
			}
			else
			{
				_value = text.ToString();
			}
		}
		return new CCCException(string.Format("Cannot convert parameter named ({0}) with value ({1}) to {2}.", new object[3] { _name, text, type }));
	}

	private void setValue(object value)
	{
		_isNull = value == null;
		_value = value;
	}
}
