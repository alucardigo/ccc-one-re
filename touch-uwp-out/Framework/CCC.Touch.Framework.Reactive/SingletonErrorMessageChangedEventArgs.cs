using System.ComponentModel;

namespace CCC.Touch.Framework.Reactive;

internal class SingletonErrorMessageChangedEventArgs
{
	public static readonly PropertyChangedEventArgs Value = new PropertyChangedEventArgs("ErrorMessage");
}
