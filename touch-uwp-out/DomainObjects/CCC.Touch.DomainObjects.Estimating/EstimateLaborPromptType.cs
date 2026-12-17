using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Estimating;

public enum EstimateLaborPromptType
{
	[Display(Description = "Always Prompt", Name = "Always Prompt")]
	AlwaysPrompt = 1,
	[Display(Description = "Do Not Prompt", Name = "Do Not Prompt")]
	DoNotPrompt,
	[Display(Description = "Add with Clear Coat", Name = "Add with Clear Coat")]
	AddWithClearCoat,
	[Display(Description = "Add without Clear Coat", Name = "Add without Clear Coat")]
	AddWithoutClearCoat,
	[Display(Description = "Add without Prompt", Name = "Add without Prompt")]
	AddWithoutPrompt,
	[Display(Description = "Prompt Defaults to \"Yes\"", Name = "Prompt Defaults to \"Yes\"")]
	YesDefault,
	[Display(Description = "Prompt Defaults to \"No\"", Name = "Prompt Defaults to \"No\"")]
	NoDefault
}
