using System;
using CCC.Touch.Framework;

public static class DisposableExtensions
{
	public static IDisposable RegisterWith(this IDisposable disposable, ICompositeDisposable parent)
	{
		if (parent.ContainsSubscription(disposable))
		{
			return disposable;
		}
		parent.AddSubscription(disposable);
		return disposable;
	}

	public static IDisposable UnregisterWith(this IDisposable disposable, ICompositeDisposable parent)
	{
		parent.RemoveSubscription(disposable);
		return disposable;
	}

	public static void SafeDispose(this IDisposable disposable)
	{
		disposable?.Dispose();
	}
}
