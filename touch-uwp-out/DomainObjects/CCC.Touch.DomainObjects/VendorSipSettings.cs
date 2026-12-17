using System.Collections.Generic;
using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects;

[DataContract(Name = "vs")]
public sealed class VendorSipSettings
{
	[DataMember(Name = "i")]
	public long VendorId { get; set; }

	[DataMember(Name = "sl")]
	public Dictionary<string, SipSendLinesType> SendLines { get; set; }

	public VendorSipSettings()
	{
		SendLines = new Dictionary<string, SipSendLinesType>();
	}
}
