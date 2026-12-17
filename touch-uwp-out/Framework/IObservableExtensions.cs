using System;
using System.Reactive.Disposables;
using System.Reactive.Linq;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics.Tracing;
using CCC.Touch.Framework.Reflection;

public static class IObservableExtensions
{
	public static IObservable<T> Pausable<T>(this IObservable<T> source, IObservable<bool> pauser)
	{
		return Observable.Create((IObserver<T> o) =>
		{
			IDisposable disposable = source.Publish((IObservable<T> ps) =>
			{
				Func<bool, IObservable<T>> selector = (bool b) => b ? Observable.Empty<T>() : source.AsObservable();
				return pauser.StartWith(default(bool)).DistinctUntilChanged().Select(selector)
					.Switch();
			}).Subscribe(o);
			return new CompositeDisposable(disposable);
		});
	}

	public static IDisposable SubscribeWeak<T, TTarget>(this IObservable<T> observable, TTarget target, Action<TTarget, T> onNext) where TTarget : class
	{
		DelegateReference reference = new DelegateReference(onNext, keepReferenceAlive: true);
		WeakReference targetReference = new WeakReference(target);
		Type targetType = target.GetType();
		IDisposable subscription = null;
		subscription = observable.Subscribe((T item) =>
		{
			Action<TTarget, T> action = (Action<TTarget, T>)reference.Target;
			if (targetReference.IsAlive && action != null)
			{
				TTarget arg = targetReference.Target as TTarget;
				action(arg, item);
			}
			else
			{
				Tracer.Debug(string.Concat("Target type ", targetType, " was not found for a SubscribeWeak callback."));
				if (subscription != null)
				{
					subscription.Dispose();
				}
			}
		});
		if (target is ICompositeDisposable parent)
		{
			subscription.RegisterWith(parent);
		}
		return subscription;
	}
}
