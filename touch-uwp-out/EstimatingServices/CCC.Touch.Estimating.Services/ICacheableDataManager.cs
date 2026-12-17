using System;
using System.Threading.Tasks;
using CCC.Touch.DomainObjects.Messaging.Interface;

namespace CCC.Touch.Estimating.Services;

public interface ICacheableDataManager
{
	Task InitializeAsync();

	Task RefreshAsync(CacheTypeFlags cacheTypeFlags);

	Task<bool> IsRefreshRequiredAsync(CacheTypeFlags cacheType, int? repairFacilityId = null);

	Task<T> GetAsync<T>(string cacheKey, bool cacheOnly = false);

	bool IsCacheExpired(string cacheKey);

	void InvalidateCache(string cacheKey);

	void InvalidateCache(CacheTypeFlags cacheType);

	void RegisterHandler<T>(string cacheKey, Func<GetCacheableDataResponse, T> resolver, CacheTypeFlags cacheTypeFlags, int? repairFacilityId = null, TimeSpan? expirationTime = null);

	void RegisterCustomHandler<THandler>(string cacheKey, THandler handler) where THandler : ICacheDataHandler;
}
