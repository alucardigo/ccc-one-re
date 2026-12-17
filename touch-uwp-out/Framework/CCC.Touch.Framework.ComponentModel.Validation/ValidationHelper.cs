using System;
using System.Collections.Generic;
using System.Linq;
using System.Reflection;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;
using CCC.Touch.Framework.Reactive;

namespace CCC.Touch.Framework.ComponentModel.Validation;

public static class ValidationHelper
{
	private class ValidationError
	{
		internal object Value { get; set; }

		internal Validator ValidationAttribute { get; set; }

		internal ValidatorResult ValidationResult { get; set; }

		internal ValidationError(Validator validationAttribute, object value, ValidatorResult validationResult)
		{
			ValidationAttribute = validationAttribute;
			ValidationResult = validationResult;
			Value = value;
		}

		internal void ThrowValidationException()
		{
			throw new ValidationException(ValidationResult, ValidationAttribute, Value);
		}
	}

	public static bool TryValidateProperty(object value, ValidatorContext validationContext, ICollection<ValidatorResult> validationResults)
	{
		Type propertyType = getPropertyType(validationContext);
		ensureValidPropertyType(validationContext.MemberName, propertyType, value);
		bool result = true;
		bool breakOnFirstError = validationResults == null;
		IEnumerable<Validator> propertyValidationAttributes = getPropertyValidationAttributes(validationContext);
		foreach (ValidationError validationError in GetValidationErrors(value, validationContext, propertyValidationAttributes, breakOnFirstError))
		{
			result = false;
			validationResults?.Add(validationError.ValidationResult);
		}
		return result;
	}

	public static bool TryValidateObject(object instance, ValidatorContext validationContext, ICollection<ValidatorResult> validationResults)
	{
		return TryValidateObject(instance, validationContext, validationResults, validateAllProperties: false);
	}

	public static bool TryValidateObject(object instance, ValidatorContext validationContext, ICollection<ValidatorResult> validationResults, bool validateAllProperties)
	{
		if (instance == null)
		{
			throw new ArgumentNullException("instance");
		}
		if (validationContext != null && instance != validationContext.ObjectInstance)
		{
			throw new ArgumentException("The instance provided must match the ObjectInstance on the ValidatorContext supplied", "instance");
		}
		bool result = true;
		bool breakOnFirstError = validationResults == null;
		foreach (ValidationError objectValidationError in getObjectValidationErrors(instance, validationContext, validateAllProperties, breakOnFirstError))
		{
			result = false;
			validationResults?.Add(objectValidationError.ValidationResult);
		}
		return result;
	}

	public static bool TryValidateValue(object value, ValidatorContext validationContext, ICollection<ValidatorResult> validationResults, IEnumerable<Validator> validationAttributes)
	{
		bool result = true;
		bool breakOnFirstError = validationResults == null;
		foreach (ValidationError validationError in GetValidationErrors(value, validationContext, validationAttributes, breakOnFirstError))
		{
			result = false;
			validationResults?.Add(validationError.ValidationResult);
		}
		return result;
	}

	public static void ValidateProperty(object value, ValidatorContext validationContext)
	{
		Type propertyType = getPropertyType(validationContext);
		ensureValidPropertyType(validationContext.MemberName, propertyType, value);
		IEnumerable<Validator> propertyValidationAttributes = getPropertyValidationAttributes(validationContext);
		GetValidationErrors(value, validationContext, propertyValidationAttributes, breakOnFirstError: false).FirstOrDefault()?.ThrowValidationException();
	}

	public static void ValidateObject(object instance, ValidatorContext validationContext)
	{
		ValidateObject(instance, validationContext, validateAllProperties: false);
	}

