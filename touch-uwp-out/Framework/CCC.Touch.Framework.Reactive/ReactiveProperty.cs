using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Linq;
using System.Linq.Expressions;
using System.Reactive.Concurrency;
using System.Reactive.Disposables;
using System.Reactive.Linq;
using System.Reactive.Subjects;
using System.Reflection;
using CCC.Touch.Framework.ComponentModel;
using CCC.Touch.Framework.ComponentModel.Validation;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.Framework.Reactive;

public class ReactiveProperty<T> : IObservable<T>, IReactiveProperty<T>, IReactiveProperty, INotifyPropertyChanged, IDisposable
{
	private readonly IDisposable _raiseSubscription;

	private readonly Subject<T> _secondTrigger = new Subject<T>();

	private readonly IObservable<T> _source;

	private readonly IDisposable _sourceDisposable;

	private readonly Subject<bool> _pauser = new Subject<bool>();

	private bool _isDisposed;

	private T _latestValue;

	private ValidatorContext _validationContext;

	private Validator[] _attributes;

	private T _previousValue;

	public T PreviousValue => _previousValue;

	public T Value
	{
		get
		{
			return _latestValue;
		}
		set
		{
			if (!_isDisposed && !EqualityHelper.IsEqual(_latestValue, value))
			{
				_secondTrigger.OnNext(value);
			}
		}
	}

	public event PropertyChangedEventHandler PropertyChanged;

	public event CCC.Touch.Framework.ComponentModel.PropertyChangingEventHandler PropertyChanging;

	public ReactiveProperty(T initialValue = default(T), ReactivePropertyMode mode = ReactivePropertyMode.DistinctUntilChanged | ReactivePropertyMode.RaiseLatestValueOnSubscribe, IObservable<T> source = null, IScheduler raiseEventScheduler = null)
	{
		if (raiseEventScheduler == null)
		{
			raiseEventScheduler = Scheduler.Default;
		}
		if (source == null)
		{
			source = Observable.Never<T>();
		}
		_previousValue = default;
		_latestValue = initialValue;
		IObservable<T> source2 = source.Merge(_secondTrigger);
		if (mode.HasFlag(ReactivePropertyMode.DistinctUntilChanged))
		{
			source2 = source2.DistinctUntilChanged();
		}
		source2 = source2.Do((T x) =>
		{
			onPropertyChanging(new CCC.Touch.Framework.ComponentModel.PropertyChangingEventArgs("Value"));
			_previousValue = _latestValue;
			_latestValue = x;
		});
		IConnectableObservable<T> connectableObservable = (mode.HasFlag(ReactivePropertyMode.RaiseLatestValueOnSubscribe) ? source2.Publish(initialValue) : source2.Publish());
		_source = connectableObservable.Pausable(_pauser);
		_raiseSubscription = connectableObservable.ObserveOn(raiseEventScheduler).Subscribe((T x) =>
		{
			onPropertyChanged(SingletonPropertyChangedEventArgs.Value);
		});
		_sourceDisposable = connectableObservable.Connect();
	}

	public void Dispose()
	{
		if (!_isDisposed)
		{
			_isDisposed = true;
			_secondTrigger.Dispose();
			_raiseSubscription.Dispose();
			_sourceDisposable.Dispose();
		}
	}

	public IDisposable Subscribe(IObserver<T> observer)
	{
		return _source.Subscribe(observer);
	}

	object IReactiveProperty.GetValue()
	{
		return Value;
	}

	T IReactiveProperty<T>.GetValue()
	{
		return Value;
	}

	public ReactiveProperty<T> SetValidateAttribute(Expression<Func<ReactiveProperty<T>>> selfSelector)
	{
		Guard.Require<ArgumentNullException>(selfSelector != null);
		_attributes = CustomAttributeExtensions.GetCustomAttributes(((MemberExpression)selfSelector.Body).Member, typeof(Validator), inherit: true).Cast<Validator>().ToArray();
		return this;
	}

