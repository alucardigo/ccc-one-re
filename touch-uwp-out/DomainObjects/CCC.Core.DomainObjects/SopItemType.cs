using System.ComponentModel.DataAnnotations;

namespace CCC.Core.DomainObjects;

public enum SopItemType
{
	[Display(Description = "Pass/Fail")]
	PassFail = 1,
	[Display(Description = "Complete/Incomplete")]
	CompleteIncomplete = 2,
	[Display(Description = "Photo Required - single")]
	PhotoRequired = 3,
	[Display(Description = "Radio Presets")]
	RadioPresets = 4,
	[Display(Description = "Seat Position")]
	SeatPosition = 5,
	[Display(Description = "Convert to RO/Job")]
	ConvertToRO = 6,
	[Display(Description = "Prior Damage")]
	PriorDamage = 7,
	[Display(Description = "Signature")]
	Signature = 9,
	[Display(Description = "Note Required")]
	NoteRequired = 10,
	[Display(Description = "Warning Lights (before)")]
	WarningLightsBefore = 8,
	[Display(Description = "Warning Lights (after)")]
	WarningLightsAfter = 11,
	[Display(Description = "Yes/No")]
	YesNo = 12,
	[Display(Description = "Form Letter")]
	FormLetter = 13
}
