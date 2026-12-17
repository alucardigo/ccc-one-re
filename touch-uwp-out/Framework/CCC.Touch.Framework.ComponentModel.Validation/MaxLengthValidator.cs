using System;

namespace CCC.Touch.Framework.ComponentModel.Validation;

public class MaxLengthValidator : Validator
{
	private static string DefaultErrorMessageString => "The field {0} must be a string or array type with a maximum length of '{1}'";

	public int Length { get; private set; }

	public MaxLengthValidator(int length)
		: base(() => DefaultErrorMessageString)
	{
		Length = length;
	}

	public MaxLengthValidator()
		: base(() => DefaultErrorMessageString)
	{
		Length = -1;
	}

	public override bool IsValid(object value)
	{
		ensureLegalLengths();
		if (value == null)
		{
			return true;
		}
		int num = ((value is string text) ? text.Length : ((Array)value).Length);
		if (-1 != Length)
		{
			return num <= Length;
		}
		return true;
	}

	public override string FormatErrorMessage(string name)
	{
		if (!IsCustomErrorMessageSet)
		{
			return string.Format(ErrorMessageString, new object[2] { name, Length });
		}
		return ErrorMessage;
	}

	private void ensureLegalLengths()
	{
		if (Length == 0 || Length < -1)
		{
			throw new InvalidOperationException("MaxLengthAttribute must have a length value that is greater than zoer.  Use ctor MaxLength() without parameters to indicate that the string or array can have the maximum allowable length.");
		}
	}
}
