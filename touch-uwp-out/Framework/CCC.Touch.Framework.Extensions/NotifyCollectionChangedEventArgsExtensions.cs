using System;
using System.Collections.Specialized;
using System.Linq;

namespace CCC.Touch.Framework.Extensions;

public static class NotifyCollectionChangedEventArgsExtensions
{
	public static void ForEachNewItemOfType<T>(this NotifyCollectionChangedEventArgs args, Action<T> action)
	{
		if (args.NewItems == null)
		{
			return;
		}
		foreach (T item in args.NewItems.OfType<T>())
		{
			action(item);
		}
	}

	public static void ForEachOldItemOfType<T>(this NotifyCollectionChangedEventArgs args, Action<T> action)
	{
		if (args.OldItems == null)
		{
			return;
		}
		foreach (T item in args.OldItems.OfType<T>())
		{
			action(item);
		}
	}

	public static void ForEachNewItemOfType<T, TResult>(this NotifyCollectionChangedEventArgs args, Func<T, TResult> func)
	{
		if (args.NewItems == null)
		{
			return;
		}
		foreach (T item in args.NewItems.OfType<T>())
		{
			func(item);
		}
	}

	public static void ForEachOldItemOfType<T, TResult>(this NotifyCollectionChangedEventArgs args, Func<T, TResult> func)
	{
		if (args.OldItems == null)
		{
			return;
		}
		foreach (T item in args.OldItems.OfType<T>())
		{
			func(item);
		}
	}
}
