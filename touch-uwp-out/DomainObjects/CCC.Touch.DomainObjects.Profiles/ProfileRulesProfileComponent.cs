using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Profiles;

public sealed class ProfileRulesProfileComponent
{
	public Dictionary<string, object> ProfileRules { get; set; }

	public ProfileRulesProfileComponent()
	{
		ProfileRules = new Dictionary<string, object>();
	}
}
