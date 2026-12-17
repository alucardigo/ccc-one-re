using System;
using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Framework.Threading;

public sealed class AsyncSemaphore
{
	private class WaitListItem
	{
		public WaitCallerDetail WaitCallerDetail { get; private set; }

		public TaskCompletionSource<bool> CompletionSource { get; private set; }

		public WaitListItem(WaitCallerDetail waitCallerDetail, TaskCompletionSource<bool> completionSource)
		{
			WaitCallerDetail = waitCallerDetail;
			CompletionSource = completionSource;
		}
	}

	private static readonly Task CompletedTask = Task.FromResult(result: true);

	private readonly Queue<WaitListItem> _waitListQueue = new Queue<WaitListItem>();

	private int _semaphoreCount;

	private ExecutingCallerDetail _executingCaller;

	private readonly object _syncRoot = new object();

	public WaitCallerDetail[] WaitQueue
	{
		get
		{
			lock (_syncRoot)
			{
				return (from item in _waitListQueue.ToArray()
					select item.WaitCallerDetail).ToArray();
			}
		}
	}

	public ExecutingCallerDetail ExecutingCaller
	{
		get
		{
			lock (_syncRoot)
			{
				return _executingCaller;
			}
		}
	}

	public AsyncSemaphore(int initialCount)
	{
		Guard.Require<ArgumentOutOfRangeException>(initialCount >= 0, "initialCount");
		_semaphoreCount = initialCount;
	}

	public Task WaitAsync(string memberName, string sourceFilePath, int lineNumber)
	{
		lock (_syncRoot)
		{
			if (_semaphoreCount > 0)
			{
				_semaphoreCount--;
				_executingCaller = new ExecutingCallerDetail(memberName, sourceFilePath, lineNumber);
				return CompletedTask;
			}
			TaskCompletionSource<bool> taskCompletionSource = new TaskCompletionSource<bool>();
			_waitListQueue.Enqueue(new WaitListItem(new WaitCallerDetail(memberName, sourceFilePath, lineNumber), taskCompletionSource));
			return taskCompletionSource.Task;
		}
	}

	public int Release()
	{
		int semaphoreCount = _semaphoreCount;
		TaskCompletionSource<bool> taskCompletionSource = null;
		lock (_syncRoot)
		{
			if (_waitListQueue.Count > 0)
			{
				WaitListItem waitListItem = _waitListQueue.Dequeue();
				_executingCaller = new ExecutingCallerDetail(waitListItem.WaitCallerDetail.MemberName, waitListItem.WaitCallerDetail.SourceFilePath, waitListItem.WaitCallerDetail.LineNumber);
				taskCompletionSource = waitListItem.CompletionSource;
			}
			else
			{
				_semaphoreCount++;
				_executingCaller = null;
				semaphoreCount = _semaphoreCount;
			}
		}
		taskCompletionSource?.SetResult(result: true);
		return semaphoreCount;
	}
}
