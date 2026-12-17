using System;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects.Vehicles;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects.Vehicle;

public class VinsComp
{
	public InspectedVehicle InspectedVehicle { get; set; }

	public AssignedVehicle AssignedVehicle { get; set; }

	public string CrushData { get; set; }

	public Guid ClientID { get; set; }

	public TrackableFlag TrackingFlag { get; set; }

	public VinsComp()
	{
		ClientID = Guid.NewGuid();
	}

	public string GetDescription()
	{
		if (InspectedVehicle == null || InspectedVehicle.VehicleDescription == null)
		{
			return null;
		}
		return VehicleDataUtility.GetDescription(InspectedVehicle.VehicleDescription);
	}

	public MotorChapterOrigin GetChapterOrigin()
	{
		if (InspectedVehicle == null || InspectedVehicle.VehicleDescription == null)
		{
			return MotorChapterOrigin.None;
		}
		return VehicleDataUtility.GetChapterOrigin(InspectedVehicle.VehicleDescription);
	}
}
