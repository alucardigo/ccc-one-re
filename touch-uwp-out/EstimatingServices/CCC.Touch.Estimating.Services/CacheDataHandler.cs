using System;
using CCC.Touch.DomainObjects.Messaging.Interface;

namespace CCC.Touch.Estimating.Services;

internal sealed class CacheDataHandler<T> : CacheDataHandlerBase<T>
{
	public CacheDataHandler(string cacheKey, Func<GetCacheableDataResponse, T> resolver, CacheTypeFlags cacheType, int? repairFacilityId)
		: base(cacheKey, resolver, cacheType, repairFacilityId)
	{
	}
}
