using System;
using CCC.Touch.DomainObjects.EventLog;
using CCC.Touch.DomainObjects.User;
using CCC.Touch.Estimating.Events.Extensions;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Estimating.Events;

public static class WorkfileEventFactoryBase
{
	public static ClaimEvent CreateClaimEvent(this WorkerPrincipal workerPrincipal)
	{
		Guard.RequireIsNotNull(workerPrincipal, "workerPrincipal");
		DateTime now = DateTime.Now;
		return new ClaimEvent
		{
			Type = EventType.System,
			Origin = EventOriginType.None,
			CreatedTime = now,
			CreatedTimeUtc = now.ToUniversalTime(),
			ManualTime = now,
			ManualTimeUtc = now.ToUniversalTime(),
			LastUpdateTime = null,
			LastUpdateTimeUtc = null,
			Active = true
		}.InitializeAuthor(workerPrincipal);
	}
}
