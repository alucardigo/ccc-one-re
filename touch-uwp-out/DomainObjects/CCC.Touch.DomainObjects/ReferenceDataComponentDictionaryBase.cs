using System;
using System.Collections.Generic;
using System.Linq;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects;

public abstract class ReferenceDataComponentDictionaryBase<TKey, TValue> : IReferenceData where TKey : IComparable where TValue : ConfigurableListBase, IKeyable<TKey>
{
	private IDictionary<TKey, TValue> _dictionary = new Dictionary<TKey, TValue>();

	private List<TValue> _valueList = new List<TValue>();

	private DateTime _modifiedDateTime = ReferenceDataComponent.MinModifiedDateTime;

	public bool IsObsolete { get; set; }

	public IDictionary<TKey, TValue> Dictionary => _dictionary;

	public List<TValue> ValueList
	{
		get
		{
			return _valueList;
		}
		set
		{
			_valueList = value;
			_dictionary = value.ToDictionary((TValue x) => x.Key);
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

	protected ReferenceDataComponentDictionaryBase()
	{
	}

	protected ReferenceDataComponentDictionaryBase(IEnumerable<TValue> list, DateTime modifiedDateTime)
	{
		_modifiedDateTime = modifiedDateTime;
		_dictionary = list.ToDictionary((TValue x) => x.Key);
		_valueList = list.ToList();
	}

	public void Add(TValue value)
	{
		_dictionary.Add(value.Key, value);
		_valueList.Add(value);
		_valueList.Sort();
	}

	public List<TValue> GetMergedList(TValue valueToMerge)
	{
		List<TValue> list = new List<TValue>();
		foreach (TValue value in _valueList)
		{
			if (valueToMerge != null && value.Key.CompareTo(valueToMerge.Key) == 0)
			{
				if (JsonSerializer.Serialize(value) == JsonSerializer.Serialize(valueToMerge))
				{
					list.Add(value);
					continue;
				}
				IsObsolete = true;
				list.Add(valueToMerge);
			}
			else if (value.IsActive)
			{
				list.Add(value);
			}
		}
		if (valueToMerge != null && !_dictionary.ContainsKey(valueToMerge.Key))
		{
			IsObsolete = true;
			list.Add(valueToMerge);
			list.Sort();
		}
		return list;
	}

	public List<TValue> GetActiveList()
	{
		List<TValue> list = new List<TValue>();
		foreach (TValue value in _valueList)
		{
			if (value.IsActive)
			{
				list.Add(value);
			}
		}
		list.Sort();
		return list;
	}
}
