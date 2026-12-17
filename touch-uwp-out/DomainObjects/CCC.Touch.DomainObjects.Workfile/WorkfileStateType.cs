using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Workfile;

public enum WorkfileStateType
{
	[Display(Description = "preliminary")]
	Preliminary,
	[Display(Description = "open")]
	Open,
	[Display(Description = "closed")]
	Closed,
	[Display(Description = "void")]
	Void
}
