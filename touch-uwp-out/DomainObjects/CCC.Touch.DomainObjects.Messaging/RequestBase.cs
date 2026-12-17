using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Messaging;

public abstract class RequestBase
{
	[DataMember(Name = "_ver")]
	public int? Version { get; set; }
}
