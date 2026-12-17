using System;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.WorkerTask;

public sealed class WorkerTaskData
{
	private string _comments;

	private DateTime? _finalDueDateTime;

	public long? ID { get; set; }

	public int RepairFacilityID { get; set; }

	public int? AssignedToWorkerID { get; set; }

	public string AssignedToWorkerName { get; set; }

	public WorkerTaskStatus Status { get; set; }

	public string StatusDescription => Status.GetDisplayDescription();

	public DateTime CreatedDateTime { get; set; }

	public int? CreatedByUserID { get; set; }

	public DateTime? ClosedDateTime { get; set; }

	public DateTime? OriginalDueDateTime { get; set; }

	public DateTime? FinalDueDateTime
	{
		get
		{
			return _finalDueDateTime;
		}
		set
		{
			_finalDueDateTime = value;
		}
	}

	public short? DurationMinutes { get; set; }

	public string Comments
	{
		get
		{
			return _comments;
		}
		set
		{
			string text = value.SafeTrim();
			Guard.AssertIsValidString("Comments", text, 0, 1000, isNullValid: true);
			_comments = text;
		}
	}

	public WorkerTaskType Type { get; set; }

	public string TypeDescription => Type.Name;

	public WorkerTaskSource? Source { get; set; }

	public bool? SendAppointmentReminder { get; set; }

	public bool IsClosed
	{
		get
		{
			if (Status != WorkerTaskStatus.Cancelled)
			{
				return Status == WorkerTaskStatus.Complete;
			}
			return true;
		}
	}

	public bool IsOverdue
	{
		get
		{
			if (!IsClosed && FinalDueDateTime.HasValue)
			{
				return DateTime.Now > FinalDueDateTime.Value.AddMinutes(DurationMinutes ?? 0);
			}
			return false;
		}
	}

	public WorkerTaskData()
	{
		Status = WorkerTaskStatus.Unscheduled;
	}
}
