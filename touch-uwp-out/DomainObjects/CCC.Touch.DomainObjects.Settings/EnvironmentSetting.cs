using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Settings;

public class EnvironmentSetting
{
	public string Name { get; set; }

	public string Username { get; set; }

	public string Password { get; set; }

	public List<EndpointSettings> Endpoints { get; set; }
}
