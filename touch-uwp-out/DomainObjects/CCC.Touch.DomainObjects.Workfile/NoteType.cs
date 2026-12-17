using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Workfile;

public enum NoteType
{
	[Display(Description = "None", Name = "NONE")]
	None,
	[Display(Description = "Printed Workfile", Name = "PRINTED_WORKFILE")]
	PrintedWorkfile,
	[Display(Description = "Internal Workfile", Name = "INTERNAL_WORKFILE")]
	InternalWorkfile
}
