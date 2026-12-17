using System;
using System.Collections.Generic;
using System.Linq;
using System.Threading;
using System.Threading.Tasks;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.Framework.Patterns.Messaging;

public sealed class MessengerHub : IMessengerHub
{
	private readonly Dictionary<Type, List<AsyncSubscriptionItem>> _asyncSubscriptions = new Dictionary<Type, List<AsyncSubscriptionItem>>();

	private readonly object _subscriptionsPadlock = new object();

	public Task<TMessage> WaitForMessageAsync<TMessage>() where TMessage : class, IAsyncMessage
	{
		TaskCompletionSource<TMessage> tcs = new TaskCompletionSource<TMessage>();
		MessageSubscriptionToken token = null;
		token = SubscribeStrong((TMessage message) =>
		{
			token.Dispose();
			tcs.SetResult(message);
			return Task.FromResult(result: true);
		});
		return tcs.Task;
	}

	public Task PublishParallelAsync<TMessage>(TMessage message) where TMessage : class, IAsyncMessage
	{
		Guard.RequireIsNotNull(message, "message");
		return PublishParallelInternalAsync(message);
	}

	public Task PublishAsync<TMessage>(TMessage message) where TMessage : class, IAsyncMessage
	{
		Guard.RequireIsNotNull(message, "message");
		return PublishAsyncInternal(message);
	}

	public MessageSubscriptionToken Subscribe<TTarget, TMessage>(TTarget target, Func<TTarget, TMessage, Task> deliveryAction, Func<TTarget, TMessage, bool> messageFilter = null, IAsyncMessageProxy proxy = null, TaskScheduler scheduler = null) where TTarget : class where TMessage : class, IAsyncMessage
	{
		if (messageFilter == null)
		{
			messageFilter = (TTarget t, TMessage m) => true;
		}
		if (proxy == null)
		{
			proxy = DefaultMessageProxy.Instance;
		}
		if (scheduler == null)
		{
			if (SynchronizationContext.Current == null)
			{
				SynchronizationContext.SetSynchronizationContext(new SynchronizationContext());
			}
			scheduler = TaskScheduler.FromCurrentSynchronizationContext();
		}
		return AddWeakAsyncSubscriptionInternal(target, deliveryAction, messageFilter, proxy, scheduler);
	}

	public MessageSubscriptionToken SubscribeStrong<TMessage>(Func<TMessage, Task> deliveryAction, Func<TMessage, bool> messageFilter = null, IAsyncMessageProxy proxy = null, TaskScheduler scheduler = null) where TMessage : class, IAsyncMessage
	{
		if (messageFilter == null)
		{
			messageFilter = (TMessage m) => true;
		}
		if (proxy == null)
		{
			proxy = DefaultMessageProxy.Instance;
		}
		if (scheduler == null)
		{
			if (SynchronizationContext.Current == null)
			{
				SynchronizationContext.SetSynchronizationContext(new SynchronizationContext());
			}
			scheduler = TaskScheduler.FromCurrentSynchronizationContext();
		}
		return AddStrongAsyncSubscriptionInternal(deliveryAction, messageFilter, proxy, scheduler);
	}

	public void Unsubscribe<TMessage>(MessageSubscriptionToken subscriptionToken) where TMessage : class, IAsyncMessage
	{
		RemoveAsyncSubscriptionInternal<TMessage>(subscriptionToken);
	}

	public void Unsubscribe(Type messageType, MessageSubscriptionToken subscriptionToken)
	{
		RemoveAsyncSubscriptionInternal(messageType, subscriptionToken);
	}

	private MessageSubscriptionToken AddWeakAsyncSubscriptionInternal<TTarget, TMessage>(TTarget target, Func<TTarget, TMessage, Task> deliveryAction, Func<TTarget, TMessage, bool> messageFilter, IAsyncMessageProxy proxy, TaskScheduler scheduler) where TTarget : class where TMessage : class, IAsyncMessage
	{
		if (deliveryAction == null)
		{
			throw new ArgumentNullException("deliveryAction");
		}
		if (messageFilter == null)
		{
			throw new ArgumentNullException("messageFilter");
		}
		if (proxy == null)
		{
			throw new ArgumentNullException("proxy");
		}
		Guard.RequireIsNotNull(scheduler, "scheduler");
		lock (_subscriptionsPadlock)
		{
			if (!_asyncSubscriptions.TryGetValue(typeof(TMessage), out var value))
			{
				value = new List<AsyncSubscriptionItem>();
				_asyncSubscriptions[typeof(TMessage)] = value;
			}
			MessageSubscriptionToken messageSubscriptionToken = new MessageSubscriptionToken(this, typeof(TMessage));
			IAsyncMessageSubscription subscription = new WeakAsyncMessageSubscription<TTarget, TMessage>(messageSubscriptionToken, target, deliveryAction, messageFilter, scheduler);
			value.Add(new AsyncSubscriptionItem(proxy, subscription));
			return messageSubscriptionToken;
		}
	}

