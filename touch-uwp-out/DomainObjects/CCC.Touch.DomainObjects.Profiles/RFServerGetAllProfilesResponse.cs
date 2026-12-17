using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Profiles;

public class RFServerGetAllProfilesResponse
{
	public bool IsSuccess { get; set; }

	public List<CpmProfile> CpmProfiles { get; set; } = new List<CpmProfile>();
}
