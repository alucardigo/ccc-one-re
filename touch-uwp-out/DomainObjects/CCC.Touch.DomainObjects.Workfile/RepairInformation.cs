using System;

namespace CCC.Touch.DomainObjects.Workfile;

public class RepairInformation
{
	public RepairInformationRepairFacility RepairFacility { get; set; }

	public DateTime? ScheduledIn { get; set; }

	public DateTime? ScheduledOut { get; set; }
}
