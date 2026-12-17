using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.User.Feedback;

public enum FeedbackSubject
{
	[Display(Name = "Report a defect", ShortName = "Defect")]
	Defect = 1,
	[Display(Name = "Request a feature", ShortName = "Feature Request")]
	FeatureRequest,
	[Display(Name = "Report a Touch defect", ShortName = "Touch Defect")]
	TouchDefect,
	[Display(Name = "Request a Touch feature", ShortName = "Touch Feature Request")]
	TouchFeatureRequest
}
