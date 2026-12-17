using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Contacts;

public enum ContactGenderType
{
	[Display(Name = "Male")]
	Male,
	[Display(Name = "Female")]
	Female
}
