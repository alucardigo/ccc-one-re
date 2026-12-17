using System;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.ProdSchedule;

public static class WorkHoursCalendarExtensions
{
	public static DateTime GetRepairFacilityOpenDateTime(this WorkHoursCalendar calendar, DateTime dateTime)
	{
		WorkHoursDay workHoursDay = WorkHoursDay.Get(dateTime, calendar);
		if (workHoursDay.OpenTime.HasValue)
		{
			DateTime value = workHoursDay.OpenTime.Value;
			return dateTime.SetTime(value.Hour, value.Minute);
		}
		return dateTime.SetTime(8, 0);
	}

	public static DateTime GetRepairFacilityCloseDateTime(this WorkHoursCalendar calendar, DateTime dateTime)
	{
		WorkHoursDay workHoursDay = WorkHoursDay.Get(dateTime, calendar);
		if (workHoursDay.CloseTime.HasValue)
		{
			DateTime value = workHoursDay.CloseTime.Value;
			return dateTime.SetTime(value.Hour, value.Minute);
		}
		return dateTime.SetTime(17, 0);
	}

	public static double GetRepairFacilityOpenHoursInDay(this WorkHoursCalendar calendar, DateTime dateTime)
	{
		DateTime repairFacilityOpenDateTime = calendar.GetRepairFacilityOpenDateTime(dateTime);
		double totalMinutes = (calendar.GetRepairFacilityCloseDateTime(dateTime) - repairFacilityOpenDateTime).TotalMinutes;
		if (totalMinutes < 6.0)
		{
			return calendar.DefaultWeek.GetAverageWorkingHours();
		}
		return totalMinutes / 60.0;
	}
}
