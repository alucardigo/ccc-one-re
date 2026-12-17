using System.ComponentModel.DataAnnotations;

namespace CCC.Core.DomainObjects;

public enum SopItemTriggerType
{
	[Display(Description = "Always")]
	Always = 1,
	[Display(Description = "When estimate includes refinish")]
	WhenEstimateIncludesRefinish,
	[Display(Description = "When estimate includes structural labor")]
	WhenEstimateIncludesStructuralLabor,
	[Display(Description = "When airbag replaced")]
	WhenAirbagReplaced,
	[Display(Description = "When converted to repair order")]
	WhenConvertedToRepairOrder,
	[Display(Description = "When estimate includes frame labor")]
	WhenEstimateIncludesFrameLabor,
	[Display(Description = "When estimate includes section operation")]
	WhenEstimateIncludesSectionOperation,
	[Display(Description = "When estimate includes suspension parts")]
	WhenEstimateIncludesSuspensionParts,
	[Display(Description = "When vehicle owner is insured")]
	WhenVehichleOwnerIsInsured,
	[Display(Description = "When supplement exists")]
	WhenSupplementExists,
	[Display(Description = "When workfile closed")]
	WhenWorkfileClosed,
	[Display(Description = "When workfile marked total loss")]
	WhenWorkFileMarkedTotalLoss
}
