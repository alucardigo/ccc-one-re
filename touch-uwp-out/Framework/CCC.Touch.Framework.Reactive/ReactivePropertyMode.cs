using System;

namespace CCC.Touch.Framework.Reactive;

[Flags]
public enum ReactivePropertyMode
{
	None = 0,
	DistinctUntilChanged = 1,
	RaiseLatestValueOnSubscribe = 2
}
