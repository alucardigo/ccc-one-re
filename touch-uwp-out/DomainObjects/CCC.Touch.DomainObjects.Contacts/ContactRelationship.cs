using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Contacts;

public enum ContactRelationship
{
	[Display(Name = "Spouse")]
	Spouse = 1,
	[Display(Name = "Relative")]
	Relative,
	[Display(Name = "Friend")]
	Friend,
	[Display(Name = "Other")]
	Other
}
