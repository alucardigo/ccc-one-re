using System;

namespace CCC.Touch.Framework.ComponentModel.Validation;

public class ValidationException : Exception
{
	private ValidatorResult _validationResult;

	public Validator ValidationAttribute { get; private set; }

	public ValidatorResult ValidationResult => _validationResult ?? (_validationResult = new ValidatorResult(Message));

	public object Value { get; private set; }

	public ValidationException(ValidatorResult validationResult, Validator validatingAttribute, object value)
		: this(validationResult.ErrorMessage, validatingAttribute, value)
	{
		_validationResult = validationResult;
	}

	public ValidationException(string errorMessage, Validator validatingAttribute, object value)
		: base(errorMessage)
	{
		Value = value;
		ValidationAttribute = validatingAttribute;
	}

	public ValidationException()
	{
	}

	public ValidationException(string message)
		: base(message)
	{
	}

	public ValidationException(string message, Exception innerException)
		: base(message, innerException)
	{
	}
}
