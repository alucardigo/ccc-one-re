using System.Collections.Generic;
using System.Threading.Tasks;

namespace CCC.Touch.Framework.Threading;

public sealed class AsyncAutoResetEvent
{
	private static readonly Task CompletedTask = Task.FromResult(result: true);

	private readonly Queue<TaskCompletionSource<bool>> _waitsQueue = new Queue<TaskCompletionSource<bool>>();

	private bool _isSignaled;

	public Task WaitAsync()
	{
		lock (_waitsQueue)
		{
			if (_isSignaled)
			{
				_isSignaled = false;
				return CompletedTask;
			}
			TaskCompletionSource<bool> taskCompletionSource = new TaskCompletionSource<bool>();
			_waitsQueue.Enqueue(taskCompletionSource);
			return taskCompletionSource.Task;
		}
	}

	public void Set()
	{
		TaskCompletionSource<bool> taskCompletionSource = null;
		lock (_waitsQueue)
		{
			if (_waitsQueue.Count > 0)
			{
				taskCompletionSource = _waitsQueue.Dequeue();
			}
			else if (!_isSignaled)
			{
				_isSignaled = true;
			}
		}
		taskCompletionSource?.SetResult(result: true);
	}
}
