using System;

namespace CCC.Touch.DomainObjects;

public sealed class ServerTimeReferenceData : IReferenceData
{
	public DateTime ModifiedDateTime { get; set; }

	public ServerTimeReferenceData()
	{
	}

	public ServerTimeReferenceData(DateTime modifiedDateTime)
	{
		ModifiedDateTime = modifiedDateTime;
	}
}