	public IDisposable SuspendNotification()
	{
		_pauser.OnNext(value: true);
		return Disposable.Create(() =>
		{
			_pauser.OnNext(value: false);
		});
	}

	public void Undo(bool suspendNotification = true)
	{
		IDisposable disposable2;
		if (!suspendNotification)
		{
			IDisposable disposable = new CompositeDisposable();
			disposable2 = disposable;
		}
		else
		{
			disposable2 = SuspendNotification();
		}
		using (disposable2)
		{
			Value = PreviousValue;
		}
	}

	public override string ToString()
	{
		return "ReactiveProperty:" + ((_latestValue == null) ? "null" : string.Concat("{", _latestValue.GetType().Name, ":", _latestValue, "}"));
	}

	public ValidatorResult Validate(ValidatorContext outerContext)
	{
		if (_validationContext == null)
		{
			_validationContext = new ValidatorContext(this)
			{
				MemberName = "Value",
				DisplayName = outerContext.DisplayName
			};
		}
		Validator[] attributes = _attributes;
		for (int i = 0; i < attributes.Length; i++)
		{
			ValidatorResult validationResult = attributes[i].GetValidationResult(Value, _validationContext);
			if (validationResult != ValidatorResult.Success)
			{
				return validationResult;
			}
		}
		return ValidatorResult.Success;
	}

	private void onPropertyChanging(CCC.Touch.Framework.ComponentModel.PropertyChangingEventArgs e)
	{
		if (PropertyChanging != null)
		{
			PropertyChanging(this, e);
		}
	}

	private void onPropertyChanged(PropertyChangedEventArgs e)
	{
		if (PropertyChanged != null)
		{
			PropertyChanged(this, e);
		}
	}
}
public static class ReactiveProperty
{
	internal static class AccessorCache<TType>
	{
		private static Dictionary<string, Delegate> getCache = new Dictionary<string, Delegate>();

		private static Dictionary<string, Delegate> setCache = new Dictionary<string, Delegate>();

		public static Func<TType, TProperty> LookupGet<TProperty>(Expression<Func<TType, TProperty>> propertySelector, out string propertyName)
		{
			Guard.Require<ArgumentNullException>(propertySelector != null);
			propertyName = ((MemberExpression)propertySelector.Body).Member.Name;
			Delegate value;
			lock (getCache)
			{
				if (!getCache.TryGetValue(propertyName, out value))
				{
					value = propertySelector.Compile();
					getCache.Add(propertyName, value);
				}
			}
			return (Func<TType, TProperty>)value;
		}

		public static Action<TType, TProperty> LookupSet<TProperty>(Expression<Func<TType, TProperty>> propertySelector, out string propertyName)
		{
			Guard.Require<ArgumentNullException>(propertySelector != null);
			propertyName = ((MemberExpression)propertySelector.Body).Member.Name;
			Delegate value;
			lock (setCache)
			{
				if (!setCache.TryGetValue(propertyName, out value))
				{
					value = PropertyInfoExtensions.GetSetMethod((PropertyInfo)((MemberExpression)propertySelector.Body).Member).CreateDelegate(typeof(Action<TType, TProperty>));
					setCache.Add(propertyName, value);
				}
			}
			return (Action<TType, TProperty>)value;
		}
	}

	public static ReactiveProperty<TProperty> FromObject<TTarget, TProperty>(TTarget target, ICompositeDisposable register, Expression<Func<TTarget, TProperty>> propertySelector, ReactivePropertyMode mode = ReactivePropertyMode.DistinctUntilChanged | ReactivePropertyMode.RaiseLatestValueOnSubscribe)
	{
		Guard.Require<ArgumentNullException>(target != null, "target");
		Guard.Require<ArgumentNullException>(propertySelector != null, "target");
		return FromObject(target, register, propertySelector, Scheduler.Default, mode);
	}

