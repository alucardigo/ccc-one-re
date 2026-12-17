using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Services.Messages;

public sealed class VehicleOptionsChangedMessage : AsyncMessageBase
{
	public string OptionGroupCode { get; private set; }

	public VehicleOptionsChangedMessage(object sender, string optionGroupCode)
		: base(sender)
	{
		OptionGroupCode = optionGroupCode;
	}
}
