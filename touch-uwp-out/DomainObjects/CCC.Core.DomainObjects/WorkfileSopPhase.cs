using System.Collections.Generic;
using System.Runtime.Serialization;

namespace CCC.Core.DomainObjects;

[DataContract]
public sealed class WorkfileSopPhase
{
	[DataMember(Name = "id")]
	public int? SopPhaseId { get; set; }

	[DataMember(Name = "sid")]
	public int SopId { get; set; }

	[DataMember(Name = "n")]
	public string Name { get; set; }

	[DataMember(Name = "t")]
	public SopPhaseType Type { get; set; }

	[DataMember(Name = "s")]
	public int Sequence { get; set; }

	[DataMember(Name = "i")]
	public List<WorkfileSopItem> Items { get; set; }

	public WorkfileSopPhase()
	{
		Items = new List<WorkfileSopItem>();
	}
}
