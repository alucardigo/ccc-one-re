using CCC.Touch.DomainObjects.User;

namespace CCC.Touch.DomainObjects.Messaging.Interface;

public sealed class ReleaseWorkfileRequest
{
	public long CustomerVisitId { get; set; }

	public long WorkfileId { get; set; }

	public WorkfileStage WorkfileStage { get; set; }

	public UserLockStamp LockStamp { get; set; }
}
