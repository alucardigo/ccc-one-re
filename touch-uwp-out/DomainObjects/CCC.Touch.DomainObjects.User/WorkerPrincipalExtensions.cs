using CCC.Touch.DomainObjects.Messaging;

namespace CCC.Touch.DomainObjects.User;

public static class WorkerPrincipalExtensions
{
	public static RequestAuthorizationData AsRequestAuthorizationData(this WorkerPrincipal workerPrincipal)
	{
		return new RequestAuthorizationData
		{
			CompanyId = workerPrincipal.CompanyData.Id,
			UserId = workerPrincipal.ConcreteIdentity.UserID,
			SessionKey = workerPrincipal.SessionKey
		};
	}
}
