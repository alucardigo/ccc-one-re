using System;
using System.Globalization;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.Framework.ComponentModel.Validation;

public class InRangeValidator : Validator
{
	public object Minimum { get; private set; }

	public object Maximum { get; private set; }

	public Type OperandType { get; private set; }

	private Func<object, object> Conversion { get; set; }

	public InRangeValidator(int minimum, int maximum)
		: this()
	{
		Minimum = minimum;
		Maximum = maximum;
		OperandType = typeof(int);
	}

	public InRangeValidator(double minimum, double maximum)
		: this()
	{
		Minimum = minimum;
		Maximum = maximum;
		OperandType = typeof(double);
	}

	public InRangeValidator(Type type, string minimum, string maximum)
		: this()
	{
		OperandType = type;
		Minimum = minimum;
		Maximum = maximum;
	}

	private InRangeValidator()
		: base(() => "{0} must be between {1} and {2}")
	{
	}

	public override bool IsValid(object value)
	{
		setupConversion();
		if (value == null)
		{
			return true;
		}
		if (value is string value2 && string.IsNullOrEmpty(value2))
		{
			return true;
		}
		object obj;
		try
		{
			obj = Conversion(value);
		}
		catch (FormatException)
		{
			return false;
		}
		catch (InvalidCastException)
		{
			return false;
		}
		catch (NotSupportedException)
		{
			return false;
		}
		IComparable comparable = (IComparable)Minimum;
		IComparable comparable2 = (IComparable)Maximum;
		if (comparable.CompareTo(obj) <= 0)
		{
			return comparable2.CompareTo(obj) >= 0;
		}
		return false;
	}

	public override string FormatErrorMessage(string name)
	{
		setupConversion();
		if (!IsCustomErrorMessageSet)
		{
			return string.Format(ErrorMessageString, new object[3] { name, Minimum, Maximum });
		}
		return ErrorMessage;
	}

	private void initialize(IComparable minimum, IComparable maximum, Func<object, object> conversion)
	{
		if (minimum.CompareTo(maximum) > 0)
		{
			throw new InvalidOperationException(string.Format("The maximum value '{0}' must be greater than or equal to the minimum value '{1}'", new object[2] { maximum, minimum }));
		}
		Minimum = minimum;
		Maximum = maximum;
		Conversion = conversion;
	}

	private void setupConversion()
	{
		if (Conversion != null)
		{
			return;
		}
		object minimum = Minimum;
		object maximum = Maximum;
		if (minimum == null || maximum == null)
		{
			throw new InvalidOperationException("The minimum and maximum values must be set.");
		}
		Type type = minimum.GetType();
		if ((object)type == typeof(int))
		{
			initialize((int)minimum, (int)maximum, (object v) => Convert.ToInt32(v, CultureInfo.InvariantCulture));
			return;
		}
		if ((object)type == typeof(double))
		{
			initialize((double)minimum, (double)maximum, (object v) => Convert.ToDouble(v, CultureInfo.InvariantCulture));
			return;
		}
		Type type2 = OperandType;
		if ((object)type2 == null)
		{
			throw new InvalidOperationException("The OpperandType must be set when strings are used for minimum and maximum values.");
		}
		Type typeFromHandle = typeof(IComparable);
		if (!TypeExtensions.IsAssignableFrom(typeFromHandle, type2))
		{
			throw new InvalidOperationException(string.Format("The type {0} must implement {1}", new object[2] { type2.FullName, typeFromHandle.FullName }));
		}
		IComparable minimum2 = minimum as IComparable;
		IComparable maximum2 = maximum as IComparable;
		Func<object, object> conversion = (object value) => (value == null || (object)value.GetType() != type2) ? Convert.ChangeType(value, type2) : value;
		initialize(minimum2, maximum2, conversion);
	}
}
