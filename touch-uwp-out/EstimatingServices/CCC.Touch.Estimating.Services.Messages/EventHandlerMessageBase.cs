using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Services.Messages;

public class EventHandlerMessageBase<TEventArgs> : AsyncMessageBase
{
	public TEventArgs EventArgs { get; private set; }

	public EventHandlerMessageBase(object sender, TEventArgs eventArgs)
		: base(sender)
	{
		EventArgs = eventArgs;
	}
}
