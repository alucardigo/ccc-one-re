using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Workfile;

public enum DealerManagementRepairOrderLinkStatus : byte
{
	[Display(Description = "Pending")]
	Pending = 1,
	[Display(Description = "Linked")]
	Linked,
	[Display(Description = "Failed")]
	Failed,
	[Display(Description = "Unlinked")]
	Unlinked
}
