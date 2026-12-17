using System.Collections.Generic;
using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.Vehicle;

namespace CCC.Touch.DomainObjects.ReferenceData;

[DataContract]
public sealed class PoiGroupList
{
	[DataMember(Name = "p")]
	public PointOfImpact PointOfImpactId { get; set; }

	[DataMember(Name = "g")]
	public List<short> GroupIds { get; set; }

	public PoiGroupList()
	{
		GroupIds = new List<short>();
	}
}
