using System.Collections.Generic;
using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Sip;

[DataContract]
public class SipOemRecallEnabledMakesResponse
{
	[DataMember(Name = "status")]
	public string RequestId { get; set; }

	[DataMember(Name = "payload")]
	public List<string> Makes { get; set; }

	public SipOemRecallEnabledMakesResponse()
	{
		Makes = new List<string>();
	}
}
