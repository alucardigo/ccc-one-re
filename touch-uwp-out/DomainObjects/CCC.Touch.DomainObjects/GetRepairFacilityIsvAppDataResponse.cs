using System.Collections.Generic;

namespace CCC.Touch.DomainObjects;

public sealed class GetRepairFacilityIsvAppDataResponse
{
	public List<RepairFacilityIsvAppData> IsvAppDataList;

	public GetRepairFacilityIsvAppDataResponse()
	{
		IsvAppDataList = new List<RepairFacilityIsvAppData>();
	}
}
