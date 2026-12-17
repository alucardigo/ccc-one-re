using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Parts;

public enum PartType
{
	[Display(Name = "OEM", ShortName = "OEM")]
	PAN = 1,
	[Display(Name = "OEM, Partial", ShortName = "OEM")]
	PAP = 2,
	[Display(Name = "LKQ", ShortName = "Used")]
	PAL = 3,
	[Display(Name = "A/M", ShortName = "A/M")]
	PAA = 4,
	[Display(Name = "Remanufactured", ShortName = "Reman")]
	PAM = 5,
	[Display(Name = "Re-Cored", ShortName = "Recor")]
	PAR = 6,
	[Display(Name = "Re-Chrome", ShortName = "Rechr")]
	PAC = 7,
	[Display(Name = "Existing", ShortName = "Exist")]
	PAE = 8,
	[Display(Name = "Glass", ShortName = "Glass")]
	PAG = 9,
	[Display(Name = "Other", ShortName = "Other")]
	PAO = 10,
	[Display(Name = "Sublet", ShortName = "Sublet")]
	PAS = 11,
	[Display(Name = "Parts Total", ShortName = "Total")]
	PAT = 12,
	[Display(Name = "Parts Sublet", ShortName = "Sublet")]
	PASL = 13,
	[Display(Name = "Optional OEM", ShortName = "Opt OEM")]
	PAND = 15
}
