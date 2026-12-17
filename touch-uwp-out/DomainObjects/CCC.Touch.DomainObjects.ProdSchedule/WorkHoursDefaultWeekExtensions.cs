using System;

namespace CCC.Touch.DomainObjects.ProdSchedule;

public static class WorkHoursDefaultWeekExtensions
{
	public static double GetAverageWorkingHours(this WorkHoursDefaultWeek week)
	{
		int totalOpenDays = 0;
		double totalOpenHours = 0.0;
		sumOpenWorkDaysAndHours(week, DayOfWeek.Sunday, ref totalOpenDays, ref totalOpenHours);
		sumOpenWorkDaysAndHours(week, DayOfWeek.Monday, ref totalOpenDays, ref totalOpenHours);
		sumOpenWorkDaysAndHours(week, DayOfWeek.Tuesday, ref totalOpenDays, ref totalOpenHours);
		sumOpenWorkDaysAndHours(week, DayOfWeek.Wednesday, ref totalOpenDays, ref totalOpenHours);
		sumOpenWorkDaysAndHours(week, DayOfWeek.Thursday, ref totalOpenDays, ref totalOpenHours);
		sumOpenWorkDaysAndHours(week, DayOfWeek.Friday, ref totalOpenDays, ref totalOpenHours);
		sumOpenWorkDaysAndHours(week, DayOfWeek.Saturday, ref totalOpenDays, ref totalOpenHours);
		if (totalOpenDays == 0)
		{
			return 8.0;
		}
		double num = totalOpenHours / (double)totalOpenDays;
		if (num < 2.0)
		{
			return 8.0;
		}
		return num;
	}

	private static void sumOpenWorkDaysAndHours(WorkHoursDefaultWeek week, DayOfWeek dayOfWeek, ref int totalOpenDays, ref double totalOpenHours)
	{
		if (week.Days[dayOfWeek].IsOpen)
		{
			totalOpenDays++;
			totalOpenHours += week.Days[dayOfWeek].GetOpenHours();
		}
	}
}
