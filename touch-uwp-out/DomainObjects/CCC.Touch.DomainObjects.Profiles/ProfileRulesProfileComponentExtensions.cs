using System;
using System.Collections.Generic;
using System.Linq;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.Profiles;

public static class ProfileRulesProfileComponentExtensions
{
	public static T GetRuleValueOrDefault<T>(this ProfileRulesProfileComponent component, ProfileRules profileRule, T defaultValue = default(T))
	{
		object obj = (from rule in component.ProfileRules
			where string.Compare(profileRule.GetXmlSerializationAttributeValue(), rule.Key, StringComparison.OrdinalIgnoreCase) == 0
			select rule.Value).FirstOrDefault();
		if (obj != null)
		{
			return (T)obj;
		}
		return defaultValue;
	}

	public static long? GetRuleValueOrDefaultAsLong(this ProfileRulesProfileComponent component, ProfileRules profileRule)
	{
		object obj = (from rule in component.ProfileRules
			where string.Compare(profileRule.GetXmlSerializationAttributeValue(), rule.Key, StringComparison.OrdinalIgnoreCase) == 0
			select rule.Value).FirstOrDefault();
		if (obj != null)
		{
			return long.Parse(obj.ToString());
		}
		return null;
	}
}
