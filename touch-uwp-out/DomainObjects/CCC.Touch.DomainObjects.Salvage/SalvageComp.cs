using System;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects.Salvage;

public class SalvageComp : ITrackable
{
	public Guid ClientID { get; set; }

	public TrackableFlag TrackingFlag { get; set; }

	public SalvageComp()
	{
		ClientID = Guid.NewGuid();
	}
}
