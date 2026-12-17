using System;

namespace CCC.Touch.Framework.Patterns.Eventing;

public class NullableDataEventArgs<TData> : EventArgs
{
	private TData _data;

	public TData Data => _data;

	public NullableDataEventArgs(TData data)
	{
		_data = data;
	}

	public override string ToString()
	{
		return typeof(TData).ToString();
	}
}
