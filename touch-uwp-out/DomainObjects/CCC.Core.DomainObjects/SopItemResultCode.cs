using System.ComponentModel.DataAnnotations;

namespace CCC.Core.DomainObjects;

public enum SopItemResultCode
{
	Success = 0,
	[Display(Name = "Invalid Sop State", Description = "The checklist must be in the Draft state to add an item.")]
	InvalidSopState = 1,
	[Display(Name = "Invalid Phase", Description = "The phase selected no longer exists.")]
	InvalidPhase = 5,
	[Display(Name = "Invalid Region", Description = "The region selected no longer exists.")]
	InvalidRegion = 10,
	[Display(Name = "Invalid Checklist Item", Description = "The checklist item no longer exists.")]
	InvalidSopItem = 15,
	[Display(Name = "Unknown Error", Description = "An unknown error occurred.")]
	UnknownError = -1
}
