using System;
using CCC.Touch.DomainObjects.Messaging.Interface;

namespace CCC.Touch.Estimating.Services;

internal sealed class TimedCacheDataHandler<T> : CacheDataHandlerBase<T>
{
	private readonly TimeSpan _expirationTime;

	private DateTime _expiratedDateTime;

	public override bool IsExpiredOverride => DateTime.Now > _expiratedDateTime;

	public TimedCacheDataHandler(string cacheKey, Func<GetCacheableDataResponse, T> resolver, CacheTypeFlags cacheType, TimeSpan expirationTime, int? repairFacilityId = null)
		: base(cacheKey, resolver, cacheType, repairFacilityId)
	{
		_expirationTime = expirationTime;
	}

	protected override void ResetOverride()
	{
		base.ResetOverride();
		_expiratedDateTime = DateTime.Now + _expirationTime;
	}
}
