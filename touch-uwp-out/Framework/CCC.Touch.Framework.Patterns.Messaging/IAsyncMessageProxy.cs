using System.Threading.Tasks;

namespace CCC.Touch.Framework.Patterns.Messaging;

public interface IAsyncMessageProxy
{
	Task DeliverAsync(IAsyncMessage message, IAsyncMessageSubscription subscription);
}
