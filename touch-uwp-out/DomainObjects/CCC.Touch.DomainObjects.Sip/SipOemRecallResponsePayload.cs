using System.Collections.Generic;
using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Sip;

[DataContract]
public class SipOemRecallResponsePayload
{
	[DataMember(Name = "requestId")]
	public long RequestId { get; set; }

	[DataMember(Name = "recallInfo")]
	public List<SipOemRecallInfo> RecallInfo { get; set; }

	public SipOemRecallResponsePayload()
	{
		RecallInfo = new List<SipOemRecallInfo>();
	}
}
