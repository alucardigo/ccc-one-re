using CCC.Touch.DomainObjects.EventLog;
using CCC.Touch.DomainObjects.User;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Estimating.Events.Extensions;

public static class ClaimEventExtensions
{
	public static ClaimEvent InitializeAuthor(this ClaimEvent claimEvent, WorkerPrincipal workerPrincipal)
	{
		Guard.RequireIsNotNull(workerPrincipal, "workerPrincipal");
		claimEvent.EventAuthor = claimEvent.EventAuthor ?? new EventAuthor();
		claimEvent.EventAuthor.FirstName = workerPrincipal.ConcreteIdentity.FirstName;
		claimEvent.EventAuthor.LastName = workerPrincipal.ConcreteIdentity.LastName;
		return claimEvent;
	}
}
