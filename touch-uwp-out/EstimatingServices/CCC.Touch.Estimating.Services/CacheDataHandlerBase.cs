using System;
using System.Threading.Tasks;
using CCC.Touch.DomainObjects.Messaging.Interface;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Threading;
using CCC.Touch.Framework.Windows.Data;

namespace CCC.Touch.Estimating.Services;

internal abstract class CacheDataHandlerBase<T> : ICacheDataHandler
{
	private readonly string _cacheKey;

	private readonly Func<GetCacheableDataResponse, T> _resolver;

	private bool _isInvalidated;

	public bool IsExpired
	{
		get
		{
			if (!_isInvalidated)
			{
				return IsExpiredOverride;
			}
			return true;
		}
	}

	public CacheTypeFlags CacheType { get; private set; }

	public int? RepairFacilityId { get; private set; }

	public virtual bool IsExpiredOverride => _isInvalidated;

	protected CacheDataHandlerBase(string cacheKey, Func<GetCacheableDataResponse, T> resolver, CacheTypeFlags cacheType, int? repairFacilityId)
	{
		RepairFacilityId = repairFacilityId;
		CacheType = cacheType;
		_isInvalidated = true;
		_cacheKey = cacheKey;
		_resolver = resolver;
	}

	public void Invalidate()
	{
		_isInvalidated = true;
	}

	public void Reset()
	{
		_isInvalidated = false;
		ResetOverride();
	}

	public async Task RefreshCacheAsync(GetCacheableDataResponse response)
	{
		T val = _resolver(response);
		Guard.RequireIsNotNull(val, "data");
		await CacheManager.SetAsync(_cacheKey, val);
	}

	public Task<TData> GetDataAsync<TData>()
	{
		return CacheManager.GetAsync<TData>(_cacheKey);
	}

	public Task PopulateRequestAsync(GetCacheableDataRequest request)
	{
		return TaskResult.Complete;
	}

	protected virtual void ResetOverride()
	{
	}
}