	public static void ValidateObject(object instance, ValidatorContext validationContext, bool validateAllProperties)
	{
		if (instance == null)
		{
			throw new ArgumentNullException("instance");
		}
		if (validationContext == null)
		{
			throw new ArgumentNullException("validationContext");
		}
		if (instance != validationContext.ObjectInstance)
		{
			throw new ArgumentException("The instance provided must match the ObjectInstance on the ValidatorContext supplied", "instance");
		}
		getObjectValidationErrors(instance, validationContext, validateAllProperties, breakOnFirstError: false).FirstOrDefault()?.ThrowValidationException();
	}

	public static void ValidateValue(object value, ValidatorContext validationContext, IEnumerable<Validator> validationAttributes)
	{
		if (validationContext == null)
		{
			throw new ArgumentNullException("validationContext");
		}
		GetValidationErrors(value, validationContext, validationAttributes, breakOnFirstError: false).FirstOrDefault()?.ThrowValidationException();
	}

	private static ValidatorContext createValidationContext(object instance, ValidatorContext validationContext)
	{
		if (validationContext == null)
		{
			throw new ArgumentNullException("validationContext");
		}
		return new ValidatorContext(instance, validationContext.Items);
	}

	private static bool canBeAssigned(Type destinationType, object value)
	{
		if ((object)destinationType == null)
		{
			throw new ArgumentNullException("destinationType");
		}
		if (value == null)
		{
			if (TypeExtensions.IsValueType(destinationType))
			{
				if (TypeExtensions.IsGenericType(destinationType))
				{
					return (object)destinationType.GetGenericTypeDefinition() == typeof(Nullable<>);
				}
				return false;
			}
			return true;
		}
		return TypeExtensions.IsAssignableFrom(destinationType, value.GetType());
	}

	private static void ensureValidPropertyType(string propertyName, Type propertyType, object value)
	{
		if (!canBeAssigned(propertyType, value))
		{
			throw new ArgumentException(string.Format("The value for property '{0}' must be of type '{1}'", new object[2] { propertyName, propertyType }), "value");
		}
	}

	private static IEnumerable<ValidationError> getObjectValidationErrors(object instance, ValidatorContext validationContext, bool validateAllProperties, bool breakOnFirstError)
	{
		if (instance == null)
		{
			throw new ArgumentNullException("instance");
		}
		if (validationContext == null)
		{
			throw new ArgumentNullException("validationContext");
		}
		List<ValidationError> list = new List<ValidationError>();
		list.AddRange(getObjectPropertyValidationErrors(instance, validationContext, validateAllProperties, breakOnFirstError));
		if (list.Any())
		{
			return list;
		}
		IEnumerable<Validator> typeValidationAttributes = getTypeValidationAttributes(validationContext);
		list.AddRange(GetValidationErrors(instance, validationContext, typeValidationAttributes, breakOnFirstError));
		return list;
	}

	private static IEnumerable<ValidationError> getObjectPropertyValidationErrors(object instance, ValidatorContext validationContext, bool validateAllProperties, bool breakOnFirstError)
	{
		IEnumerable<KeyValuePair<ValidatorContext, object>> propertyValues = getPropertyValues(instance, validationContext);
		List<ValidationError> list = new List<ValidationError>();
		foreach (KeyValuePair<ValidatorContext, object> item in propertyValues)
		{
			object value = item.Value;
			if (value is IReactiveProperty reactiveProperty)
			{
				value = reactiveProperty.GetValue();
			}
			IEnumerable<Validator> propertyValidationAttributes = getPropertyValidationAttributes(item.Key);
			if (validateAllProperties)
			{
				list.AddRange(GetValidationErrors(value, item.Key, propertyValidationAttributes, breakOnFirstError));
			}
			else if (propertyValidationAttributes.FirstOrDefault((Validator a) => a is RequiredValidator) is RequiredValidator requiredValidator)
			{
				ValidatorResult validationResult = requiredValidator.GetValidationResult(value, item.Key);
				if (validationResult != ValidatorResult.Success)
				{
					list.Add(new ValidationError(requiredValidator, value, validationResult));
				}
			}
			if (breakOnFirstError && list.Any())
			{
				break;
			}
		}
		return list;
	}

