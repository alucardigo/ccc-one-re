namespace CCC.Touch.DomainObjects.User.Feedback;

public sealed class FeedbackData
{
	public FeedbackPriority Priority { get; set; }

	public FeedbackSubject Subject { get; set; }

	public FeedbackStatus Status { get; set; }

	public string Description { get; set; }
}
