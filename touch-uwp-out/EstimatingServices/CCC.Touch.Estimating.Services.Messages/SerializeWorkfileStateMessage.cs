using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Services.Messages;

public class SerializeWorkfileStateMessage : AsyncMessageBase
{
	public SerializeWorkfileStateMessage(object sender)
		: base(sender)
	{
	}
}
