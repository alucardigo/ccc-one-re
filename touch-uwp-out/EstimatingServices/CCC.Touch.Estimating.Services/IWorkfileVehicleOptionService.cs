using System.Collections.Generic;
using System.Threading.Tasks;
using CCC.Touch.DomainObjects;
using CCC.Touch.DomainObjects.Vehicle;
using CCC.Touch.DomainObjects.VehicleOptions;
using CCC.Touch.DomainObjects.Workfile;

namespace CCC.Touch.Estimating.Services;

public interface IWorkfileVehicleOptionService
{
	string SelectedVehicleOptions { get; }

	HashSet<string> SearchableVehicleOptions { get; }

	StandardVehicleOptions GetVehicleOptions();

	IEnumerable<VehicleOptionPackage> GetVehiclePackages();

	Task SetSelectedVehicleOptionsAsync(string selectedVehicleOptions, bool signalNotification = true);

	Task<string> GetOptionSetCodeAsync(ClaimType claimType, VehicleType vehicleType);
}
