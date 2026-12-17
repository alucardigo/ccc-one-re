using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Services.Messages;

public class ReferenceDataUpdatedMessage : AsyncMessageBase
{
	public ReferenceDataUpdatedMessage(object sender)
		: base(sender)
	{
	}
}
