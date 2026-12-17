using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects;

public sealed class WorkfilePriority
{
	[DataMember(Name = "n")]
	public string Name { get; set; }

	[DataMember(Name = "c")]
	public string Color { get; set; }
}
