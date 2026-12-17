using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Labor;

public enum LaborType
{
	[Display(Name = "Body", ShortName = "Body")]
	LAB = 1,
	[Display(Name = "Diagnostic", ShortName = "Diag")]
	LAD,
	[Display(Name = "Electrical", ShortName = "Elec")]
	LAE,
	[Display(Name = "Refinish", ShortName = "Ref")]
	LAR,
	[Display(Name = "Structural", ShortName = "Struc")]
	LAS,
	[Display(Name = "Frame", ShortName = "Frame")]
	LAF,
	[Display(Name = "Mechanical", ShortName = "Mech")]
	LAM,
	[Display(Name = "Glass", ShortName = "Glass")]
	LAG,
	[Display(Name = "User Defined", ShortName = "UD")]
	LAU,
	[Display(Name = "Labor Total", ShortName = "Total")]
	LAT,
	[Display(Name = "User Defined Type 1", ShortName = "UD1")]
	LA1,
	[Display(Name = "User Defined Type 2", ShortName = "UD2")]
	LA2,
	[Display(Name = "User Defined Type 3", ShortName = "UD3")]
	LA3,
	[Display(Name = "User Defined Type 4", ShortName = "UD4")]
	LA4
}
