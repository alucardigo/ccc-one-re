using System;
using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;
using CCC.Touch.DomainObjects.Messaging;
using CCC.Touch.DomainObjects.Messaging.Interface;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Diagnostics.Tracing;
using CCC.Touch.Framework.Exceptions;
using CCC.Touch.Framework.Patterns.IoC;
using CCC.Touch.Framework.Threading;
using CCC.Touch.Framework.Windows.Web;

namespace CCC.Touch.Estimating.Services;

public sealed class CacheableDataManager : ICacheableDataManager
{
	private readonly IHttpService _httpService;

	private readonly IIdentityService _identityService;

	private readonly Dictionary<string, ICacheDataHandler> _handlers;

	private readonly AsyncLock _asyncLock = new AsyncLock();

	public CacheableDataManager(IContainer container)
	{
		_httpService = container.Resolve<IHttpService>();
		_identityService = container.Resolve<IIdentityService>();
		_handlers = new Dictionary<string, ICacheDataHandler>();
	}

	public Task<bool> IsRefreshRequiredAsync(CacheTypeFlags cacheType, int? repairFacilityId = null)
	{
		return Task.FromResult(_handlers.Values.ToArray().Any((ICacheDataHandler h) => h.CacheType == cacheType && h.RepairFacilityId == repairFacilityId && h.IsExpired));
	}

	public async Task RefreshAsync(CacheTypeFlags cacheTypeFlags)
	{
		await Task.Run(async () =>
		{
			using (await _asyncLock.LockAsync("RefreshAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\Cache\\CacheableDataManager.cs", 41))
			{
				await downloadCacheableDataAsync(cacheTypeFlags);
			}
		});
	}

	public async Task InitializeAsync()
	{
		await Task.Run(async () =>
		{
			using (await _asyncLock.LockAsync("InitializeAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\Cache\\CacheableDataManager.cs", 52))
			{
				await downloadCacheableDataAsync(CacheTypeFlags.All, isStartup: true);
			}
		});
	}

	public void InvalidateCache(CacheTypeFlags cacheType)
	{
		foreach (ICacheDataHandler item in from h in _handlers.Values.ToArray()
			where h.CacheType == cacheType
			select h)
		{
			item.Invalidate();
		}
	}

	public void RegisterHandler<T>(string cacheKey, Func<GetCacheableDataResponse, T> resolver, CacheTypeFlags cacheType, int? repairFacilityId = null, TimeSpan? expirationTime = null)
	{
		Guard.RequireIsNotNullOrWhitespace(cacheKey, "cacheKey");
		if (cacheType == CacheTypeFlags.RepairFacility)
		{
			Guard.Require(repairFacilityId.HasValue, "repairFacilityId");
		}
		if (expirationTime.HasValue)
		{
			_handlers[cacheKey] = new TimedCacheDataHandler<T>(cacheKey, resolver, cacheType, expirationTime.Value, repairFacilityId);
		}
		else
		{
			_handlers[cacheKey] = new CacheDataHandler<T>(cacheKey, resolver, cacheType, repairFacilityId);
		}
	}

	public void RegisterCustomHandler<THandler>(string cacheKey, THandler handler) where THandler : ICacheDataHandler
	{
		Guard.RequireIsNotNullOrWhitespace(cacheKey, "cacheKey");
		Guard.RequireIsNotNull(handler, "handler");
		_handlers[cacheKey] = handler;
	}

	public bool IsCacheExpired(string cacheKey)
	{
		return _handlers[cacheKey].IsExpired;
	}

	public void InvalidateCache(string cacheKey)
	{
		_handlers[cacheKey].Invalidate();
	}

	public async Task<T> GetAsync<T>(string cacheKey, bool cacheOnly = false)
	{
		ICacheDataHandler handler = _handlers[cacheKey];
		Guard.RequireIsNotNull(handler, "handler");
		if (!cacheOnly)
		{
			await Task.Run(async () =>
			{
				using (await _asyncLock.LockAsync("GetAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\Cache\\CacheableDataManager.cs", 117))
				{
					if (handler.IsExpired)
					{
						try
						{
							await downloadCacheableDataAsync(handler.CacheType);
						}
						catch (Exception ex)
						{
							if (ex.IsCommunicationException(WebStatusCodeFactory.GetStatus, out var _))
							{
								Tracer.Error(ex);
								throw;
							}
						}
					}
				}
			}).ConfigureAwait(continueOnCapturedContext: false);
		}
		return await handler.GetDataAsync<T>().ConfigureAwait(continueOnCapturedContext: false);
	}

	private async Task downloadCacheableDataAsync(CacheTypeFlags cacheType, bool isStartup = false)
	{
		GetCacheableDataRequest request = new GetCacheableDataRequest
		{
			RepairFacilityId = _identityService.CurrentLocationId,
			IncludeCacheableRepairerData = cacheType.HasFlag(CacheTypeFlags.Repairer),
			IncludeReferenceData = cacheType.HasFlag(CacheTypeFlags.Reference),
			IncludeCacheableRepairFacilityData = cacheType.HasFlag(CacheTypeFlags.RepairFacility),
			VersionNumber = 63,
			IsClientStartup = isStartup
		};
		ICacheDataHandler[] handlers = (from h in _handlers.Values.ToArray()
			where cacheType.HasFlag(h.CacheType) && (h.RepairFacilityId ?? request.RepairFacilityId) == request.RepairFacilityId
			select h).ToArray();
		ICacheDataHandler[] array = handlers;
		for (int num = 0; num < array.Length; num++)
		{
			await array[num].PopulateRequestAsync(request);
		}
		GetCacheableDataResponse response = await _httpService.PostAsync<GetCacheableDataRequest, GetCacheableDataResponse>(FunctionDefinitionType.GetCacheableData, request);
		array = handlers;
		foreach (ICacheDataHandler handler in array)
		{
			await handler.RefreshCacheAsync(response);
			handler.Reset();
		}
	}
}
