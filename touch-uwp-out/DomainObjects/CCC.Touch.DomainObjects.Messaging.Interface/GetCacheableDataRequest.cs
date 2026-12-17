using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class GetCacheableDataRequest
{
	public bool IsClientStartup { get; set; }

	public int VersionNumber { get; set; }

	public bool IncludeReferenceData { get; set; }

	public bool IncludeCacheableRepairerData { get; set; }

	public bool IncludeCacheableRepairFacilityData { get; set; }

	public int RepairFacilityId { get; set; }

	public List<ReferenceDataComponent> ReferenceDataList { get; set; }

	public GetCacheableDataRequest()
	{
		ReferenceDataList = new List<ReferenceDataComponent>();
	}
}
