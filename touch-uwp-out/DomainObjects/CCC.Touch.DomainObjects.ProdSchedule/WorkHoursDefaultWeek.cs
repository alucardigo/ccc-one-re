using System;
using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.ProdSchedule;

public class WorkHoursDefaultWeek
{
	public readonly Dictionary<DayOfWeek, WorkHoursDay> Days = new Dictionary<DayOfWeek, WorkHoursDay>();

	public int RepairFacilityId { get; set; }

	public string WorkHoursTypeName { get; set; }
}
