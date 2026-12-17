using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects.Vehicles;
using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Services.Messages;

public class StandardVehicleChangeCompleteMessage : AsyncMessageBase
{
	public StandardVehicle OldValue { get; private set; }

	public StandardVehicle NewValue { get; private set; }

	public GenericVehicleData GenericData { get; private set; }

	public StandardVehicleChangeCompleteMessage(object sender, StandardVehicle oldValue, StandardVehicle newValue, GenericVehicleData genericData)
		: base(sender)
	{
		OldValue = oldValue;
		NewValue = newValue;
		GenericData = genericData;
	}
}
