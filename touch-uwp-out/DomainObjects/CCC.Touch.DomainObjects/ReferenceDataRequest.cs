using System.Collections.Generic;

namespace CCC.Touch.DomainObjects;

public sealed class ReferenceDataRequest
{
	public bool IsClientStartup { get; set; }

	public List<ReferenceDataComponent> ReferenceDataList { get; set; }

	public int VersionNumber { get; set; }

	public ReferenceDataRequest()
	{
		ReferenceDataList = new List<ReferenceDataComponent>();
	}
}
