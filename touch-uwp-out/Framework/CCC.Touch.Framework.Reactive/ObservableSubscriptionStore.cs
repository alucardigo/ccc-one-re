using System;
using System.Collections.Generic;

namespace CCC.Touch.Framework.Reactive;

public class ObservableSubscriptionStore : IDisposable
{
	private readonly Dictionary<object, IDisposable> _subscriptions = new Dictionary<object, IDisposable>();

	public void Subscribe<T>(IObservable<T> observable, Action<T> onNext)
	{
		if (!_subscriptions.ContainsKey(observable))
		{
			observable.Subscribe(onNext);
		}
	}

	public void Unsubscribe<T>(IObservable<T> observable)
	{
		if (_subscriptions.TryGetValue(observable, out var value))
		{
			value.Dispose();
			_subscriptions.Remove(observable);
		}
	}

	public void Dispose()
	{
		foreach (IDisposable value in _subscriptions.Values)
		{
			value.Dispose();
		}
		_subscriptions.Clear();
	}
}