	private MessageSubscriptionToken AddStrongAsyncSubscriptionInternal<TMessage>(Func<TMessage, Task> deliveryAction, Func<TMessage, bool> messageFilter, IAsyncMessageProxy proxy, TaskScheduler scheduler) where TMessage : class, IAsyncMessage
	{
		if (deliveryAction == null)
		{
			throw new ArgumentNullException("deliveryAction");
		}
		if (messageFilter == null)
		{
			throw new ArgumentNullException("messageFilter");
		}
		if (proxy == null)
		{
			throw new ArgumentNullException("proxy");
		}
		lock (_subscriptionsPadlock)
		{
			if (!_asyncSubscriptions.TryGetValue(typeof(TMessage), out var value))
			{
				value = new List<AsyncSubscriptionItem>();
				_asyncSubscriptions[typeof(TMessage)] = value;
			}
			MessageSubscriptionToken messageSubscriptionToken = new MessageSubscriptionToken(this, typeof(TMessage));
			IAsyncMessageSubscription subscription = new StrongAsyncMessageSubscription<TMessage>(messageSubscriptionToken, deliveryAction, messageFilter, scheduler);
			value.Add(new AsyncSubscriptionItem(proxy, subscription));
			return messageSubscriptionToken;
		}
	}

	private async Task PublishAsyncInternal<TMessage>(TMessage message) where TMessage : class, IAsyncMessage
	{
		Guard.RequireIsNotNull(message, "message");
		IEnumerable<AsyncSubscriptionItem> asyncSubscriptions = GetAsyncSubscriptions<TMessage>();
		List<AsyncSubscriptionItem> deadSubscriptions = new List<AsyncSubscriptionItem>();
		foreach (AsyncSubscriptionItem sub in asyncSubscriptions)
		{
			if (sub.AsyncSubscription.ShouldAttemptDelivery(message))
			{
				await sub.AsyncProxy.DeliverAsync(message, sub.AsyncSubscription);
			}
			if (!sub.AsyncSubscription.IsAlive)
			{
				deadSubscriptions.Add(sub);
			}
		}
		if (deadSubscriptions.Count > 0)
		{
			IEnumerableExtensions.ForEach(deadSubscriptions, (AsyncSubscriptionItem asyncSubscriptionItem) =>
			{
				RemoveAsyncSubscriptionInternal(message.GetType(), asyncSubscriptionItem.AsyncSubscription.SubscriptionToken);
			});
		}
	}

	private async Task PublishParallelInternalAsync<TMessage>(TMessage message) where TMessage : class, IAsyncMessage
	{
		Guard.RequireIsNotNull(message, "message");
		TMessage closureMessage = message;
		IEnumerable<AsyncSubscriptionItem> asyncSubscriptions = GetAsyncSubscriptions<TMessage>();
		List<AsyncSubscriptionItem> deadSubscriptions = new List<AsyncSubscriptionItem>();
		List<Task> list = new List<Task>();
		try
		{
			foreach (AsyncSubscriptionItem item2 in asyncSubscriptions)
			{
				AsyncSubscriptionItem closureSub = item2;
				Task item = Task.Run(() =>
				{
					if (closureSub.AsyncSubscription.ShouldAttemptDelivery(closureMessage))
					{
						return closureSub.AsyncProxy.DeliverAsync(closureMessage, closureSub.AsyncSubscription);
					}
					if (!closureSub.AsyncSubscription.IsAlive)
					{
						deadSubscriptions.Add(closureSub);
					}
					return Task.FromResult(result: true);
				});
				list.Add(item);
			}
			await Task.WhenAll(list);
		}
		finally
		{
			if (deadSubscriptions.Count > 0)
			{
				IEnumerableExtensions.ForEach(deadSubscriptions, (AsyncSubscriptionItem sub) =>
				{
					RemoveAsyncSubscriptionInternal(message.GetType(), sub.AsyncSubscription.SubscriptionToken);
				});
			}
		}
	}

	private IEnumerable<AsyncSubscriptionItem> GetAsyncSubscriptions<TMessage>()
	{
		lock (_subscriptionsPadlock)
		{
			if (!_asyncSubscriptions.TryGetValue(typeof(TMessage), out var value))
			{
				return new List<AsyncSubscriptionItem>();
			}
			return value.ToList();
		}
	}

	private void RemoveAsyncSubscriptionInternal<TMessage>(MessageSubscriptionToken subscriptionToken) where TMessage : class, IAsyncMessage
	{
		RemoveAsyncSubscriptionInternal(typeof(TMessage), subscriptionToken);
	}

	private void RemoveAsyncSubscriptionInternal(Type messageType, MessageSubscriptionToken subscriptionToken)
	{
		if ((object)messageType == null)
		{
			throw new ArgumentNullException("messageType");
		}
		if (subscriptionToken == null)
		{
			throw new ArgumentNullException("subscriptionToken");
		}
		lock (_subscriptionsPadlock)
		{
			if (_asyncSubscriptions.TryGetValue(messageType, out var currentSubscriptions))
			{
				IEnumerableExtensions.ForEach(currentSubscriptions.Where((AsyncSubscriptionItem sub) => sub.AsyncSubscription.SubscriptionToken == subscriptionToken).ToList(), (AsyncSubscriptionItem sub) =>
				{
					currentSubscriptions.Remove(sub);
				});
			}
		}
	}
}
