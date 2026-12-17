using System.Threading.Tasks;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects.Vehicles;

namespace CCC.Touch.Estimating.Views.Workfile.Services;

public interface IWorkfileStandardVehicleService
{
	bool IsLegacyStandardVehicle { get; }

	byte? RegionIndex { get; }

	decimal? RegionalValue { get; }

	decimal? TotalLossThresholdPercent { get; }

	short? VehicleYear { get; }

	StandardVehicle CurrentStandardVehicle { get; }

	GenericVehicleData GenericVehicleData { get; }

	Task SetStandardVehicleAsync(StandardVehicle standardVehicle, GenericVehicleData genericVehicleData);
}
