using System;

namespace CCC.Touch.Framework.ComponentModel;

public class PropertyChangingEventArgs : EventArgs
{
	public string PropertyName { get; private set; }

	public PropertyChangingEventArgs(string propertyName)
	{
		PropertyName = propertyName;
	}
}
