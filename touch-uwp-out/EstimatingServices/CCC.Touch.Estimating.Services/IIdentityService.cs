using System;
using System.Collections.Generic;
using CCC.Touch.DomainObjects.Authentication;
using CCC.Touch.DomainObjects.User;

namespace CCC.Touch.Estimating.Services;

public interface IIdentityService
{
	bool IsAuthorized { get; }

	IEnumerable<Location> AllLocations { get; }

	Location CurrentLocation { get; }

	int CompanyId { get; }

	int CurrentLocationId { get; set; }

	string DisplayName { get; }

	int HomeLocationId { get; }

	Guid? WorkerAttachmentGuid { get; set; }

	IEnumerable<Location> PermittedLocations { get; }

	WorkerPrincipal Principal { get; }

	UserCredentials UserCredentials { get; }

	IEnumerable<Feature> UserFeatures { get; }

	int UserId { get; }

	IEnumerable<Permission> UserPermissions { get; }

	int WorkerId { get; }

	bool IsPermitted(string code);

	bool IsPermitted(IEnumerable<string> codes);

	bool IsPermittedRole(int id);

	void SetLogonResponse(string username, string password, AuthenticationEnrichment authenticationEnrichment, bool setLocation = true);
}
