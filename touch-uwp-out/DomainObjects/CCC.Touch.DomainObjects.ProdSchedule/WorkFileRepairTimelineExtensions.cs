using CCC.Touch.DomainObjects.Workfile.WorkerTask;

namespace CCC.Touch.DomainObjects.ProdSchedule;

public static class WorkFileRepairTimelineExtensions
{
	public static string GetCurrentProductionPhaseName(this WorkFileRepairTimeline timeline, string currentRepairPhase)
	{
		if (timeline.IsTotalLoss)
		{
			return "[Totaled]";
		}
		if (timeline.FileStatus == WorkfileStatus.Closed)
		{
			return "[Completed]";
		}
		if (timeline.RepairPhases.Count <= 0)
		{
			return null;
		}
		if (!timeline.Tasks.IsVehicleIn())
		{
			return "[Scheduled]";
		}
		if (!timeline.Tasks.IsRepairStarted())
		{
			return "[Not Started]";
		}
		string text = currentRepairPhase;
		if (!string.IsNullOrEmpty(text))
		{
			return text;
		}
		if (!timeline.Tasks.IsRepairCompleted())
		{
			return "[In Progress]";
		}
		if (!timeline.Tasks.IsVehicleOut())
		{
			return "[Completed]";
		}
		return "[Delivered]";
	}
}
