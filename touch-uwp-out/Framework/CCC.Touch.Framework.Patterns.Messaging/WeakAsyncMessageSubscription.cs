using System;
using System.Threading.Tasks;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Reflection;

namespace CCC.Touch.Framework.Patterns.Messaging;

internal class WeakAsyncMessageSubscription<TTarget, TMessage> : IAsyncMessageSubscription where TTarget : class where TMessage : class, IAsyncMessage
{
	private readonly WeakReference _target;

	private readonly TaskScheduler _scheduler;

	private readonly DelegateReference _deliveryAction;

	private readonly DelegateReference _messageFilter;

	public bool IsAlive => _target.IsAlive;

	public MessageSubscriptionToken SubscriptionToken { get; protected set; }

	public WeakAsyncMessageSubscription(MessageSubscriptionToken subscriptionToken, TTarget target, Func<TTarget, TMessage, Task> deliveryAction, Func<TTarget, TMessage, bool> messageFilter, TaskScheduler scheduler)
	{
		if (target == null)
		{
			throw new ArgumentNullException("target");
		}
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
		_scheduler = scheduler;
		SubscriptionToken = subscriptionToken;
		_target = new WeakReference(target);
		_deliveryAction = new DelegateReference(deliveryAction, keepReferenceAlive: true);
		_messageFilter = new DelegateReference(messageFilter, keepReferenceAlive: true);
	}

	public Task DeliverAsync(IAsyncMessage message)
	{
		if (!(message is TMessage))
		{
			throw new ArgumentException("Message is not the correct type");
		}
		if (!_target.IsAlive)
		{
			return Task.FromResult(result: false);
		}
		if (message is ICancellableMessage cancellableMessage)
		{
			_ = cancellableMessage.CancellationToken;
		}
		return ((Func<TTarget, TMessage, Task>)_deliveryAction.Target)((TTarget)_target.Target, (TMessage)message);
	}

	public bool ShouldAttemptDelivery(IAsyncMessage message)
	{
		if (!(message is TMessage))
		{
			return false;
		}
		if (!_target.IsAlive)
		{
			return false;
		}
		return ((Func<TTarget, TMessage, bool>)_messageFilter.Target)((TTarget)_target.Target, (TMessage)message);
	}
}
