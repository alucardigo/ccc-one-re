using System;
using System.Reactive.Disposables;

namespace CCC.Touch.Framework;

public abstract class CompositeObject : IDisposing, ICompositeDisposable, IDisposable
{
	private readonly CompositeDisposable _subscriptions = new CompositeDisposable();

	public bool IsDisposed { get; private set; }

	public event EventHandler Disposing;

	public bool ContainsSubscription(IDisposable disposable)
	{
		return _subscriptions.Contains(disposable);
	}

	public void AddSubscription(IDisposable disposable)
	{
		_subscriptions.Add(disposable);
	}

	public void Dispose()
	{
		if (!IsDisposed)
		{
			onDisposing();
			Dispose(disposing: true);
			GC.SuppressFinalize(this);
			IsDisposed = true;
		}
	}

	public void RemoveSubscription(IDisposable disposable)
	{
		_subscriptions.Remove(disposable);
	}

	public void DisposeSubscriptions()
	{
		if (!_subscriptions.IsDisposed)
		{
			_subscriptions.Dispose();
		}
	}

	protected virtual void Dispose(bool disposing)
	{
		if (!IsDisposed)
		{
			DisposeSubscriptions();
			IsDisposed = true;
			GC.SuppressFinalize(true);
		}
	}

	private void onDisposing()
	{
		Disposing?.Invoke(this, EventArgs.Empty);
	}
}
