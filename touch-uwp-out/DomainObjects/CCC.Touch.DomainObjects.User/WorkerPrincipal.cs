using System;
using System.Collections.Generic;
using System.Linq;
using System.Security.Principal;
using CCC.Touch.DomainObjects.Authentication;
using CCC.Touch.DomainObjects.Company;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.User;

public class WorkerPrincipal : IPrincipal
{
	private WorkerIdentity _workerIdentity;

	private Guid _sessionKey;

	private CompanyData _companyData;

	private List<Location> _permittedLocations = new List<Location>();

	private List<Feature> _features = new List<Feature>();

	private List<Permission> _permissions = new List<Permission>();

	public WorkerIdentity ConcreteIdentity
	{
		get
		{
			return _workerIdentity;
		}
		set
		{
			Guard.RequireIsNotNull(value, "workerIdentity");
			_workerIdentity = value;
		}
	}

	public IIdentity Identity => _workerIdentity;

	public int HomeLocationId { get; set; }

	public Guid SessionKey
	{
		get
		{
			return _sessionKey;
		}
		set
		{
			Guard.Require<ArgumentNullException>(value != Guid.Empty, "Guid cannot be empty");
			_sessionKey = value;
		}
	}

	public CompanyData CompanyData
	{
		get
		{
			return _companyData;
		}
		set
		{
			Guard.RequireIsNotNull(value, "companyData");
			_companyData = value;
		}
	}

	public IEnumerable<Location> PermittedLocations
	{
		get
		{
			return _permittedLocations;
		}
		set
		{
			Guard.RequireIsNotNull(value, "PermittedLocations");
			_permittedLocations = new List<Location>(value);
		}
	}

	public IEnumerable<Permission> Permissions
	{
		get
		{
			return _permissions;
		}
		set
		{
			Guard.RequireIsNotNull(value, "permissions");
			_permissions = new List<Permission>(value);
		}
	}

	public IEnumerable<Feature> Features
	{
		get
		{
			return _features;
		}
		set
		{
			Guard.RequireIsNotNull(value, "features");
			_features = new List<Feature>(value);
		}
	}

	[Obsolete("Please use IsPermitted(string locationCode, string permissionCode) instead.")]
	bool IPrincipal.IsInRole(string role)
	{
		throw new Exception("The method or operation is not implemented.");
	}

	public bool IsPermitted(string permissionCode)
	{
		Guard.RequireIsNotNull(permissionCode, "permissionCode");
		return _permissions.Exists((Permission x) => x.Code == permissionCode);
	}

	public bool IsPermitted(IEnumerable<string> permissionCodes)
	{
		Guard.RequireIsNotNull(permissionCodes, "permissionCodes");
		return (from permission in _permissions
			join permissionCode in permissionCodes on permission.Code equals permissionCode
			select permissionCode).Any();
	}

	public bool IsFeatureAllowed(string featureCode)
	{
		Guard.RequireIsNotNull(featureCode, "featureCode");
		return _features.Exists((Feature x) => x.Id == featureCode);
	}
}
