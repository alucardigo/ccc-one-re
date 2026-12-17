using System;
using System.Collections.Generic;
using System.Threading.Tasks;
using CCC.Touch.DomainObjects.Settings;
using CCC.Touch.Framework.Patterns.IoC;
using Newtonsoft.Json;
using Windows.Data.Json;
using Windows.Storage;

namespace CCC.Touch.Estimating.Services;

public class EnvironmentService : IEnvironmentService
{
	private const string SettingsResourcePath = "ms-appx:///Resources/config.json";

	private string _environmentName;

	private readonly IContainer _container;

	private readonly Dictionary<string, EnvironmentSetting> _environmentSettings;

	public EnvironmentService(IContainer container)
	{
		_container = container;
		_environmentSettings = new Dictionary<string, EnvironmentSetting>();
		Task.Run(async () =>
		{
			foreach (JsonObject item in (IEnumerable<IJsonValue>)(JsonArray)((IDictionary<string, IJsonValue>)JsonConvert.DeserializeObject<JsonObject>(await FileIO.ReadTextAsync((IStorageFile)(object)(await StorageFile.GetFileFromApplicationUriAsync(new Uri("ms-appx:///Resources/config.json")).AsTask<StorageFile>().ConfigureAwait(continueOnCapturedContext: false))).AsTask<string>().ConfigureAwait(continueOnCapturedContext: false)))["Environments"])
			{
				EnvironmentSetting environmentSetting = JsonConvert.DeserializeObject<EnvironmentSetting>(item.Stringify());
				_environmentSettings.Add(environmentSetting.Name, environmentSetting);
			}
		}).Wait();
	}

	public IEnumerable<string> GetNames()
	{
		return _environmentSettings.Keys;
	}

	public EnvironmentSetting GetCurrent()
	{
		if (!tryReadEnvironmentName())
		{
			_environmentName = "PROD";
			_container.Resolve<IGlobalSettingsService>().SetValue("CurrentEnvironment", _environmentName);
		}
		else if (_environmentName != "PROD")
		{
			_environmentName = "PROD";
			_container.Resolve<IGlobalSettingsService>().SetValue("CurrentEnvironment", _environmentName);
		}
		return _environmentSettings[_environmentName];
	}

	public void SetCurrent(string environmentName)
	{
		_environmentName = environmentName;
		_container.Resolve<IGlobalSettingsService>().SetValue("CurrentEnvironment", environmentName);
	}

	public bool IsProductionEnvironment()
	{
		return true;
	}

	private bool tryReadEnvironmentName()
	{
		if (string.IsNullOrEmpty(_environmentName))
		{
			if (!_container.Resolve<IGlobalSettingsService>().TryGetValue<string>("CurrentEnvironment", out var result))
			{
				return false;
			}
			if (!_environmentSettings.ContainsKey(result))
			{
				return false;
			}
			_environmentName = result;
		}
		return true;
	}
}
