using System;
using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.WorkerTask;

[Flags]
public enum WorkerTaskStatus
{
	[Display(Description = "Unscheduled")]
	Unscheduled = 1,
	[Display(Description = "Scheduled")]
	Scheduled = 2,
	[Display(Description = "Complete")]
	Complete = 4,
	[Display(Description = "Cancelled")]
	Cancelled = 8
}
