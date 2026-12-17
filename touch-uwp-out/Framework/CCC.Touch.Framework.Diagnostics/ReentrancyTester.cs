using System.Collections.Concurrent;

namespace CCC.Touch.Framework.Diagnostics;

public class ReentrancyTester
{
	private readonly ConcurrentDictionary<string, long> _counts = new ConcurrentDictionary<string, long>();

	public void Enter(string key)
	{
		lock (_counts)
		{
			long value = _counts.GetOrAdd(key, 0L);
			value++;
			_counts.AddOrUpdate(key, value, (string k, long v) => value);
		}
	}

	public void Assert(string key)
	{
		lock (_counts)
		{
			if (_counts.GetOrAdd(key, 0L) > 1)
			{
				throw new CCCException("Reentrancy detected.");
			}
		}
	}

	public bool IsReentrancyDetected(string key)
	{
		lock (_counts)
		{
			return _counts.GetOrAdd(key, 0L) > 1;
		}
	}

	public void Exit(string key)
	{
		lock (_counts)
		{
			long value = _counts.GetOrAdd(key, 0L);
			value--;
			_counts.AddOrUpdate(key, value, (string k, long v) => value);
		}
	}
}
