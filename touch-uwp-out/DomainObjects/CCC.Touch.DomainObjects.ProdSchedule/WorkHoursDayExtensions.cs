namespace CCC.Touch.DomainObjects.ProdSchedule;

public static class WorkHoursDayExtensions
{
	public static double GetOpenHours(this WorkHoursDay day)
	{
		if (day.IsOpen && day.OpenTime.HasValue && day.CloseTime.HasValue)
		{
			return (day.CloseTime.Value - day.OpenTime.Value).TotalHours;
		}
		return 0.0;
	}
}
