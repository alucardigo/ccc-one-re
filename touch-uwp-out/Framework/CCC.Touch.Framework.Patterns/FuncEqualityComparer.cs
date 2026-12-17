using System;
using System.Collections.Generic;

namespace CCC.Touch.Framework.Patterns;

public class FuncEqualityComparer<T> : IEqualityComparer<T>
{
	private readonly Func<T, T, bool> _comparer;

	private readonly Func<T, int> _hash;

	public FuncEqualityComparer(Func<T, T, bool> comparer)
		: this(comparer, (Func<T, int>)((T t) => t.GetHashCode()))
	{
	}

	public FuncEqualityComparer(Func<T, T, bool> comparer, Func<T, int> hash)
	{
		_comparer = comparer;
		_hash = hash;
	}

	public bool Equals(T x, T y)
	{
		return _comparer(x, y);
	}

	public int GetHashCode(T obj)
	{
		return _hash(obj);
	}
}
