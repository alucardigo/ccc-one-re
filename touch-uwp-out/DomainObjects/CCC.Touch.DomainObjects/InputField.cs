using System;

namespace CCC.Touch.DomainObjects;

public sealed class InputField
{
	private int _id;

	private int _categoryId;

	private string _key;

	private string _name;

	private string _path;

	private string _description;

	private bool _systemRequired;

	private bool _companyRequired;

	private InputFieldDataType _dataType;

	private string _validationRegex;

	private decimal? _minimumValue;

	private decimal? _maximumValue;

	private int? _minimumLength;

	private int? _maximumLength;

	private string _validationErrorMessage;

	private DateTime _modifiedDateTime;

	public int Id
	{
		get
		{
			return _id;
		}
		set
		{
			_id = value;
		}
	}

	public int CategoryId
	{
		get
		{
			return _categoryId;
		}
		set
		{
			_categoryId = value;
		}
	}

	public string Key
	{
		get
		{
			return _key;
		}
		set
		{
			_key = value;
		}
	}

	public string Name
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

	public string Path
	{
		get
		{
			return _path;
		}
		set
		{
			_path = value;
		}
	}

	public string Description
	{
		get
		{
			return _description;
		}
		set
		{
			_description = value;
		}
	}

	public bool IsSystemRequired
	{
		get
		{
			return _systemRequired;
		}
		set
		{
			_systemRequired = value;
		}
	}

	public bool IsCompanyRequired
	{
		get
		{
			return _companyRequired;
		}
		set
		{
			_companyRequired = value;
		}
	}

	public InputFieldDataType DataType
	{
		get
		{
			return _dataType;
		}
		set
		{
			_dataType = value;
		}
	}

	public string ValidationRegex
	{
		get
		{
			return _validationRegex;
		}
		set
		{
			_validationRegex = value;
		}
	}

	public decimal? MinimumValue
	{
		get
		{
			return _minimumValue;
		}
		set
		{
			_minimumValue = value;
		}
	}

	public decimal? MaximumValue
	{
		get
		{
			return _maximumValue;
		}
		set
		{
			_maximumValue = value;
		}
	}

	public int? MaximumLength
	{
		get
		{
			return _maximumLength;
		}
		set
		{
			_maximumLength = value;
		}
	}

	public int? MinimumLength
	{
		get
		{
			return _minimumLength;
		}
		set
		{
			_minimumLength = value;
		}
	}

	public string ValidationErrorMessage
	{
		get
		{
			return _validationErrorMessage;
		}
		set
		{
			_validationErrorMessage = value;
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
}
