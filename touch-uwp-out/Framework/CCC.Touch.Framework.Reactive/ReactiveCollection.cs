using System;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.Reactive.Concurrency;
using System.Reactive.Disposables;
using System.Reactive.Linq;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Framework.Reactive;

public class ReactiveCollection<T> : ObservableCollection<T>, IDisposable
{
	private readonly IDisposable _subscription;

	private readonly IScheduler _scheduler;

	public ReactiveCollection()
		: this((IScheduler)Scheduler.Default)
	{
	}

	public ReactiveCollection(IScheduler scheduler)
	{
		Guard.Require<ArgumentNullException>(scheduler != null);
		_scheduler = scheduler;
		_subscription = Disposable.Empty;
	}

	public ReactiveCollection(IObservable<T> source)
		: this(source, (IScheduler)Scheduler.Default)
	{
		Guard.Require<ArgumentNullException>(source != null);
	}

	public ReactiveCollection(IObservable<T> source, IScheduler scheduler)
	{
		Guard.Require<ArgumentNullException>(source != null);
		Guard.Require<ArgumentNullException>(scheduler != null);
		_scheduler = scheduler;
		_subscription = source.ObserveOn(scheduler).Subscribe(Add);
	}

	public void AddOnScheduler(T item)
	{
		_scheduler.Schedule(() =>
		{
			Add(item);
		});
	}

	public void AddRangeOnScheduler(IEnumerable<T> items)
	{
		foreach (T item in items)
		{
			T closure = item;
			_scheduler.Schedule(() =>
			{
				Add(closure);
			});
		}
	}

	public void ClearOnScheduler()
	{
		_scheduler.Schedule(Clear);
	}

	public IObservable<T> GetOnScheduler(int index)
	{
		Guard.Require<ArgumentOutOfRangeException>(index >= 0);
		IObservable<T> observable = Observable.Start(() => base[index], _scheduler);
		Guard.Require(observable != null, "result");
		return observable;
	}

	public void InsertOnScheduler(int index, T item)
	{
		Guard.Require<ArgumentOutOfRangeException>(index >= 0);
		_scheduler.Schedule(() =>
		{
			Insert(index, item);
		});
	}

	public void MoveOnScheduler(int oldIndex, int newIndex)
	{
		Guard.Require<ArgumentOutOfRangeException>(oldIndex >= 0);
		Guard.Require<ArgumentOutOfRangeException>(newIndex >= 0);
		_scheduler.Schedule(() =>
		{
			Move(oldIndex, newIndex);
		});
	}

	public void RemoveOnScheduler(T item)
	{
		_scheduler.Schedule(() =>
		{
			Remove(item);
		});
	}

	public void RemoveAtOnScheduler(int index)
	{
		Guard.Require<ArgumentOutOfRangeException>(index >= 0);
		_scheduler.Schedule(() =>
		{
			RemoveAt(index);
		});
	}

	public void SetOnScheduler(int index, T value)
	{
		Guard.Require<ArgumentOutOfRangeException>(index >= 0);
		_scheduler.Schedule(() =>
		{
			base[index] = value;
		});
	}

	public void Dispose()
	{
		_subscription.Dispose();
	}
}
