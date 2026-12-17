using System;
using CCC.Touch.DomainObjects.Options;
using CCC.Touch.DomainObjects.Vehicles;

namespace CCC.Touch.DomainObjects.Vehicle;

public sealed class InspectedVehicle
{
	public string ExteriorColor { get; set; }

	public string ExteriorTrim { get; set; }

	public short? FuelIndicatorValue { get; set; }

	public string InteriorColor { get; set; }

	public string ExteriorPaintCode { get; set; }

	public string License { get; set; }

	public DateTime? LicenseExpDate { get; set; }

	public int? MileageIn { get; set; }

	public int? MileageOut { get; set; }

	public Package1 Package1 { get; set; }

	public Package2 Package2 { get; set; }

	public DateTime? ProductionDate { get; set; }

	public SelectedVehicleOptionCollection SelectedOptions { get; set; }

	public StandardVehicleOptionDetailCollection StandardOptions { get; set; }

	public SelectedPackagesCollection SelectedPackages { get; set; }

	public string State { get; set; }

	public VehicleDamage VehicleDamage { get; set; }

	public VehicleDescription VehicleDescription { get; set; }

	public string Vin { get; set; }

	public string VinMessage { get; set; }

	public string VisReferenceId { get; set; }

	public Refurbs Refurbs { get; set; }

	public Ecas Ecas { get; set; }

	public TireCollection Tires { get; set; }

	public InspectedVehicle()
	{
		SelectedOptions = new SelectedVehicleOptionCollection();
		StandardOptions = new StandardVehicleOptionDetailCollection();
		SelectedPackages = new SelectedPackagesCollection();
	}
}
