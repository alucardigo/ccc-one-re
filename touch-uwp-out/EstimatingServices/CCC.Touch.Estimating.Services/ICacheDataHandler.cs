using System.Threading.Tasks;
using CCC.Touch.DomainObjects.Messaging.Interface;

namespace CCC.Touch.Estimating.Services;

public interface ICacheDataHandler
{
	bool IsExpired { get; }

	CacheTypeFlags CacheType { get; }

	int? RepairFacilityId { get; }

	void Invalidate();

	void Reset();

	Task RefreshCacheAsync(GetCacheableDataResponse response);

	Task<TData> GetDataAsync<TData>();

	Task PopulateRequestAsync(GetCacheableDataRequest request);
}
