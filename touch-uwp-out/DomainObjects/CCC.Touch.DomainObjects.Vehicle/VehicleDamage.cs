using System.Collections.Generic;
using CCC.Touch.DomainObjects.Vehicles;

namespace CCC.Touch.DomainObjects.Vehicle;

public sealed class VehicleDamage
{
	public List<ImpactCode> ConfiguredImpactCodes { get; set; }

	public Drivability Drivability { get; set; }

	public string ImpactNotes { get; set; }

	public PointOfImpact? PrimaryPointOfImpact { get; set; }

	public string PriorDamageNotes { get; set; }

	public PointOfImpact? SecondaryPointOfImpact { get; set; }

	public string AirbagsDeployedList { get; set; }

	public string SmartContext { get; set; }

	public string AddDamageManager { get; set; }

	public string DamageDefaultFlag { get; set; }

	public string DamageIndicator { get; set; }

	public bool? DamageEstimateIndicator { get; set; }

	public string DamageAmount { get; set; }

	public string DamagedVehicleLocation { get; set; }

	public VehicleDamage()
	{
		ConfiguredImpactCodes = new List<ImpactCode>();
	}
}
