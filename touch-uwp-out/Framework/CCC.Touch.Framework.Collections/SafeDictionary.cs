using System;
using System.Collections.Generic;
using System.Linq;

namespace CCC.Touch.Framework.Collections;

public class SafeDictionary<TKey, TValue> : IDisposable
{
	private readonly Dictionary<TKey, TValue> _dictionary = new Dictionary<TKey, TValue>();

	private readonly object _syncRoot = new object();

	public TValue this[TKey key]
	{
		set
		{
			lock (_syncRoot)
			{
				if (_dictionary.TryGetValue(key, out var value2) && value2 is IDisposable disposable)
				{
					disposable.Dispose();
				}
				_dictionary[key] = value;
			}
		}
	}

	public IEnumerable<TKey> Keys => _dictionary.Keys;

	public void Dispose()
	{
		Dispose(disposing: true);
		GC.SuppressFinalize(this);
	}

	public void Clear()
	{
		lock (_syncRoot)
		{
			_dictionary.Clear();
		}
	}

	public bool Remove(TKey key)
	{
		lock (_syncRoot)
		{
			return _dictionary.Remove(key);
		}
	}

	public bool TryGetValue(TKey key, out TValue value)
	{
		lock (_syncRoot)
		{
			return _dictionary.TryGetValue(key, out value);
		}
	}

	protected virtual void Dispose(bool disposing)
	{
		if (!disposing)
		{
			return;
		}
		lock (_syncRoot)
		{
			foreach (IDisposable item in (IEnumerable<IDisposable>)_dictionary.Values.Where((TValue o) => o is IDisposable).Cast<IDisposable>().ToArray())
			{
				item.Dispose();
			}
			_dictionary.Clear();
		}
	}
}
