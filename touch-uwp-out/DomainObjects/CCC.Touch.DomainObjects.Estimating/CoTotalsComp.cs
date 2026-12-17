using System;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects.Estimating;

public sealed class CoTotalsComp : ITrackable
{
	public Guid ClientID { get; set; }

	public TrackableFlag TrackingFlag { get; set; }

	public CoTotalsComp()
	{
		ClientID = Guid.NewGuid();
	}
}
