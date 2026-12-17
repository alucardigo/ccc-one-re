using System.Collections.Generic;
using System.Runtime.Serialization;

namespace CCC.Core.DomainObjects;

[DataContract]
public sealed class WorkfileSopData
{
	[DataMember(Name = "p")]
	public List<WorkfileSopPhase> SopPhases { get; set; }

	[DataMember(Name = "b")]
	public SopWarningLightType? WarningLightsBefore { get; set; }

	[DataMember(Name = "a")]
	public SopWarningLightType? WarningLightsAfter { get; set; }

	[DataMember(Name = "uid")]
	public int? UpdDocumentId { get; set; }

	[DataMember(Name = "d")]
	public string UpdDocument { get; set; }

	public WorkfileSopData()
	{
		SopPhases = new List<WorkfileSopPhase>();
	}
}
