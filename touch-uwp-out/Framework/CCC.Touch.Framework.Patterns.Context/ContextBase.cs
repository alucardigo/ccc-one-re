using System;
using System.Collections.Generic;
using System.Diagnostics;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.Framework.Patterns.Context;

public abstract class ContextBase
{
	[DebuggerBrowsable(DebuggerBrowsableState.Never)]
	private readonly Dictionary<string, Parameter> _parameters = new Dictionary<string, Parameter>();

	[DebuggerBrowsable(DebuggerBrowsableState.Never)]
	private readonly List<string> _executionHistory = new List<string>();

	protected Dictionary<string, Parameter> Parameters
	{
		[DebuggerStepThrough]
		get
		{
			return _parameters;
		}
	}

	public List<string> ExecutionHistory
	{
		[DebuggerStepThrough]
		get
		{
			return _executionHistory;
		}
	}

	public bool ParameterExists(string key)
	{
		return Parameters.ContainsKey(key);
	}

	public bool ParameterHasNonNullValue(string key)
	{
		if (!Parameters.ContainsKey(key))
		{
			return false;
		}
		if (Parameters[key].Value == null)
		{
			return false;
		}
		return true;
	}

	public void AssertParameterExists(string key)
	{
		if (!Parameters.ContainsKey(key))
		{
			throw new CCCException($"A parameter was expected for Context.Parameters[\"{key}\"]; but does not exist.");
		}
	}

	public void AssertParameterNotExist(string key)
	{
		if (Parameters.ContainsKey(key))
		{
			throw new CCCException($"A parameter must not exist for Context.Parameters[\"{key}\"].");
		}
	}

	public void AssertParameterHasNonNullValue(string key, Type expectedType)
	{
		Guard.RequireIsNotNull(expectedType, "expectedType");
		if (!Parameters.TryGetValue(key, out var value))
		{
			throw new CCCException($"A parameter was expected for Context.Parameters[\"{key}\"]; but does not exist.");
		}
		object value2 = value.Value;
		if (value2 == null)
		{
			throw new CCCException($"A non-null value was expected for Context.Parameters[\"{key}\"]; but was not provided.");
		}
		if (TypeExtensions.IsInterface(expectedType))
		{
			foreach (Type @interface in TypeExtensions.GetInterfaces(value2.GetType()))
			{
				if ((object)@interface == expectedType || TypeExtensions.IsSubclassOf(@interface, expectedType))
				{
					return;
				}
			}
			throw new CCCException(string.Format("Interface for Context.Parameters[\"{0}\"] was expected to be a type, {1}; but was not found.", new object[2] { key, expectedType }));
		}
		Type type = value2.GetType();
		if ((object)type != expectedType && !TypeExtensions.IsSubclassOf(type, expectedType))
		{
			throw new CCCException(string.Format("Value for Context.Parameters[\"{0}\"] was expected to be a type, {1}; but a type, {2} was provided instead.", new object[3] { key, expectedType, type }));
		}
	}

	public object GetParameterValue(string key)
	{
		AssertParameterExists(key);
		return Parameters[key].Value;
	}

	public T GetParameterValue<T>(string key)
	{
		AssertParameterHasNonNullValue(key, typeof(T));
		return (T)Parameters[key].Value;
	}

	public bool GetParameterValueAsBoolean(string key)
	{
		AssertParameterHasNonNullValue(key, typeof(bool));
		return (bool)Parameters[key].Value;
	}

	public byte GetParameterValueAsByte(string key)
	{
		AssertParameterHasNonNullValue(key, typeof(byte));
		return (byte)Parameters[key].Value;
	}

	public short GetParameterValueAsInt16(string key)
	{
		AssertParameterHasNonNullValue(key, typeof(short));
		return (short)Parameters[key].Value;
	}

	public int GetParameterValueAsInt32(string key)
	{
		AssertParameterHasNonNullValue(key, typeof(int));
		return (int)Parameters[key].Value;
	}

	public long GetParameterValueAsInt64(string key)
	{
		AssertParameterHasNonNullValue(key, typeof(long));
		return (long)Parameters[key].Value;
	}

	public ulong GetParameterValueAsUInt64(string key)
	{
		AssertParameterHasNonNullValue(key, typeof(ulong));
		return (ulong)Parameters[key].Value;
	}

	public float GetParameterValueAsSingle(string key)
	{
		AssertParameterHasNonNullValue(key, typeof(float));
		return (float)Parameters[key].Value;
	}

	public double GetParameterValueAsDouble(string key)
	{
		AssertParameterHasNonNullValue(key, typeof(double));
		return (double)Parameters[key].Value;
	}

	public decimal GetParameterValueAsDecimal(string key)
	{
		AssertParameterHasNonNullValue(key, typeof(decimal));
		return (decimal)Parameters[key].Value;
	}

	public DateTime GetParameterValueAsDateTime(string key)
	{
		AssertParameterHasNonNullValue(key, typeof(DateTime));
		return (DateTime)Parameters[key].Value;
	}

	public Guid GetParameterValueAsGuid(string key)
	{
		AssertParameterHasNonNullValue(key, typeof(Guid));
		return (Guid)Parameters[key].Value;
	}

	public string GetParameterValueAsString(string key)
	{
		AssertParameterHasNonNullValue(key, typeof(string));
		return (string)Parameters[key].Value;
	}

	public void UpsertParameter(string key, object value)
	{
		if (_parameters.ContainsKey(key))
		{
			_parameters[key].Value = value;
		}
		else
		{
			_parameters.Add(key, new Parameter(key, value));
		}
	}

	public abstract void ValidateParameters();
}
