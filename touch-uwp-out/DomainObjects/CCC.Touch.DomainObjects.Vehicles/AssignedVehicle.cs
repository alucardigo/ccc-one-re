using System;
using System.Collections.Generic;
using CCC.Touch.DomainObjects.Vehicle;

namespace CCC.Touch.DomainObjects.Vehicles;

public class AssignedVehicle
{
	public List<ImpactCode> ConfiguredImpactCodes { get; set; }

	public string Vin { get; set; }

	public string TypeName { get; set; }

	public short? Year { get; set; }

	public string MakeName { get; set; }

	public string ModelName { get; set; }

	public string ModelNumber { get; set; }

	public string BodyStyleName { get; set; }

	public string EngineName { get; set; }

	public int? MileageIn { get; set; }

	public string VisReferenceUri { get; set; }

	public DateTime? ProductionDate { get; set; }

	public string ExteriorColor { get; set; }

	public string LicenseState { get; set; }

	public string LicensePlate { get; set; }

	public Drivability Drivability { get; set; }

	public string PriorDamageNotes { get; set; }

	public string ImpactNotes { get; set; }

	public PointOfImpact? PrimaryPointOfImpact { get; set; }

	public PointOfImpact? SecondaryPointOfImpact { get; set; }

	public AssignedVehicle()
	{
		ConfiguredImpactCodes = new List<ImpactCode>();
	}
}
