using System.Threading.Tasks;

namespace CCC.Touch.Framework.Patterns.Messaging;

public interface IAsyncMessageSubscription
{
	MessageSubscriptionToken SubscriptionToken { get; }

	bool IsAlive { get; }

	Task DeliverAsync(IAsyncMessage message);

	bool ShouldAttemptDelivery(IAsyncMessage message);
}
