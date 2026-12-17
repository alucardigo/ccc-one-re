using System.Threading;

namespace CCC.Touch.Framework.Patterns.Messaging;

public interface ICancellableMessage : IAsyncMessage
{
	CancellationToken CancellationToken { get; }
}
