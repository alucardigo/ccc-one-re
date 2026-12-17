using System;
using System.Collections.Generic;
using System.Threading.Tasks;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Patterns.IoC;
using CCC.Touch.Framework.Serialization;
using CCC.Touch.Framework.Threading;
using Newtonsoft.Json;
using Windows.ApplicationModel;
using Windows.Storage;

namespace CCC.Touch.Estimating.Services;

public sealed class ZipCodeService : IZipCodeService
{
	private readonly AsyncLock _asyncLock = new AsyncLock();

	private HashSet<ZipCodeStateRegion> _stateRegions;

	internal IContainer Container { get; private set; }

	public ZipCodeService(IContainer container)
	{
		Guard.Require<ArgumentNullException>(container != null);
		Container = container;
	}

	public ZipCodeStateRegion GetStateCodeRegion(string zipCode)
	{
		cacheDataAsync().Wait();
		foreach (ZipCodeStateRegion stateRegion in _stateRegions)
		{
			if (stateRegion.ZipCodeRange.IsZipInclusive(zipCode))
			{
				return stateRegion;
			}
		}
		throw new CCCException($"Invalid zip code [{zipCode}] detected.");
	}

	private Task cacheDataAsync()
	{
		return Task.Run(async () =>
		{
			using (await _asyncLock.LockAsync("cacheDataAsync", "C:\\CCC ONE Repos\\Windows Touch 8.1\\CCC.Touch.Estimating.Services\\ZipCodeService\\ZipCodeService.cs", 51))
			{
				if (_stateRegions == null)
				{
					List<ZipCodeStateRegion> collection = CCC.Touch.Framework.Serialization.JsonSerializer.Deserialize<List<ZipCodeStateRegion>>(await FileIO.ReadTextAsync((IStorageFile)(object)(await Package.Current.InstalledLocation.GetFileAsync("MockData\\ZipCode\\ZipCodeRegions.json"))), new JsonConverter[0]);
					_stateRegions = new HashSet<ZipCodeStateRegion>(collection);
				}
			}
		});
	}
}
