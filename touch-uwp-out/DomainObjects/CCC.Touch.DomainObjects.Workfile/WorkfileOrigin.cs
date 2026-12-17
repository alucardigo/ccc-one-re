using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Workfile;

public enum WorkfileOrigin : byte
{
	[Display(Name = "INTERNAL")]
	Internal = 1,
	[Display(Name = "EXTERNAL")]
	External,
	[Display(Name = "WORKFILE COPY")]
	WorkfileCopy
}
