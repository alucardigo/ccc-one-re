using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects;

public enum RepairFacilityMessageTemplateType
{
	[Display(Name = "Email")]
	Email = 1,
	[Display(Name = "Text")]
	Text
}
