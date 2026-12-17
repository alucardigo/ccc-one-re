using CCC.Core.DomainObjects;

namespace CCC.Touch.DomainObjects;

public sealed class UpdateSopStaticDataRequest
{
	public long WorkfileId { get; set; }

	public SopWarningLightType? WarningLightsBefore { get; set; }

	public SopWarningLightType? WarningLightsAfter { get; set; }

	public string UpdDocument { get; set; }

	public string Notes { get; set; }
}
