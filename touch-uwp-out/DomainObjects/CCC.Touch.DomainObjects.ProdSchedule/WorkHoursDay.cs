using System;

namespace CCC.Touch.DomainObjects.ProdSchedule;

public class WorkHoursDay
{
	public DayOfWeek DayOfWeek { get; set; }

	public bool IsOpen { get; set; }

	public DateTime? OpenTime { get; set; }

	public DateTime? CloseTime { get; set; }

	public static WorkHoursDay Get(DateTime date, WorkHoursCalendar calendar)
	{
		WorkHoursDay value = null;
		foreach (WorkHoursSpecialDate specialDate in calendar.SpecialDates)
		{
			if (specialDate.ParseDate == date.Date)
			{
				if (specialDate.IsOpen.HasValue)
				{
					value = new WorkHoursDay
					{
						DayOfWeek = date.DayOfWeek,
						IsOpen = specialDate.IsOpen.Value,
						OpenTime = specialDate.OpenTime,
						CloseTime = specialDate.CloseTime
					};
				}
				break;
			}
		}
		if (value == null && !calendar.DefaultWeek.Days.TryGetValue(date.DayOfWeek, out value))
		{
			value = new WorkHoursDay();
			value.DayOfWeek = date.DayOfWeek;
		}
		return value;
	}
}
