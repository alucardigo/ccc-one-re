using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Insurance;

public enum AuthorizedToPay
{
	[Display(Name = "Yes")]
	YES,
	[Display(Name = "No")]
	NO,
	[Display(Name = "")]
	UNKNOWN
}
