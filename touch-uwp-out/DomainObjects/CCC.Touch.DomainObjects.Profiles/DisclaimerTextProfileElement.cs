namespace CCC.Touch.DomainObjects.Profiles;

public sealed class DisclaimerTextProfileElement
{
	public bool IsKnownDisclaimerType { get; set; }

	public DisclaimerType DisclaimerType { get; set; }

	public string StateCode { get; set; }

	public string Content { get; set; }

	public DisclaimerTextProfileElement Clone()
	{
		return (DisclaimerTextProfileElement)MemberwiseClone();
	}
}
