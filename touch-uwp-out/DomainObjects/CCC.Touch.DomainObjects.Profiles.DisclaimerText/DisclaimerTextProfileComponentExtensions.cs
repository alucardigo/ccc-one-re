using System;

namespace CCC.Touch.DomainObjects.Profiles.DisclaimerText;

public static class DisclaimerTextProfileComponentExtensions
{
	public static DisclaimerTextProfileElement FindDisclaimer(this DisclaimerTextProfileComponent component, DisclaimerType disclaimerType, string state = null)
	{
		return component.Disclaimers.Find((DisclaimerTextProfileElement match) => match.DisclaimerType == disclaimerType && (string.IsNullOrEmpty(state) || string.Compare(match.StateCode, state, StringComparison.CurrentCulture) == 0));
	}
}
