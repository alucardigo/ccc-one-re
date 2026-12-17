using System;
using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.ProdSchedule;

public class WorkHoursCalendar
{
	public const int DefaultOpenHour = 8;

	public const int DefaultCloseHour = 17;

	public readonly WorkHoursDefaultWeek DefaultWeek = new WorkHoursDefaultWeek();

	public readonly List<WorkHoursSpecialDate> SpecialDates = new List<WorkHoursSpecialDate>();

	public readonly List<WorkHoursHoliday> Holidays = new List<WorkHoursHoliday>();

	public int RepairFacilityId { get; set; }

	public string WorkHoursTypeName { get; set; }

	public DateTime BeginDate { get; set; }

	public DateTime EndDate { get; set; }
}
