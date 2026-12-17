using System;

namespace CCC.Touch.Framework.Extensions;

public static class DateTimeExtensions
{
	public static string ToShortRegionalTimeString(this DateTime current)
	{
		return removeSeconds(current.ToString());
	}

	public static DateTime SetTime(this DateTime current, DateTime time)
	{
		return current.SetTime(time.Hour, time.Minute, time.Second, time.Millisecond);
	}

	public static DateTime SetTime(this DateTime current, TimeSpan time)
	{
		return current.SetTime(time.Hours, time.Minutes, time.Seconds, time.Milliseconds);
	}

	public static DateTime SetTime(this DateTime current, int hour, int minute)
	{
		return current.SetTime(hour, minute, 0, 0);
	}

	public static DateTime SetTime(this DateTime current, int hour, int minute, int second)
	{
		return current.SetTime(hour, minute, second, 0);
	}

	public static DateTime SetTime(this DateTime current, int hour, int minute, int second, int millisecond)
	{
		return new DateTime(current.Year, current.Month, current.Day, hour, minute, second, millisecond);
	}

	private static string removeSeconds(string timeString)
	{
		string[] array = timeString.Split(':');
		if (array.Length != 3 || array[2].Length < 2)
		{
			return timeString;
		}
		string text = array[2].Substring(2);
		return array[0] + ":" + array[1] + text;
	}

	public static string ToShortDateString(this DateTime dateTime)
	{
		return dateTime.ToString("MM/dd/yyyy");
	}

	public static string ToShortDateString2(this DateTime dateTime)
	{
		return dateTime.ToString("M/dd/yyyy");
	}

	public static string ToShortTimeString(this DateTime dateTime)
	{
		return dateTime.ToString("h:mm tt");
	}
}
