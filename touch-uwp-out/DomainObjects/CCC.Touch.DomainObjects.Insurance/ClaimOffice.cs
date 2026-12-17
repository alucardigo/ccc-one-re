using System;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects.Insurance;

public class ClaimOffice : Office
{
	public Guid ClientID { get; set; }

	public TrackableFlag TrackingFlag { get; set; }

	public ClaimOffice()
	{
		ClientID = Guid.NewGuid();
	}
}
