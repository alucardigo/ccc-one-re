using CCC.Touch.DomainObjects.Rates;
using CCC.Touch.Framework.Patterns;

namespace CCC.Touch.DomainObjects.Estimating;

public sealed class EstimateLinePdr : ICloneable<EstimateLinePdr>
{
	public int DimeDents { get; set; }

	public int NickelDents { get; set; }

	public int QuarterDents { get; set; }

	public int HalfDents { get; set; }

	public PanelType PanelType { get; set; }

	public EstimateLinePdr Clone()
	{
		return (EstimateLinePdr)MemberwiseClone();
	}
}
