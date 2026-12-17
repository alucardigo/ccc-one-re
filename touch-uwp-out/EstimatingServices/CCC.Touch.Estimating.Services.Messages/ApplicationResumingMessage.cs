namespace CCC.Touch.Estimating.Services.Messages;

public class ApplicationResumingMessage : EventHandlerMessageBase<object>
{
	public ApplicationResumingMessage(object sender, object e)
		: base(sender, e)
	{
	}
}
