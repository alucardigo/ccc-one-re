using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Services.Messages;

public class ClearAdvisorDataMessage : AsyncMessageBase
{
	public ClearAdvisorDataMessage(object sender)
		: base(sender)
	{
	}
}
