using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Estimating;

public enum OperationType
{
	[Display(Name = "", ShortName = "")]
	OP0 = 1,
	[Display(Name = "Refinish / Repair", ShortName = "Refinish/Repair")]
	OP1,
	[Display(Name = "Remove / Install", ShortName = "Remove/Install")]
	OP2,
	[Display(Name = "Additional Labor", ShortName = "Additional")]
	OP3,
	[Display(Name = "Alignment", ShortName = "Alignment")]
	OP4,
	[Display(Name = "Overhaul", ShortName = "Overhaul")]
	OP5,
	[Display(Name = "Refinish", ShortName = "Refinish")]
	OP6,
	[Display(Name = "Inspect", ShortName = "Inspect")]
	OP7,
	[Display(Name = "Check / Adjust", ShortName = "Check/Adjust")]
	OP8,
	[Display(Name = "Repair", ShortName = "Repair")]
	OP9,
	[Display(Name = "Section", ShortName = "Section")]
	OP10,
	[Display(Name = "Remove / Replace", ShortName = "Remove/Replace")]
	OP11,
	[Display(Name = "Remove / Replace (Partial)", ShortName = "Remove/Replace")]
	OP12,
	[Display(Name = "Additional Costs", ShortName = "Additional")]
	OP13,
	[Display(Name = "Additional Operations", ShortName = "Additional")]
	OP14,
	[Display(Name = "Blend", ShortName = "Blend")]
	OP15,
	[Display(Name = "Sublet", ShortName = "Sublet")]
	OP16,
	[Display(Name = "Related Prior Damage", ShortName = "RPD")]
	OP17,
	[Display(Name = "Appearance Allowance", ShortName = "AA")]
	OP18,
	[Display(Name = "Unrelated Prior Damage", ShortName = "UPD")]
	OP19,
	[Display(Name = "Remove / Reinstall", ShortName = "Remove/Reinstall")]
	OP20,
	[Display(Name = "Remove / Repair", ShortName = "Remove/Repair")]
	OP21,
	[Display(Name = "Repair First, Else Replace", ShortName = "Repair/Replace")]
	OP22,
	[Display(Name = "Redo", ShortName = "Redo")]
	OP23,
	[Display(Name = "Chip Guard", ShortName = "Chip Guard")]
	OP24,
	[Display(Name = "Two Tone", ShortName = "Two Tone")]
	OP25,
	[Display(Name = "Paintless Dent Repair", ShortName = "PDR")]
	OP26
}
