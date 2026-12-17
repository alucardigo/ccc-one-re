namespace CCC.Touch.DomainObjects.Profiles;

public sealed class DisclaimerTextProfileComponent
{
	public DisclaimerTextProfileElementCollection Disclaimers { get; set; }

	public DisclaimerTextProfileComponent()
	{
		Disclaimers = new DisclaimerTextProfileElementCollection();
	}
}
