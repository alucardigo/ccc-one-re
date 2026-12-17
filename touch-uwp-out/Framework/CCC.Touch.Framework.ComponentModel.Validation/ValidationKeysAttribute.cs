using System;
using System.Reflection;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.Framework.ComponentModel.Validation;

[AttributeUsage(AttributeTargets.Class | AttributeTargets.Property, AllowMultiple = true)]
public sealed class ValidationKeysAttribute : Attribute
{
	private readonly Lazy<string> _malformedErrorMessage;

	private MethodInfo _methodInfo;

	private bool _isSingleArgumentMethod;

	public Type CustomValidatorType { get; set; }

	public string CustomValidatorMethod { get; set; }

	public Type ConverterType { get; set; }

	public string ConverterMethod { get; set; }

	public string[] Keys { get; private set; }

	public ValidationKeysAttribute(params string[] keys)
	{
		Keys = keys;
		_malformedErrorMessage = new Lazy<string>(checkAttributeWellFormed);
	}

	public ValidationConverter CreateConverter()
	{
		if ((object)ConverterType == null)
		{
			return null;
		}
		throwIfAttributeNotWellFormed();
		return new ValidationConverter(_methodInfo);
	}

	private void throwIfAttributeNotWellFormed()
	{
		string value = _malformedErrorMessage.Value;
		if (value != null)
		{
			throw new InvalidOperationException(value);
		}
	}

	private string checkAttributeWellFormed()
	{
		return validateConverterTypeParameter() ?? validateConverterMethodParameter();
	}

	private string validateConverterMethodParameter()
	{
		if ((object)ConverterType == null)
		{
			return "The ValidationKeysAttribute.Method was not specified";
		}
		if (!TypeExtensions.IsVisible(ConverterType))
		{
			return $"The validation converter type '{ConverterType.Name}' must be public";
		}
		return null;
	}

	private string validateConverterTypeParameter()
	{
		if (string.IsNullOrEmpty(ConverterMethod))
		{
			return "The CustomValidator.Method was not specified";
		}
		MethodInfo method = ConverterType.GetMethod(ConverterMethod, CCC.Touch.Framework.Extensions.BindingFlags.Static | CCC.Touch.Framework.Extensions.BindingFlags.Public);
		if ((object)method == null)
		{
			return string.Format("The ValidationKeysAttribute method '{0}' does not exist in type '{1}' or is not public and static", new object[2] { ConverterMethod, ConverterType.Name });
		}
		if ((object)method.ReturnType != typeof(object))
		{
			return string.Format("The ValidationKeysAttribute method '{0}' in type '{1}' must return object.", new object[2] { ConverterMethod, ConverterType.Name });
		}
		ParameterInfo[] parameters = method.GetParameters();
		if (parameters.Length == 0 || parameters[0].ParameterType.IsByRef)
		{
			return string.Format("The ValidationKeysAttribute method '{0}' in type '{1}' must match the expected signature: public static object {0}(object value).  The value can be strongly typed.", new object[2] { ConverterMethod, ConverterType.Name });
		}
		_isSingleArgumentMethod = parameters.Length == 1;
		if (!_isSingleArgumentMethod && (parameters.Length != 2 || (object)parameters[1].ParameterType != typeof(ValidatorContext)))
		{
			return string.Format("The ValidationKeysAttribute method '{0}' in type '{1}' must match the expected signature: public static object {0}(object value).  The value can be strongly typed.", new object[2] { ConverterMethod, ConverterType.Name });
		}
		_methodInfo = method;
		return null;
	}
}
