using System;
using System.Collections.Generic;
using System.Linq;

namespace CCC.Touch.Framework.Extensions;

public static class IListExtensions
{
	public static int BinarySearch<T>(this IList<T> collection, T value, IComparer<T> comparer = null)
	{
		T[] array = new T[collection.Count];
		collection.CopyTo(array, 0);
		return Array.BinarySearch(array, value, comparer);
	}

	public static void AddWhere<T>(this List<T> collection, IEnumerable<T> values, Func<T, bool> predicate)
	{
		IEnumerable<T> enumerable = values.Where(predicate);
		T[] array = (enumerable as T[]) ?? enumerable.ToArray();
		if (array.Any())
		{
			collection.AddRange(array);
		}
	}

	public static void AddWhere<T>(this List<T> collection, Func<T, bool> predicate, params T[] values)
	{
		IEnumerable<T> enumerable = values.Where(predicate);
		T[] array = (enumerable as T[]) ?? enumerable.ToArray();
		if (array.Any())
		{
			collection.AddRange(array);
		}
	}
}
