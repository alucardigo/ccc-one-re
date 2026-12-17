using System.Threading;
using System.Threading.Tasks;

namespace CCC.Touch.Framework.Threading;

public class AsyncManualResetEvent
{
	private volatile TaskCompletionSource<bool> _taskCompletionSource = new TaskCompletionSource<bool>();

	public Task WaitAsync()
	{
		return _taskCompletionSource.Task;
	}

	public void Set()
	{
		TaskCompletionSource<bool> taskCompletionSource = _taskCompletionSource;
		Task.Factory.StartNew((object s) => ((TaskCompletionSource<bool>)s).TrySetResult(result: true), taskCompletionSource, CancellationToken.None, TaskCreationOptions.PreferFairness, TaskScheduler.Default).Wait();
	}

	public Task SetAsync()
	{
		TaskCompletionSource<bool> taskCompletionSource = _taskCompletionSource;
		return Task.Factory.StartNew((object s) => ((TaskCompletionSource<bool>)s).TrySetResult(result: true), taskCompletionSource, CancellationToken.None, TaskCreationOptions.PreferFairness, TaskScheduler.Default);
	}

	public async void Reset()
	{
		while (true)
		{
			TaskCompletionSource<bool> taskCompletionSource = _taskCompletionSource;
			if (!taskCompletionSource.Task.IsCompleted || Interlocked.CompareExchange(ref _taskCompletionSource, new TaskCompletionSource<bool>(), taskCompletionSource) == taskCompletionSource)
			{
				break;
			}
			await Task.Delay(1).ConfigureAwait(continueOnCapturedContext: false);
		}
	}
}
