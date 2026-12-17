using System;
using System.Collections.Generic;

namespace CCC.Touch.DomainObjects;

public sealed class InputFieldCategory : ConfigurableListBase, IKeyable<string>
{
	public const string DefaultAction = "Default";

	private string _name;

	private string _action;

	private string _desc;

	private DateTime _modifiedDateTime;

	private Dictionary<string, InputField> _fields = new Dictionary<string, InputField>();

	public override string Name
	{
		get
		{
			return _name;
		}
		set
		{
			_name = value;
		}
	}

	public string Action
	{
		get
		{
			return _action;
		}
		set
		{
			_action = value;
		}
	}

	public string Description
	{
		get
		{
			return _desc;
		}
		set
		{
			_desc = value;
		}
	}

	public DateTime ModifiedDateTime
	{
		get
		{
			return _modifiedDateTime;
		}
		set
		{
			_modifiedDateTime = value;
		}
	}

	public Dictionary<string, InputField> Fields
	{
		get
		{
			return _fields;
		}
		set
		{
			_fields = value;
		}
	}

	public string Key => BuildCategoryKey(Name, Action);

	public static string BuildCategoryKey(string categoryName, string categoryAction)
	{
		if (string.IsNullOrEmpty(categoryAction))
		{
			return string.Format("{0}-{1}", new object[2] { categoryName, "Default" });
		}
		return string.Format("{0}-{1}", new object[2] { categoryName, categoryAction });
	}
}
