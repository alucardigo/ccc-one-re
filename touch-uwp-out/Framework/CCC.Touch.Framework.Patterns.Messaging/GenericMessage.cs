namespace CCC.Touch.Framework.Patterns.Messaging;

public class GenericMessage<TContent> : AsyncMessageBase
{
	public TContent Content { get; protected set; }

	public GenericMessage(object sender, TContent content)
		: base(sender)
	{
		Content = content;
	}
}
