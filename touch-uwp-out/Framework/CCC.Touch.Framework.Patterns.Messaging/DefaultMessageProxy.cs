using System.Threading.Tasks;

namespace CCC.Touch.Framework.Patterns.Messaging;

public sealed class DefaultMessageProxy : IAsyncMessageProxy
{
	private static readonly DefaultMessageProxy _instance;

	public static DefaultMessageProxy Instance => _instance;

	public Task DeliverAsync(IAsyncMessage message, IAsyncMessageSubscription subscription)
	{
		return subscription.DeliverAsync(message);
	}

	static DefaultMessageProxy()
	{
		_instance = new DefaultMessageProxy();
	}

	private DefaultMessageProxy()
	{
	}
}
