using CCC.Core.DomainObjects;

namespace CCC.Touch.DomainObjects;

public sealed class UpdateSopStaticDataResponse
{
	public WorkfileSopItem PriorDamageItem { get; set; }

	public WorkfileSopItem WarningLightsBeforeItem { get; set; }

	public WorkfileSopItem WarningLightsAfterItem { get; set; }
}
