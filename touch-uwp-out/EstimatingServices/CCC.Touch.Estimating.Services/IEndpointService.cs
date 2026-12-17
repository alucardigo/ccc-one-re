using CCC.Touch.DomainObjects.Settings;

namespace CCC.Touch.Estimating.Services;

public interface IEndpointService
{
	ServiceSetting GetSettings(string key);
}
