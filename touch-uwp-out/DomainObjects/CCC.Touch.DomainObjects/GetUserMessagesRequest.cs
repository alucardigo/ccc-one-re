using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects;

[DataContract]
public sealed class GetUserMessagesRequest
{
	[DataMember(Name = "is")]
	public bool IsSender { get; set; }

	[DataMember(Name = "pn")]
	public int PageNumber { get; set; }

	[DataMember(Name = "rp")]
	public int ResultsPerPage { get; set; }
}
