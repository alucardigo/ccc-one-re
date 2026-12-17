using System;
using System.Collections.Generic;

namespace CCC.Touch.Framework.Collections;

public class GenericComparer<T> : IComparer<T>, IEqualityComparer<T>
{
	private readonly Func<T, object> _compareFunc;

	public GenericComparer(Func<T, object> compareFunc)
	{
		_compareFunc = compareFunc;
	}

	public int Compare(T x, T y)
	{
		object a = _compareFunc(x);
		object b = _compareFunc(y);
		return Comparer.Default.Compare(a, b);
	}

	public bool Equals(T x, T y)
	{
		return EqualityHelper.IsEqual(x, y);
	}

	public int GetHashCode(T obj)
	{
		return obj.GetHashCode();
	}
}