	private static IEnumerable<KeyValuePair<ValidatorContext, object>> getPropertyValues(object instance, ValidatorContext context)
	{
		IEnumerable<PropertyInfo> properties = getProperties(context);
		PropertyInfo[] obj = (properties as PropertyInfo[]) ?? properties.ToArray();
		List<KeyValuePair<ValidatorContext, object>> list = new List<KeyValuePair<ValidatorContext, object>>(obj.Length);
		PropertyInfo[] array = obj;
		foreach (PropertyInfo propertyInfo in array)
		{
			ValidatorContext validatorContext = createValidationContext(instance, context);
			validatorContext.MemberName = propertyInfo.Name;
			if (getPropertyValidationAttributes(validatorContext).Any())
			{
				list.Add(new KeyValuePair<ValidatorContext, object>(validatorContext, propertyInfo.GetValue(instance)));
			}
		}
		return list;
	}

	private static IEnumerable<ValidationError> GetValidationErrors(object value, ValidatorContext validationContext, IEnumerable<Validator> attributes, bool breakOnFirstError)
	{
		if (validationContext == null)
		{
			throw new ArgumentNullException("validationContext");
		}
		List<ValidationError> list = new List<ValidationError>();
		Validator[] array = (attributes as Validator[]) ?? attributes.ToArray();
		RequiredValidator requiredValidator = array.FirstOrDefault((Validator a) => a is RequiredValidator) as RequiredValidator;
		if (requiredValidator != null && !tryValidate(value, validationContext, requiredValidator, out var validationError))
		{
			list.Add(validationError);
			return list;
		}
		Validator[] array2 = array;
		foreach (Validator validator in array2)
		{
			if (!validator.Equals(requiredValidator) && !tryValidate(value, validationContext, validator, out validationError))
			{
				list.Add(validationError);
				if (breakOnFirstError)
				{
					break;
				}
			}
		}
		return list;
	}

	private static bool tryValidate(object value, ValidatorContext validationContext, Validator attribute, out ValidationError validationError)
	{
		if (validationContext == null)
		{
			throw new ArgumentNullException("validationContext");
		}
		if (value is IReactiveProperty reactiveProperty)
		{
			value = reactiveProperty.GetValue();
		}
		ValidatorResult validationResult = attribute.GetValidationResult(value, validationContext);
		if (validationResult != ValidatorResult.Success)
		{
			validationError = new ValidationError(attribute, value, validationResult);
			return false;
		}
		validationError = null;
		return true;
	}

	private static Type getPropertyType(ValidatorContext context)
	{
		Guard.RequireIsNotNull(context, "context");
		Guard.RequireIsNotNull(context.ObjectInstance, "context.ObjectInstance");
		Guard.AssertIsValidString(context.MemberName, "context.MemberName");
		return TypeExtensions.GetProperty(context.ObjectType, context.MemberName).PropertyType;
	}

	private static IEnumerable<Validator> getPropertyValidationAttributes(ValidatorContext context)
	{
		Guard.RequireIsNotNull(context, "context");
		Guard.RequireIsNotNull(context.ObjectInstance, "context.ObjectInstance");
		Guard.AssertIsValidString(context.MemberName, "context.MemberName");
		return TypeExtensions.GetProperty(context.ObjectType, context.MemberName).GetCustomAttributes(typeof(Validator)).Cast<Validator>()
			.AsEnumerable();
	}

	private static IEnumerable<Validator> getTypeValidationAttributes(ValidatorContext context)
	{
		return TypeExtensions.GetProperty(context.ObjectType, context.MemberName).PropertyType.GetCustomAttributes(typeof(Validator)).Cast<Validator>().AsEnumerable();
	}

	private static IEnumerable<PropertyInfo> getProperties(ValidatorContext context)
	{
		Guard.RequireIsNotNull(context, "context");
		Guard.RequireIsNotNull(context.ObjectInstance, "context.ObjectInstance");
		return TypeExtensions.GetProperties(context.ObjectType);
	}
}
