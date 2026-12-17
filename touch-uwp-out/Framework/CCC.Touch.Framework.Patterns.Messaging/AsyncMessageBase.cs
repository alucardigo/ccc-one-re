using System;

namespace CCC.Touch.Framework.Patterns.Messaging;

public abstract class AsyncMessageBase : IAsyncMessage
{
	private readonly WeakReference _sender;

	public object Sender
	{
		get
		{
			if (_sender != null)
			{
				return _sender.Target;
			}
			return null;
		}
	}

	protected AsyncMessageBase(object sender)
	{
		if (sender == null)
		{
			throw new ArgumentNullException("sender");
		}
		_sender = new WeakReference(sender);
	}
}
