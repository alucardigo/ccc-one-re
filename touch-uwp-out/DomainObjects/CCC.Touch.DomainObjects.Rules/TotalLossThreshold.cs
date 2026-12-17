using CCC.Touch.DomainObjects.Workfile;

namespace CCC.Touch.DomainObjects.Rules;

public sealed class TotalLossThreshold
{
	public ClaimType ClaimType { get; set; }

	public string Make { get; set; }

	public short StandardPercentage { get; set; }

	public short OlderPercentage { get; set; }

	public short OlderThenYear { get; set; }
}
