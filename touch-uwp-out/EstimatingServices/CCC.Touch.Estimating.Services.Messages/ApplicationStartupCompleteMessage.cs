using System;

namespace CCC.Touch.Estimating.Services.Messages;

public class ApplicationStartupCompleteMessage : EventHandlerMessageBase<EventArgs>
{
	public ApplicationStartupCompleteMessage(object sender, EventArgs e)
		: base(sender, e)
	{
	}
}
