using System;

namespace CCC.Touch.Framework.ComponentModel.Validation;

public class MinLengthValidator : Validator
{
	public int Length { get; private set; }

	public MinLengthValidator(int length)
		: base("The field {0} must be a string or array type with a minimum length of '{1}'")
	{
		Length = length;
	}

	public override bool IsValid(object value)
	{
		ensureLegalLengths();
		if (value == null)
		{
			return true;
		}
		return ((value is string text) ? text.Length : ((Array)value).Length) >= Length;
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
		if (Length < 0)
		{
			throw new InvalidOperationException("MinLengthAttribute must have a Length value that is zero or greater");
		}
	}
}
