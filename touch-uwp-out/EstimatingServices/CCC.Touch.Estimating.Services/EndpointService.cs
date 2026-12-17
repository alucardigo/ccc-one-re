using System.Linq;
using CCC.Touch.DomainObjects.Settings;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Patterns.IoC;

namespace CCC.Touch.Estimating.Services;

public class EndpointService : IEndpointService
{
	private readonly IContainer _container;

	public EndpointService(IContainer container)
	{
		_container = container;
	}

	public ServiceSetting GetSettings(string endpointName)
	{
		assertKeyIsValidKey(endpointName);
		return _container.Resolve<IEnvironmentService>().GetCurrent().Endpoints.FirstOrDefault((EndpointSettings endpoint) => endpoint.Name == endpointName)?.ServiceSettings;
	}

	private void assertKeyIsValidKey(string key)
	{
		Guard.Require(EndpointNames.Endpoints.Contains(key), "Invalid Endpoint Key [{0}]", key);
	}
}
