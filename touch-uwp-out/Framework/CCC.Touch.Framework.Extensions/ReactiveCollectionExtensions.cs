using System.Collections.Generic;
using CCC.Touch.Framework.Reactive;

namespace CCC.Touch.Framework.Extensions;

public static class ReactiveCollectionExtensions
{
	public static void AddRangeOnScheduler<T>(this ReactiveCollection<T> collection, IEnumerable<T> range)
	{
		foreach (T item in range)
		{
			collection.AddOnScheduler(item);
		}
	}
}
