using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects;

[DataContract]
public sealed class SubmitFeedbackResponse
{
	[DataMember(Name = "i")]
	public long FeedbackId { get; set; }
}
