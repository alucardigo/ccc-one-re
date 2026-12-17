using System;
using System.Collections.Generic;
using System.Linq;
using CCC.Touch.Framework.Patterns;

namespace CCC.Touch.Framework.Extensions;

public static class SequenceExtensions
{
	public static bool SequenceEqual<T>(this IEnumerable<T> first, IEnumerable<T> second, Func<T, T, bool> comparer)
	{
		return first.SequenceEqual(second, new FuncEqualityComparer<T>(comparer));
	}

	public static bool SequenceEqual<T>(this IEnumerable<T> first, IEnumerable<T> second, Func<T, T, bool> comparer, Func<T, int> hash)
	{
		return first.SequenceEqual(second, new FuncEqualityComparer<T>(comparer, hash));
	}
}
