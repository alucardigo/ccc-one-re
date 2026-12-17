using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.User.Feedback;

public enum FeedbackPriority
{
	[Display(Name = "Low")]
	Low = 1,
	[Display(Name = "Normal")]
	Normal,
	[Display(Name = "High")]
	High
}
