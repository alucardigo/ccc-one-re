using System;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Framework.Patterns.Eventing;

public class DataEventArgs<TData> : EventArgs
{
	private TData _data;

	public TData Data => _data;

	public DataEventArgs(TData data)
	{
		Guard.RequireIsNotNull(data, "data");
		_data = data;
	}

	public override string ToString()
	{
		return typeof(TData).ToString();
	}
}
