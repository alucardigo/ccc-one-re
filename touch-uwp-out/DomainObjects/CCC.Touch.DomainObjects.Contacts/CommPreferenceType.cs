using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Contacts;

public enum CommPreferenceType : byte
{
	[Display(Name = "Text")]
	Text = 1,
	[Display(Name = "Email")]
	Email,
	[Display(Name = "Call")]
	Call
}
