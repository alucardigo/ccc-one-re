using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Contacts;

public enum ContactType
{
	[Display(Name = "Vehicle Owner", ShortName = "Vehicle Owner")]
	VehicleOwner = 1,
	[Display(Name = "Supplier", ShortName = "Supplier")]
	Supplier,
	[Display(Name = "Adjuster", ShortName = "Adjuster")]
	Adjuster,
	[Display(Name = "Adjuster", ShortName = "Adjuster")]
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
