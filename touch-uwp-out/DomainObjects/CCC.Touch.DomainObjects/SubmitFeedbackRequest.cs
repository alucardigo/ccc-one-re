using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.User.Feedback;

namespace CCC.Touch.DomainObjects;

[DataContract]
public sealed class SubmitFeedbackRequest
{
	[DataMember(Name = "f")]
	public FeedbackData Feedback { get; set; }
}
