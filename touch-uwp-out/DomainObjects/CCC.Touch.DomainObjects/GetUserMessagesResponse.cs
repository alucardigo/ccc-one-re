using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.User;

namespace CCC.Touch.DomainObjects;

[DataContract]
public sealed class GetUserMessagesResponse
{
	[DataMember(Name = "um")]
	public UserMessages UserMessages { get; set; }
}
