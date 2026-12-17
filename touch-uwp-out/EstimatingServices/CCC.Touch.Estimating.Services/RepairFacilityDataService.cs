using System.Threading.Tasks;
using CCC.Touch.DomainObjects.RepairFacility;
using CCC.Touch.Framework.Patterns.IoC;

namespace CCC.Touch.Estimating.Services;

public sealed class RepairFacilityDataService : IRepairFacilityDataService
{
	private const string SignatureTemplateCacheKeyFormat = "RepairFacilitySignatureTemplate-{0}";

	private readonly ICacheableDataManager _cacheManager;

	public RepairFacilityDataService(IContainer container)
	{
		_cacheManager = container.Resolve<ICacheableDataManager>();
	}

	public Task<RepairFacilitySignatureTemplate[]> GetSignatureTemplatesAsync(int locationId)
	{
		return _cacheManager.GetAsync<RepairFacilitySignatureTemplate[]>($"RepairFacilitySignatureTemplate-{locationId}");
	}
}
