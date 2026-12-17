using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects;

public enum WorkfileStage
{
	[Display(Name = "Lead")]
	Lead = 1,
	[Display(Name = "Opportunity")]
	Opportunity,
	[Display(Name = "Repair Order")]
	RepairOrder,
	[Display(Name = "Pathways 4.5")]
	PathwaysWorkfile,
	[Display(Name = "New Assignment")]
	Assignment,
	[Display(Name = "Copied Workfile")]
	WorkfileCopy,
	[Display(Name = "Supplement Assignment")]
	SupplementAssignment,
	[Display(Name = "Archived Workfile")]
	ArchivedWorkfile
}
