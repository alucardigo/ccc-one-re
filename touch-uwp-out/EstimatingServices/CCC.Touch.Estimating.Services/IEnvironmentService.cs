using System.Collections.Generic;
using CCC.Touch.DomainObjects.Settings;

namespace CCC.Touch.Estimating.Services;

public interface IEnvironmentService
{
	bool IsProductionEnvironment();

	IEnumerable<string> GetNames();

	EnvironmentSetting GetCurrent();

	void SetCurrent(string environmentName);
}
