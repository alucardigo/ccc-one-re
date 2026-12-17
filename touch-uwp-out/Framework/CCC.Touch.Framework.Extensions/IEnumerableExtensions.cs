using System;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.Linq;
using System.Threading.Tasks;

namespace CCC.Touch.Framework.Extensions;

public static class IEnumerableExtensions
{
	public static void DisposeItems<T>(this IEnumerable<T> list) where T : class
	{
		foreach (T item in list)
		{
			if (item is IDisposable disposable)
			{
				disposable.Dispose();
			}
		}
	}

	public static void ForEach<T>(this IEnumerable<T> list, Action<T> each)
	{
		foreach (T item in list)
		{
			each(item);
		}
	}

	public static async Task ForEachAsync<T>(this IEnumerable<T> list, Func<T, Task> each)
	{
		foreach (T item in list)
		{
			await each(item);
		}
	}

	public static void ForEach<T>(this IEnumerable<T> list, Action<T, int> each)
	{
		int num = 0;
		foreach (T item in list)
		{
			each(item, num++);
		}
	}

	public static async Task<IEnumerable<T>> WhereAsync<T>(this IEnumerable<T> items, Func<T, Task<bool>> predicate)
	{
		List<T> results = new List<T>();
		foreach (T item in items)
		{
			if (await predicate(item))
			{
				results.Add(item);
			}
		}
		return results;
	}

	public static ObservableCollection<T> ToObservableCollection<T>(this IEnumerable<T> list)
	{
		return new ObservableCollection<T>(list);
	}

	public static string AsCommaSeparatedString<T>(this IEnumerable<T> list)
	{
		IEnumerable<string> values = list.Select((T x) => $"{x}");
		return string.Join(",", values);
	}

	public static IEnumerable<IEnumerable<T>> Chunk<T>(this IEnumerable<T> enumerable, int chunkSize)
	{
		if (chunkSize < 1)
		{
			throw new ArgumentException("chunkSize must be positive");
		}
		IEnumerator<T> e = enumerable.GetEnumerator();
		try
		{
			while (e.MoveNext())
			{
				int remaining = chunkSize;
				Func<bool> innerMoveNext = () => --remaining > 0 && e.MoveNext();
				yield return e.getChunk(innerMoveNext);
				while (innerMoveNext())
				{
				}
			}
		}
		finally
		{
			if (e != null)
			{
				e.Dispose();
			}
		}
	}

	private static IEnumerable<T> getChunk<T>(this IEnumerator<T> e, Func<bool> innerMoveNext)
	{
		do
		{
			yield return e.Current;
		}
		while (innerMoveNext());
	}
}
