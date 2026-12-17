using System.ComponentModel.DataAnnotations;

namespace CCC.Core.DomainObjects;

public enum SopItemStatus : byte
{
	[Display(Name = "Positive")]
	Positive = 1,
	[Display(Name = "Negative")]
	Negative,
	[Display(Name = "Unknown")]
	Unknown,
	[Display(Name = "Not Triggered")]
	NotTriggered
}
