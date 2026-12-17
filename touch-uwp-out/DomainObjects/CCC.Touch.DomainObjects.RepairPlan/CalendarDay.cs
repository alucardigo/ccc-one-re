using System;
using CCC.Touch.DomainObjects.ProdSchedule;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.RepairPlan;

public sealed class CalendarDay
{
	public DateTime Date { get; private set; }

	public WorkHoursDay WorkHoursDay { get; private set; }

	public bool HasDateLabel { get; private set; }

	public string HolidayName { get; private set; }

	public string SpecialDateLabel { get; private set; }

	public bool IsSpecialHours { get; private set; }

	public string ShortDisplayDate => Date.ToString("ddd\nM/d");

	public string DisplayOpenHours
	{
		get
		{
			if (!WorkHoursDay.IsOpen)
			{
				return "CLOSED";
			}
			if (Date == DateTime.Today)
			{
				return string.Format("Today\n{0} - {1}", new object[2]
				{
					WorkHoursDay.OpenTime.Value.ToShortRegionalTimeString(),
					WorkHoursDay.CloseTime.Value.ToShortRegionalTimeString()
				});
			}
			return string.Format("{0} - {1}", new object[2]
			{
				WorkHoursDay.OpenTime.Value.ToShortRegionalTimeString(),
				WorkHoursDay.CloseTime.Value.ToShortRegionalTimeString()
			});
		}
	}

	public string DateLabel => SpecialDateLabel ?? HolidayName;

	public TimeSpan OpenTime
	{
		get
		{
			if (!WorkHoursDay.IsOpen)
			{
				return new TimeSpan(8, 0, 0);
			}
			return WorkHoursDay.OpenTime.Value.TimeOfDay;
		}
	}

	public TimeSpan CloseTime
	{
		get
		{
			if (!WorkHoursDay.IsOpen)
			{
				return new TimeSpan(17, 0, 0);
			}
			return WorkHoursDay.CloseTime.Value.TimeOfDay;
		}
	}

	public double HoursOpen
	{
		get
		{
			if (OpenTime > CloseTime)
			{
				return 8.0;
			}
			return CloseTime.Subtract(OpenTime).TotalHours;
		}
	}

	public static CalendarDay Get(DateTime date, WorkHoursCalendar calendar)
	{
		WorkHoursDay value = null;
		string holidayName = null;
		bool isSpecialHours = false;
		string specialDateLabel = null;
		foreach (WorkHoursHoliday holiday in calendar.Holidays)
		{
			if (holiday.ParseDate == date.Date)
			{
				holidayName = holiday.Name;
				break;
			}
		}
		foreach (WorkHoursSpecialDate specialDate in calendar.SpecialDates)
		{
			if (specialDate.ParseDate == date.Date)
			{
				WorkHoursDay value2;
				if (specialDate.IsOpen.HasValue)
				{
					value = new WorkHoursDay
					{
						DayOfWeek = specialDate.ParseDate.DayOfWeek,
						IsOpen = specialDate.IsOpen.Value,
						OpenTime = specialDate.OpenTime,
						CloseTime = specialDate.CloseTime
					};
					isSpecialHours = true;
				}
				else if (calendar.DefaultWeek.Days.TryGetValue(date.DayOfWeek, out value2))
				{
					value = new WorkHoursDay
					{
						DayOfWeek = specialDate.ParseDate.DayOfWeek,
						IsOpen = value2.IsOpen,
						OpenTime = value2.OpenTime,
						CloseTime = value2.CloseTime
					};
				}
				if (!string.IsNullOrEmpty(specialDate.DateLabel))
				{
					specialDateLabel = specialDate.DateLabel;
				}
				break;
			}
		}
		if (value == null && !calendar.DefaultWeek.Days.TryGetValue(date.DayOfWeek, out value))
		{
			value = new WorkHoursDay();
			value.DayOfWeek = date.DayOfWeek;
		}
		return new CalendarDay(date, value, holidayName, isSpecialHours, specialDateLabel);
	}

	public static DateTime ComputeDurationEndDateTime(WorkHoursCalendar calendar, DateTime startDateTime, decimal durationHours)
	{
		DateTime date = startDateTime;
		double num = (double)durationHours;
		CalendarDay calendarDay = Get(date, calendar);
		date = date.AddHours(calendarDay.HoursUntilOpen(date.TimeOfDay));
		if (calendarDay.HoursUntilClose(date.TimeOfDay) >= num)
		{
			return date.AddHours(num);
		}
		num -= calendarDay.HoursUntilClose(date.TimeOfDay);
		while (num > 0.0)
		{
			date = date.AddDays(1.0);
			calendarDay = Get(date, calendar);
			if (calendarDay.WorkHoursDay.IsOpen)
			{
				if (calendarDay.HoursOpen >= num)
				{
					return date.Date.Add(calendarDay.OpenTime).AddHours(num);
				}
				num -= calendarDay.HoursOpen;
			}
		}
		throw new CCCException("Should never get here!");
	}

	private CalendarDay(DateTime date, WorkHoursDay workHoursDay, string holidayName, bool isSpecialHours, string specialDateLabel)
	{
		IsSpecialHours = isSpecialHours;
		if (!string.IsNullOrEmpty(specialDateLabel))
		{
			HasDateLabel = true;
			SpecialDateLabel = specialDateLabel;
		}
		if (!string.IsNullOrEmpty(holidayName))
		{
			HasDateLabel = true;
			HolidayName = holidayName;
		}
		Date = date;
		WorkHoursDay = workHoursDay;
	}

	public double HoursUntilOpen(TimeSpan timeOfDay)
	{
		if (!(timeOfDay >= OpenTime))
		{
			return OpenTime.Subtract(timeOfDay).TotalHours;
		}
		return 0.0;
	}

	public double HoursUntilClose(TimeSpan timeOfDay)
	{
		if (timeOfDay == OpenTime)
		{
			return HoursOpen;
		}
		if (!(timeOfDay >= CloseTime))
		{
			return CloseTime.Subtract(timeOfDay).TotalHours;
		}
		return 0.0;
	}
}
