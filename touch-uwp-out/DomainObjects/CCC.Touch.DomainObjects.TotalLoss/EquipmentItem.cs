using System;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects.TotalLoss;

public class EquipmentItem
{
	public Guid ClientID { get; set; }

	public TrackableFlag TrackingFlag { get; set; }

	public object Description { get; set; }

	public EquipmentItem()
	{
		ClientID = Guid.NewGuid();
	}
}
