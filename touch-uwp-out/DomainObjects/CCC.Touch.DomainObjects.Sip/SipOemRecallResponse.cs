using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Sip;

[DataContract]
public class SipOemRecallResponse
{
	[DataMember(Name = "status")]
	public string Status { get; set; }

	[DataMember(Name = "payload")]
	public SipOemRecallResponsePayload Payload { get; set; }
}
