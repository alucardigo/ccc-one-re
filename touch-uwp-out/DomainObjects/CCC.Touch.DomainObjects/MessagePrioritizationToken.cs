using System;
using System.Threading;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

public sealed class MessagePrioritizationToken : IMessagePrioritizationToken, IDisposable
{
	private readonly AutoResetEvent _autoResetEvent;

	private Action<MessagePrioritizationToken> _releaseCallback;

	public Guid Id { get; private set; }

	public MessagePrioritizationToken(Action<MessagePrioritizationToken> releaseCallback)
	{
		Guard.RequireIsNotNull(releaseCallback, "releaseCallback");
		_releaseCallback = releaseCallback;
		Id = Guid.NewGuid();
		_autoResetEvent = new AutoResetEvent(initialState: false);
	}

	public bool WaitOne()
	{
		return _autoResetEvent.WaitOne();
	}

	public bool Set()
	{
		return _autoResetEvent.Set();
	}

	public void Dispose()
	{
		if (_releaseCallback != null)
		{
			_releaseCallback(this);
			_releaseCallback = null;
		}
	}
}
