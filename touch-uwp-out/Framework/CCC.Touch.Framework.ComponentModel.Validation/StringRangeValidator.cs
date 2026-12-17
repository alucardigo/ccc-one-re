using System;

namespace CCC.Touch.Framework.ComponentModel.Validation;

public class StringRangeValidator : Validator
{
	public int MaximumLength { get; private set; }

	public int MinimumLength { get; set; }

	public StringRangeValidator(int maximumLength)
		: base(() => "{0} must be a string with a maximum length of {1}.")
	{
		MaximumLength = maximumLength;
	}

	public override bool IsValid(object value)
	{
		ensureLegalLengths();
		int num = ((value != null) ? ((string)value).Length : 0);
		if (value != null)
		{
			if (num >= MinimumLength)
			{
				return num <= MaximumLength;
			}
			return false;
		}
		return true;
	}

	public override string FormatErrorMessage(string name)
	{
		ensureLegalLengths();
		if (!IsCustomErrorMessageSet)
		{
			return string.Format(ErrorMessageString, new object[3] { name, MaximumLength, MinimumLength });
		}
		return ErrorMessage;
	}

	private void ensureLegalLengths()
	{
		if (MaximumLength < 0)
		{
			throw new InvalidOperationException("The maximum length must be a nonnegative integer");
		}
		if (MaximumLength < MinimumLength)
		{
			throw new InvalidOperationException(string.Format("The maximum value '{0}' must be greater than or equal to the minimum value '{1}'", new object[2] { MaximumLength, MinimumLength }));
		}
	}
}
