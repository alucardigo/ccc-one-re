using System;

namespace CCC.Touch.Framework.ComponentModel.Validation;

public abstract class Validator
{
	private readonly object _syncRoot = new object();

	private string _errorMessage;

	private Func<string> _errorMessageResourceAccessor;

	private bool _isCallingOverload;

	public virtual bool RequiresValidationContext => false;

	public string ErrorMessage
	{
		get
		{
			return _errorMessage;
		}
		set
		{
			_errorMessage = value;
			_errorMessageResourceAccessor = null;
			IsCustomErrorMessageSet = true;
		}
	}

	protected string ErrorMessageString => _errorMessageResourceAccessor();

	internal bool IsCustomErrorMessageSet { get; private set; }

	protected Validator()
		: this(() => "The field {0} is required")
	{
	}

	protected Validator(string errorMessage)
		: this(() => errorMessage)
	{
	}

	protected Validator(Func<string> errorMessageAccessor)
	{
		_errorMessageResourceAccessor = errorMessageAccessor;
	}

	public virtual string FormatErrorMessage(string name)
	{
		return string.Format(ErrorMessageString, new object[1] { name });
	}

	public virtual bool IsValid(object value)
	{
		lock (_syncRoot)
		{
			if (_isCallingOverload)
			{
				throw new NotImplementedException("IsValid(object value) has not been implemented by this class.  Thepreferred entry point is GetValidationResult() and classes should override IsValid(object value, ValidationContext context).");
			}
			_isCallingOverload = true;
			try
			{
				return IsValid(value, null) == null;
			}
			finally
			{
				_isCallingOverload = false;
			}
		}
	}

	public ValidatorResult GetValidationResult(object value, ValidatorContext context)
	{
		if (context == null)
		{
			throw new ArgumentNullException("context");
		}
		ValidatorResult validatorResult = IsValid(value, context);
		if (validatorResult != null && string.IsNullOrEmpty(validatorResult.ErrorMessage))
		{
			validatorResult = new ValidatorResult(FormatErrorMessage(context.DisplayName), validatorResult.MemberNames);
		}
		return validatorResult;
	}

	public void Validate(object value, string name)
	{
		if (!IsValid(value))
		{
			throw new ValidationException(FormatErrorMessage(name), this, value);
		}
	}

	public void Validate(object value, ValidatorContext context)
	{
		if (context == null)
		{
			throw new ArgumentNullException("context");
		}
		ValidatorResult validationResult = GetValidationResult(value, context);
		if (validationResult != null)
		{
			throw new ValidationException(validationResult, this, value);
		}
	}

	protected virtual ValidatorResult IsValid(object value, ValidatorContext context)
	{
		lock (_syncRoot)
		{
			if (_isCallingOverload)
			{
				throw new NotImplementedException("IsValid(object value) has not been implemented by this class.  The preferred entry point is GetValidationResult() and classes should override IsValid(object value, ValidationContext context).");
			}
			_isCallingOverload = true;
			try
			{
				ValidatorResult result = ValidatorResult.Success;
				if (!IsValid(value))
				{
					string[] memberNames = ((context.MemberName == null) ? null : new string[1] { context.MemberName });
					result = new ValidatorResult(FormatErrorMessage(context.DisplayName), memberNames);
				}
				return result;
			}
			finally
			{
				_isCallingOverload = false;
			}
		}
	}
}
