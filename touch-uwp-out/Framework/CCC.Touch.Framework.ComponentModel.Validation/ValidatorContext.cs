using System;
using System.Collections.Generic;
using System.ComponentModel.DataAnnotations;
using System.Reflection;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.Framework.ComponentModel.Validation;

public sealed class ValidatorContext
{
	private readonly object _objectInstance;

	private readonly Dictionary<object, object> _items;

	private string _memberName;

	private string _displayName;

	public object ObjectInstance => _objectInstance;

	public Type ObjectType => ObjectInstance.GetType();

	public string DisplayName
	{
		get
		{
			if (!string.IsNullOrEmpty(_displayName))
			{
				return _displayName;
			}
			_displayName = GetDisplayName();
			if (!string.IsNullOrEmpty(_displayName))
			{
				return _displayName;
			}
			_displayName = MemberName;
			if (string.IsNullOrEmpty(_displayName))
			{
				_displayName = ObjectType.Name;
			}
			return _displayName;
		}
		set
		{
			if (string.IsNullOrEmpty(value))
			{
				throw new ArgumentNullException("value");
			}
			_displayName = value;
		}
	}

	public string MemberName
	{
		get
		{
			return _memberName;
		}
		set
		{
			_memberName = value;
		}
	}

	public IDictionary<object, object> Items => _items;

	public ValidatorContext(object instance)
		: this(instance, null)
	{
	}

	public ValidatorContext(object instance, IDictionary<object, object> items)
	{
		if (instance == null)
		{
			throw new ArgumentNullException("instance");
		}
		_items = ((items != null) ? new Dictionary<object, object>(items) : new Dictionary<object, object>());
		_objectInstance = instance;
	}

	private string GetDisplayName()
	{
		string text = string.Empty;
		if (string.IsNullOrEmpty(MemberName))
		{
			return text;
		}
		DisplayAttribute customAttribute = TypeExtensions.GetProperty(ObjectType, MemberName).GetCustomAttribute<DisplayAttribute>();
		if (customAttribute != null)
		{
			text = customAttribute.GetName();
		}
		return text ?? MemberName;
	}
}
