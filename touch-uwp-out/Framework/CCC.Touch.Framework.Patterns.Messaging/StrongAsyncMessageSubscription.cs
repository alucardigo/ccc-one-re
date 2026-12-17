using System;
using System.Threading;
using System.Threading.Tasks;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Framework.Patterns.Messaging;

internal class StrongAsyncMessageSubscription<TMessage> : IAsyncMessageSubscription where TMessage : class, IAsyncMessage
{
	private readonly Func<TMessage, Task> _deliveryAction;

	private readonly Func<TMessage, bool> _messageFilter;

	private readonly TaskScheduler _scheduler;

	public bool IsAlive => true;

	public MessageSubscriptionToken SubscriptionToken { get; protected set; }

	public StrongAsyncMessageSubscription(MessageSubscriptionToken subscriptionToken, Func<TMessage, Task> deliveryAction, Func<TMessage, bool> messageFilter, TaskScheduler scheduler)
	{
		if (subscriptionToken == null)
		{
			throw new ArgumentNullException("subscriptionToken");
		}
		if (deliveryAction == null)
		{
			throw new ArgumentNullException("deliveryAction");
		}
		if (messageFilter == null)
		{
			throw new ArgumentNullException("messageFilter");
		}
		Guard.RequireIsNotNull(scheduler, "scheduler");
		SubscriptionToken = subscriptionToken;
		_scheduler = scheduler;
		_deliveryAction = deliveryAction;
		_messageFilter = messageFilter;
	}

	public Task DeliverAsync(IAsyncMessage message)
	{
		if (!(message is TMessage))
		{
			throw new ArgumentException("Message is not the correct type");
		}
		CancellationToken cancellationToken = ((message is ICancellableMessage cancellableMessage) ? cancellableMessage.CancellationToken : default(CancellationToken));
		return Task.Factory.StartNew(() => _deliveryAction(message as TMessage), cancellationToken, TaskCreationOptions.None, _scheduler).Unwrap();
	}

	public bool ShouldAttemptDelivery(IAsyncMessage message)
	{
		if (!(message is TMessage))
		{
			return false;
		}
		return _messageFilter(message as TMessage);
	}
}
