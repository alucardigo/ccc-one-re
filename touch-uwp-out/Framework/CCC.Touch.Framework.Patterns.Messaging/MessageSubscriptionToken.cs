using System;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.Framework.Patterns.Messaging;

public sealed class MessageSubscriptionToken : IDisposable
{
	private readonly WeakReference _hub;

	private readonly Type _messageType;

	public MessageSubscriptionToken(IMessengerHub hub, Type messageType)
	{
		if (hub == null)
		{
			throw new ArgumentNullException("hub");
		}
		if (!TypeExtensions.IsAssignableFrom(typeof(IAsyncMessage), messageType))
		{
			throw new ArgumentOutOfRangeException("messageType");
		}
		_hub = new WeakReference(hub);
		_messageType = messageType;
	}

	public void Dispose()
	{
		if (_hub.IsAlive && _hub.Target is IMessengerHub messengerHub)
		{
			messengerHub.Unsubscribe(_messageType, this);
		}
		GC.SuppressFinalize(this);
	}
}
