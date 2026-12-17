using System.Collections.Generic;
using CCC.Touch.DomainObjects;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Estimating.Services.Messaging;

public static class MessagePrioritizationService
{
	private static int _runningSemaphoreCount;

	private static int _maxSemaphoreVisitors = 1;

	private static readonly object _syncLock = new object();

	private static readonly Queue<MessagePrioritizationToken> _normalPriorityQueue = new Queue<MessagePrioritizationToken>();

	private static readonly Queue<MessagePrioritizationToken> _lowPriorityQueue = new Queue<MessagePrioritizationToken>();

	public static void Configure(int maxSemaphoreVisitors)
	{
		Guard.AssertRange("maxSemaphoreVisitors", maxSemaphoreVisitors, 1, int.MaxValue);
		_maxSemaphoreVisitors = maxSemaphoreVisitors;
	}

	public static MessagePrioritizationToken Allocate(MessagePriority messagePriority)
	{
		MessagePrioritizationToken messagePrioritizationToken = new MessagePrioritizationToken(release);
		lock (_syncLock)
		{
			switch (messagePriority)
			{
			case MessagePriority.High:
				_runningSemaphoreCount++;
				messagePrioritizationToken.Set();
				break;
			case MessagePriority.Normal:
				_normalPriorityQueue.Enqueue(messagePrioritizationToken);
				break;
			case MessagePriority.Low:
				_lowPriorityQueue.Enqueue(messagePrioritizationToken);
				break;
			default:
				throw new CCCEnumSwitchException(messagePriority);
			}
			signalNextToken();
			return messagePrioritizationToken;
		}
	}

	private static void release(MessagePrioritizationToken messagePrioritizationToken)
	{
		lock (_syncLock)
		{
			_runningSemaphoreCount--;
			signalNextToken();
		}
	}

	private static void signalNextToken()
	{
		if (_runningSemaphoreCount <= _maxSemaphoreVisitors)
		{
			if (_normalPriorityQueue.Count > 0)
			{
				_runningSemaphoreCount++;
				_normalPriorityQueue.Dequeue().Set();
			}
			else if (_lowPriorityQueue.Count > 0)
			{
				_runningSemaphoreCount++;
				_lowPriorityQueue.Dequeue().Set();
			}
		}
	}
}
