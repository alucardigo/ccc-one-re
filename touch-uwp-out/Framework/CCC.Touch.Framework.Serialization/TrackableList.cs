using System;
using System.Collections.Generic;

namespace CCC.Touch.Framework.Serialization;

public class TrackableList<T> : List<T>
{
	public Guid ClientID { get; set; }

	public TrackableFlag TrackingFlag { get; set; }

	public TrackableList()
	{
		ClientID = Guid.NewGuid();
	}

	public TrackableList(IEnumerable<T> collection)
		: base(collection)
	{
		ClientID = Guid.NewGuid();
	}

	public new void Add(T item)
	{
		base.Add(item);
		TrackingFlag = TrackableFlag.Updated;
	}

	public new void Remove(T item)
	{
		base.Remove(item);
		TrackingFlag = TrackableFlag.Updated;
	}
}
