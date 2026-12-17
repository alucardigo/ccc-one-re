using System.Threading;

namespace CCC.Touch.Framework.Patterns.Messaging;

public class CancellableGenericMessage<TContent> : AsyncMessageBase, ICancellableMessage, IAsyncMessage
{
	public TContent Content { get; protected set; }

	public CancellationToken CancellationToken { get; private set; }

	public CancellableGenericMessage(object sender, TContent content, CancellationToken cancellationToken)
		: base(sender)
	{
		Content = content;
		CancellationToken = cancellationToken;
	}
}
