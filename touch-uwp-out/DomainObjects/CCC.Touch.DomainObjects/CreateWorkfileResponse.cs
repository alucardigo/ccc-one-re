using System;
using CCC.Touch.DomainObjects.User;
using CCC.Touch.DomainObjects.Workfile;

namespace CCC.Touch.DomainObjects;

public sealed class CreateWorkfileResponse
{
	public WorkfileUpdateResult UpdateResult { get; set; }

	public WorkfileDocument LatestData { get; set; }

	public UserLockStamp UserLockStamp { get; set; }

	public DateTime? LastUpdateDateTime { get; set; }
}
