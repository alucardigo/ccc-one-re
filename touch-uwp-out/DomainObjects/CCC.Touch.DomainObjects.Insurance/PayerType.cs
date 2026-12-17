using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Insurance;

public enum PayerType : byte
{
	[Display(Name = "Fleet")]
	Fleet = 1,
	[Display(Name = "Insurance Company")]
	InsuranceCompany,
	[Display(Name = "Internal")]
	Internal,
	[Display(Name = "Other")]
	Other,
	[Display(Name = "Self Pay")]
	SelfPay,
	[Display(Name = "Warranty")]
	Warranty
}
