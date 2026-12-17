using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Services.Messages;

public sealed class MotorChapterChangedMessage : AsyncMessageBase
{
	public MotorDataBundle MotorDataBundle { get; private set; }

	public MotorChapterChangedMessage(object sender, MotorDataBundle bundle)
		: base(sender)
	{
		MotorDataBundle = bundle;
	}
}
