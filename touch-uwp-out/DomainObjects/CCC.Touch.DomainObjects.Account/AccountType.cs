using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Account;

public enum AccountType
{
	[Display(Description = "Part Account")]
	PartAccount = 1,
	[Display(Description = "Labor Account")]
	LaborAccount,
	[Display(Description = "Miscellaneous Account")]
	MiscAccount
}