	public static ReactiveProperty<TProperty> FromObject<TTarget, TProperty>(TTarget target, ICompositeDisposable register, Expression<Func<TTarget, TProperty>> propertySelector, IScheduler raiseEventScheduler, ReactivePropertyMode mode = ReactivePropertyMode.DistinctUntilChanged | ReactivePropertyMode.RaiseLatestValueOnSubscribe)
	{
		Guard.Require<ArgumentNullException>(target != null, "target");
		Guard.Require<ArgumentNullException>(propertySelector != null, "target");
		Func<TTarget, TProperty> func = AccessorCache<TTarget>.LookupGet(propertySelector, out var propertyName);
		Action<TTarget, TProperty> setter = AccessorCache<TTarget>.LookupSet(propertySelector, out propertyName);
		ReactiveProperty<TProperty> reactiveProperty = new ReactiveProperty<TProperty>(func(target), mode, null, raiseEventScheduler);
		reactiveProperty.Subscribe((TProperty x) =>
		{
			setter(target, x);
		});
		if (register != null)
		{
			reactiveProperty.RegisterWith(register);
		}
		return reactiveProperty;
	}

	public static ReactiveProperty<TResult> FromObject<TTarget, TProperty, TResult>(TTarget target, ICompositeDisposable register, Expression<Func<TTarget, TProperty>> propertySelector, Func<TProperty, TResult> convert, Func<TResult, TProperty> convertBack, ReactivePropertyMode mode = ReactivePropertyMode.DistinctUntilChanged | ReactivePropertyMode.RaiseLatestValueOnSubscribe)
	{
		Guard.Require<ArgumentNullException>(target != null, "target");
		Guard.Require<ArgumentNullException>(propertySelector != null, "propertySelector");
		Guard.Require<ArgumentNullException>(convert != null, "convert");
		Guard.Require<ArgumentNullException>(convertBack != null, "convertBack");
		return FromObject(target, register, propertySelector, convert, convertBack, Scheduler.Default, mode);
	}

	public static ReactiveProperty<TResult> FromObject<TTarget, TProperty, TResult>(TTarget target, ICompositeDisposable register, Expression<Func<TTarget, TProperty>> propertySelector, Func<TProperty, TResult> convert, Func<TResult, TProperty> convertBack, IScheduler raiseEventScheduler, ReactivePropertyMode mode = ReactivePropertyMode.DistinctUntilChanged | ReactivePropertyMode.RaiseLatestValueOnSubscribe)
	{
		Guard.Require<ArgumentNullException>(target != null, "target");
		Guard.Require<ArgumentNullException>(propertySelector != null, "propertySelector");
		Guard.Require<ArgumentNullException>(convert != null, "convert");
		Guard.Require<ArgumentNullException>(convertBack != null, "convertBack");
		Func<TTarget, TProperty> func = AccessorCache<TTarget>.LookupGet(propertySelector, out var propertyName);
		Action<TTarget, TProperty> setter = AccessorCache<TTarget>.LookupSet(propertySelector, out propertyName);
		ReactiveProperty<TResult> reactiveProperty = new ReactiveProperty<TResult>(convert(func(target)), mode, null, raiseEventScheduler);
		reactiveProperty.Select(convertBack).Subscribe((TProperty x) =>
		{
			setter(target, x);
		});
		if (register != null)
		{
			reactiveProperty.RegisterWith(register);
		}
		return reactiveProperty;
	}

	public static ReactiveProperty<T> ToReactiveProperty<T>(this IObservable<T> source, ICompositeDisposable register, IScheduler raiseEventScheduler = null, T initialValue = default(T), ReactivePropertyMode mode = ReactivePropertyMode.DistinctUntilChanged | ReactivePropertyMode.RaiseLatestValueOnSubscribe)
	{
		Guard.Require<ArgumentNullException>(source != null, "source");
		ReactiveProperty<T> reactiveProperty = new ReactiveProperty<T>(initialValue, mode, source, raiseEventScheduler);
		if (register != null)
		{
			reactiveProperty.RegisterWith(register);
		}
		return reactiveProperty;
	}
}
