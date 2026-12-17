using System;
using System.Collections.Generic;
using System.Linq;

namespace CCC.Touch.DomainObjects.ReferenceData;

public abstract class ReferenceDataComponentListBase<T> : IReferenceData
{
	private IList<T> _list;

	private DateTime _modifiedDateTime = ReferenceDataComponent.MinModifiedDateTime;

	public IList<T> List
	{
		get
		{
			return _list;
		}
		set
		{
			_list = value;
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

	protected ReferenceDataComponentListBase()
	{
		_list = new List<T>();
		_modifiedDateTime = ReferenceDataComponent.MinModifiedDateTime;
	}

	protected ReferenceDataComponentListBase(IEnumerable<T> list, DateTime modifiedDateTime)
	{
		_list = list.ToList();
		_modifiedDateTime = modifiedDateTime;
	}
}
