using System.Collections.Generic;

namespace CCC.Touch.DomainObjects;

public sealed class ReferenceDataResponse
{
	public List<ReferenceDataComponent> ReferenceDataList { get; set; }

	public ReferenceDataResponse()
	{
		ReferenceDataList = new List<ReferenceDataComponent>();
	}
}
