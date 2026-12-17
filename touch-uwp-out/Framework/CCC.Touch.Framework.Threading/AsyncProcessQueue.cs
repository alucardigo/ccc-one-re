using System;
using System.Collections.Generic;
using System.Threading;
using System.Threading.Tasks;

namespace CCC.Touch.Framework.Threading;

public class AsyncProcessQueue
{
	private static int _lastId = 1;

	private readonly Queue<Func<Task>> _queue = new Queue<Func<Task>>();

	private readonly object _syncRoot = new object();

	private readonly string _name;

	private CancellationTokenSource _cancelSource;

	private TaskCompletionSource<bool> _tcs;

	public AsyncProcessQueue(string name = null)
	{
		int num = _lastId++;
		if (string.IsNullOrEmpty(name))
		{
			name = num.ToString();
		}
		_name = name;
	}

	public void Enqueue(Func<Task> task)
	{
		lock (_syncRoot)
		{
			_queue.Enqueue(task);
		}
	}

	public void Begin()
	{
		lock (_syncRoot)
		{
			if (_tcs == null || _tcs.Task.Status != TaskStatus.Running)
			{
				_cancelSource = new CancellationTokenSource();
				_tcs = new TaskCompletionSource<bool>();
				Task.Run(() => processQueue(_tcs, _cancelSource.Token), _cancelSource.Token);
			}
		}
	}

	public void Clear()
	{
		lock (_syncRoot)
		{
			Cancel();
			_queue.Clear();
		}
	}

	public void Cancel()
	{
		lock (_syncRoot)
		{
			if (_tcs != null && _tcs.Task.Status != TaskStatus.Canceled && _tcs.Task.Status != TaskStatus.RanToCompletion && _tcs.Task.Status != TaskStatus.Faulted)
			{
				_cancelSource.Cancel();
				_tcs.SetCanceled();
			}
		}
	}

	private async Task processQueue(TaskCompletionSource<bool> tcs, CancellationToken cancelToken)
	{
		try
		{
			while (!cancelToken.IsCancellationRequested)
			{
				Func<Task> func;
				lock (_syncRoot)
				{
					if (_queue.Count == 0)
					{
						break;
					}
					func = _queue.Dequeue();
				}
				await func();
			}
		}
		finally
		{
			lock (_syncRoot)
			{
				if (!cancelToken.IsCancellationRequested)
				{
					tcs.SetResult(result: true);
				}
			}
		}
	}
}
