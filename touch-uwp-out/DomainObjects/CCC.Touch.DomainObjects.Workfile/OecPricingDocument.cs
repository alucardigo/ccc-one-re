using System;
using System.Collections.Generic;
using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.Parts;

namespace CCC.Touch.DomainObjects.Workfile;

[DataContract]
public class OecPricingDocument
{
	[DataMember(Name = "w")]
	public Guid OfflineTrackingGuid { get; set; }

	[DataMember(Name = "m")]
	public string MotorChapterId { get; set; }

	[DataMember(Name = "oe")]
	public string OecEstimateId { get; set; }

	[DataMember(Name = "oep")]
	public List<SupplementalMotorPart> OecParts { get; set; }

	[DataMember(Name = "d")]
	public DateTime CreatedDateTime { get; set; }

	public OecPricingDocument()
	{
		OecParts = new List<SupplementalMotorPart>();
	}
}
