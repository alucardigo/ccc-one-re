using System.ComponentModel;

namespace CCC.Touch.Framework.Reactive;

internal class SingletonPropertyChangedEventArgs
{
	public static readonly PropertyChangedEventArgs Value = new PropertyChangedEventArgs("Value");
}
