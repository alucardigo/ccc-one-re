namespace CCC.Touch.Framework.Patterns.Messaging;

internal class AsyncSubscriptionItem : SubscriptionItem
{
	public IAsyncMessageProxy AsyncProxy { get; private set; }

	public IAsyncMessageSubscription AsyncSubscription { get; private set; }

	public AsyncSubscriptionItem(IAsyncMessageProxy proxy, IAsyncMessageSubscription subscription)
	{
		AsyncProxy = proxy;
		AsyncSubscription = subscription;
	}
}
