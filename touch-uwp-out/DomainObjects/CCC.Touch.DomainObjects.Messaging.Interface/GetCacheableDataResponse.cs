using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class GetCacheableDataResponse
{
	public List<ReferenceDataComponent> ReferenceDataList { get; set; }

	public CacheableRepairerData RepairerData { get; set; }

	public CacheableRepairFacilityData RepairFacilityData { get; set; }
}
