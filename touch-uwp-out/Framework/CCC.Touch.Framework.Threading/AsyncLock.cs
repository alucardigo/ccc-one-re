using System;
using System.Collections.Generic;
using System.Runtime.CompilerServices;
using System.Threading;
using System.Threading.Tasks;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Framework.Threading;

public sealed class AsyncLock
{
	public struct AsyncLockReleaser : IDisposable
	{
		private bool _inList;

		private readonly AsyncLock _asyncLock;

		internal AsyncLockReleaser(AsyncLock asyncLock, bool inList = true)
		{
			Guard.Require<ArgumentNullException>(asyncLock != null);
			_asyncLock = asyncLock;
			_inList = inList;
		}

		public void Dispose()
		{
			if (_asyncLock != null && _asyncLock._semaphore.Release() == 1 && _inList)
			{
				_asyncLock.removeFromList();
			}
		}
	}

	private readonly AsyncSemaphore _semaphore;

	private readonly Task<AsyncLockReleaser> _asyncLockReleaser;

	private static readonly object _syncLock = new object();

	private static readonly List<AsyncLock> _oustandingLocks = new List<AsyncLock>();

	public static AsyncLock[] OutstandingLocks
	{
		get
		{
			lock (_syncLock)
			{
				return _oustandingLocks.ToArray();
			}
		}
	}

	public ExecutingCallerDetail ExecutingCaller => _semaphore.ExecutingCaller;

	public WaitCallerDetail[] WaitQueue => _semaphore.WaitQueue;

	public AsyncLock()
	{
		_semaphore = new AsyncSemaphore(1);
		_asyncLockReleaser = Task.FromResult(new AsyncLockReleaser(this, inList: false));
	}

	public Task<AsyncLockReleaser> LockAsync([CallerMemberName] string memberName = "", [CallerFilePath] string sourceFilePath = "", [CallerLineNumber] int sourceLineNumber = 0)
	{
		Task task = _semaphore.WaitAsync(memberName, sourceFilePath, sourceLineNumber);
		if (!task.IsCompleted)
		{
			addToList();
			return task.ContinueWith((Task _, object state) => new AsyncLockReleaser((AsyncLock)state), this, CancellationToken.None, TaskContinuationOptions.ExecuteSynchronously, TaskScheduler.Default);
		}
		return _asyncLockReleaser;
	}

	private void addToList()
	{
		lock (_syncLock)
		{
			if (!_oustandingLocks.Contains(this))
			{
				_oustandingLocks.Add(this);
			}
		}
	}

	private void removeFromList()
	{
		lock (_syncLock)
		{
			_oustandingLocks.Remove(this);
		}
	}
}
