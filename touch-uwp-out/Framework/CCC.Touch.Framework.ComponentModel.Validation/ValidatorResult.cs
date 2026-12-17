using System;
using System.Collections.Generic;

namespace CCC.Touch.Framework.ComponentModel.Validation;

public class ValidatorResult
{
	public static readonly ValidatorResult Success;

	private readonly IEnumerable<string> _memberNames;

	private string _errorMessage;

	public IEnumerable<string> MemberNames => _memberNames;

	public string ErrorMessage
	{
		get
		{
			return _errorMessage;
		}
		set
		{
			_errorMessage = value;
		}
	}

	public ValidatorResult(string errorMessage)
		: this(errorMessage, null)
	{
	}

	public ValidatorResult(string errorMessage, IEnumerable<string> memberNames)
	{
		_errorMessage = errorMessage;
		_memberNames = memberNames ?? new string[0];
	}

	protected ValidatorResult(ValidatorResult validationResult)
	{
		if (validationResult == null)
		{
			throw new ArgumentNullException("validationResult");
		}
		_errorMessage = validationResult._errorMessage;
		_memberNames = validationResult._memberNames;
	}

	public override string ToString()
	{
		return ErrorMessage ?? base.ToString();
	}
}
