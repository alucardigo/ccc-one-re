using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Contacts;

public enum ContactDisplayType
{
	[Display(Name = "Vehicle Owner - Insured", ShortName = "Vehicle Owner")]
	VehicleOwnerInsured,
	[Display(Name = "Vehicle Owner - Claimant", ShortName = "Vehicle Owner")]
	VehicleOwnerClaimant,
	[Display(Name = "Supplier", ShortName = "Supplier")]
	Supplier,
	[Display(Name = "Adjuster", ShortName = "Adjuster")]
	Adjuster,
	[Display(Name = "Attorney", ShortName = "Attorney")]
	Attorney,
	[Display(Name = "Insured", ShortName = "Insured")]
	Insured,
	[Display(Name = "Lienholder", ShortName = "Lienholder")]
	Lienholder,
	[Display(Name = "Police", ShortName = "Police")]
	Police,
	[Display(Name = "Other", ShortName = "Other")]
	Other,
	[Display(Name = "Vehicle Driver", ShortName = "Vehicle Driver")]
	VehicleDriver,
	[Display(Name = "Witness", ShortName = "Witness")]
	Witness,
	[Display(Name = "Estimator", ShortName = "Estimator")]
	Estimator,
	[Display(Name = "Insurance", ShortName = "Insurance")]
	Insurance,
	[Display(Name = "Rental", ShortName = "Rental")]
	Rental
}
