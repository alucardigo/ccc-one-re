using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Services.Messages;

public sealed class InsuranceDataChangedMessage : AsyncMessageBase
{
	public InsuranceDataChangedMessage(object sender)
		: base(sender)
	{
	}
}
