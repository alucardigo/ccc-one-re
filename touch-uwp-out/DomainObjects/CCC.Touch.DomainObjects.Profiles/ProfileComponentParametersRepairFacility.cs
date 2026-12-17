using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Profiles;

public sealed class ProfileComponentParametersRepairFacility
{
	public string LocationId { get; private set; }

	public ProfileComponentParametersRepairFacility(long? locationId)
	{
		Guard.Require(locationId.HasValue, "locationID");
		LocationId = locationId.Value.ToString();
	}
}
