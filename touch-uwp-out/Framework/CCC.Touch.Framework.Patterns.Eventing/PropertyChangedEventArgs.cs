using System;

namespace CCC.Touch.Framework.Patterns.Eventing;

public class PropertyChangedEventArgs<T> : EventArgs
{
	public T OriginalValue { get; private set; }

	public T NewValue { get; private set; }

	public PropertyChangedEventArgs(T newValue, T originalValue = default(T))
	{
		OriginalValue = originalValue;
		NewValue = newValue;
	}
}
