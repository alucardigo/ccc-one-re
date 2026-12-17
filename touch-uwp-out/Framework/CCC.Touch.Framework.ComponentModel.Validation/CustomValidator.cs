using System;
using System.Globalization;
using System.Reflection;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.Framework.ComponentModel.Validation;

public sealed class CustomValidator : Validator
{
	private readonly Type _validatorType;

	private readonly string _method;

	private readonly Lazy<string> _malformedErrorMessage;

	private MethodInfo _methodInfo;

	private bool _isSingleArgumentMethod;

	private string _lastMessage;

	private Type _valuesType;

	public Type ValidatorType => _validatorType;

	public string Method => _method;

	public CustomValidator(Type validatorType, string method)
		: base(() => "{0} is not valid.")
	{
		_validatorType = validatorType;
		_method = method;
		_malformedErrorMessage = new Lazy<string>(checkAttributeWellFormed);
	}

	public override string FormatErrorMessage(string name)
	{
		throwIfAttributeNotWellFormed();
		if (!string.IsNullOrEmpty(_lastMessage))
		{
			return string.Format(_lastMessage, new object[1] { name });
		}
		return base.FormatErrorMessage(name);
	}

	protected override ValidatorResult IsValid(object value, ValidatorContext context)
	{
		throwIfAttributeNotWellFormed();
		MethodInfo methodInfo = _methodInfo;
		if (!tryConvertValue(value, out var convertedValue))
		{
			return new ValidatorResult(string.Format("Could not convert the value of type '{0}' to '{1}' as expected by method {2}.{3}", (value != null) ? value.GetType().ToString() : "null", _valuesType, _validatorType, _method));
		}
		try
		{
			object[] parameters = ((!_isSingleArgumentMethod) ? new object[2] { convertedValue, context } : new object[1] { convertedValue });
			ValidatorResult validatorResult = (ValidatorResult)methodInfo.Invoke(null, parameters);
			_lastMessage = null;
			if (validatorResult != null)
			{
				_lastMessage = validatorResult.ErrorMessage;
			}
			return validatorResult;
		}
		catch (TargetInvocationException ex)
		{
			if (ex.InnerException != null)
			{
				throw ex.InnerException;
			}
			throw;
		}
	}

	private string checkAttributeWellFormed()
	{
		return validateValidatorTypeParameter() ?? validateMethodParameter();
	}

	private string validateValidatorTypeParameter()
	{
		if ((object)_validatorType == null)
		{
			return "The CustomValidator.Method was not specified";
		}
		if (!TypeExtensions.IsVisible(_validatorType))
		{
			return $"The custom validation type '{_validatorType.Name}' must be public";
		}
		return null;
	}

	private string validateMethodParameter()
	{
		if (string.IsNullOrEmpty(_method))
		{
			return "The CustomValidator.Method was not specified";
		}
		MethodInfo method = _validatorType.GetMethod(_method, CCC.Touch.Framework.Extensions.BindingFlags.Static | CCC.Touch.Framework.Extensions.BindingFlags.Public);
		if ((object)method == null)
		{
			return string.Format("The CustomValidator method '{0}' does not exist in type '{1}' or is not public and static", new object[2] { _method, _validatorType.Name });
		}
		if ((object)method.ReturnType != typeof(ValidatorResult))
		{
			return string.Format("The CustomValidator method '{0}' in type '{1}' must return CCC.Touch.Framework.ComponentModel.Validation.ValidatorResult. Use CCC.Touch.Framework.ComponentModel.Validation.ValidatorResult.Success to represent success", new object[2] { _method, _validatorType.Name });
		}
		ParameterInfo[] parameters = method.GetParameters();
		if (parameters.Length == 0 || parameters[0].ParameterType.IsByRef)
		{
			return string.Format("The CustomValidator method '{0}' in type '{1}' must match the expected signature: public static ValidatorResult {0}(object value, ValidatorContext context).  The value can be strongly typed.", new object[2] { _method, _validatorType.Name });
		}
		_isSingleArgumentMethod = parameters.Length == 1;
		if (!_isSingleArgumentMethod && (parameters.Length != 2 || (object)parameters[1].ParameterType != typeof(ValidatorContext)))
		{
			return string.Format("The CustomValidator method '{0}' in type '{1}' must match the expected signature: public static ValidatorResult {0}(object value, ValidatorContext context).  The value can be strongly typed.", new object[2] { _method, _validatorType.Name });
		}
		_methodInfo = method;
		_valuesType = parameters[0].ParameterType;
		return null;
	}

	private void throwIfAttributeNotWellFormed()
	{
		string value = _malformedErrorMessage.Value;
		if (value != null)
		{
			throw new InvalidOperationException(value);
		}
	}

	private bool tryConvertValue(object value, out object convertedValue)
	{
		convertedValue = null;
		Type valuesType = _valuesType;
		if (value == null)
		{
			if (TypeExtensions.IsValueType(valuesType))
			{
				if (TypeExtensions.IsGenericType(valuesType))
				{
					return (object)valuesType.GetGenericTypeDefinition() == typeof(Nullable<>);
				}
				return false;
			}
			return true;
		}
		if (TypeExtensions.IsAssignableFrom(valuesType, value.GetType()))
		{
			convertedValue = value;
			return true;
		}
		try
		{
			if (TypeExtensions.IsAssignableFrom(value.GetType(), valuesType))
			{
				convertedValue = value;
			}
			else
			{
				convertedValue = Convert.ChangeType(value, valuesType, CultureInfo.CurrentCulture);
			}
			return true;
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
	}
}
