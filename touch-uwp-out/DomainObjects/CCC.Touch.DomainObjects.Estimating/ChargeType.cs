using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Estimating;

public enum ChargeType
{
	[Display(Name = "Appearance Allowance", ShortName = "AA")]
	AA = 1,
	[Display(Name = "Related Prior Damage", ShortName = "RPD")]
	RPD,
	[Display(Name = "Betterment", ShortName = "Betterment")]
	OTBE,
	[Display(Name = "Unrelated Prior Damage", ShortName = "UPD")]
	UPD
}
