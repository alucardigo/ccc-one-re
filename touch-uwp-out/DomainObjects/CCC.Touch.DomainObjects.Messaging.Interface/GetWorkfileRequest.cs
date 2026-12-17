using System;
using CCC.Touch.DomainObjects.User;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class GetWorkfileRequest
{
	public WorkfileStage? WorkfileStage { get; set; }

	public long WorkfileId { get; set; }

	public DateTime? LastModifiedDateTimeUtc { get; set; }

	public string StandardVehicleId { get; set; }

	public string MotorChapterId { get; set; }

	public bool AcquireLock { get; set; }

	public bool ForceLockOverride { get; set; }

	public UserLockStamp LockStamp { get; set; }

	public GetWorkfileRequest()
	{
	}

	public GetWorkfileRequest(long workfileId)
	{
		WorkfileStage = null;
		WorkfileId = workfileId;
		LastModifiedDateTimeUtc = null;
	}

	public GetWorkfileRequest(WorkfileStage workfileStage, long workfileId, DateTime? lastModifiedDateTimeUtc)
	{
		WorkfileStage = workfileStage;
		WorkfileId = workfileId;
		LastModifiedDateTimeUtc = lastModifiedDateTimeUtc;
	}
}
