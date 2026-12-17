using System;
using System.Reactive.Concurrency;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Framework.Reactive;

public static class ReactiveCollectionObservableExtensions
{
	public static ReactiveCollection<T> ToReactiveCollection<T>(this IObservable<T> source)
	{
		Guard.Require<ArgumentNullException>(source != null);
		return new ReactiveCollection<T>(source);
	}

	public static ReactiveCollection<T> ToReactiveCollection<T>(this IObservable<T> source, IScheduler scheduler)
	{
		Guard.Require<ArgumentNullException>(source != null);
		Guard.Require<ArgumentNullException>(scheduler != null);
		return new ReactiveCollection<T>(source, scheduler);
	}
}
