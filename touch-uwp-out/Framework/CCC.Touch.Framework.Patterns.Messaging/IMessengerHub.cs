using System;
using System.Threading.Tasks;

namespace CCC.Touch.Framework.Patterns.Messaging;

public interface IMessengerHub
{
	Task PublishParallelAsync<TMessage>(TMessage message) where TMessage : class, IAsyncMessage;

	Task PublishAsync<TMessage>(TMessage message) where TMessage : class, IAsyncMessage;

	MessageSubscriptionToken Subscribe<TTarget, TMessage>(TTarget target, Func<TTarget, TMessage, Task> deliveryAction, Func<TTarget, TMessage, bool> messageFilter = null, IAsyncMessageProxy proxy = null, TaskScheduler scheduler = null) where TTarget : class where TMessage : class, IAsyncMessage;

	MessageSubscriptionToken SubscribeStrong<TMessage>(Func<TMessage, Task> deliveryAction, Func<TMessage, bool> messageFilter = null, IAsyncMessageProxy proxy = null, TaskScheduler scheduler = null) where TMessage : class, IAsyncMessage;

	void Unsubscribe<TMessage>(MessageSubscriptionToken subscriptionToken) where TMessage : class, IAsyncMessage;

	void Unsubscribe(Type messageType, MessageSubscriptionToken subscriptionToken);

	Task<TMessage> WaitForMessageAsync<TMessage>() where TMessage : class, IAsyncMessage;
}
