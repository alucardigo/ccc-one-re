using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Messaging;

public sealed class GetPreferredVendorsByVehicleRequest
{
	private string _vehicleMakeCode;

	public int RepairFacilityId { get; set; }

	public string VehicleMakeCode
	{
		get
		{
			return _vehicleMakeCode;
		}
		set
		{
			Guard.AssertIsValidString("VehicleMakeCode", value, 1, 4);
			_vehicleMakeCode = value;
		}
	}
}
