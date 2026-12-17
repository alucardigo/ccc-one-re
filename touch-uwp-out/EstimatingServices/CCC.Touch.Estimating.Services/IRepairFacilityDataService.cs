using System.Threading.Tasks;
using CCC.Touch.DomainObjects.RepairFacility;

namespace CCC.Touch.Estimating.Services;

public interface IRepairFacilityDataService
{
	Task<RepairFacilitySignatureTemplate[]> GetSignatureTemplatesAsync(int locationId);
}
