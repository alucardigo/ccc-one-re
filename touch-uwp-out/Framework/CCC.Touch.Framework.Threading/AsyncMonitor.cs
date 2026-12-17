using System;
using System.Threading;
using System.Threading.Tasks;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Framework.Threading;

public sealed class AsyncMonitor
{
	public struct AsyncMonitorRelease : IDisposable
	{
		private readonly AsyncMonitor _asyncMonitor;

		internal AsyncMonitorRelease(AsyncMonitor asyncMonitor)
		{
			Guard.Require<ArgumentNullException>(asyncMonitor != null);
			_asyncMonitor = asyncMonitor;
		}

		public void Dispose()
		{
			if (_asyncMonitor != null)
			{
				Monitor.Exit(_asyncMonitor._syncRoot);
			}
		}
	}

	private readonly object _syncRoot;

	public AsyncMonitor()
	{
		_syncRoot = new object();
	}

	public Task<IDisposable> TryEnterAsync(ref bool lockTaken)
	{
		Monitor.TryEnter(_syncRoot, 1, ref lockTaken);
		return Task.FromResult((IDisposable)new AsyncMonitorRelease(this));
	}
}
