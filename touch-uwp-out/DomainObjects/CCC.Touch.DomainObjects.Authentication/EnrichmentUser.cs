using System;
using System.Collections.Generic;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Authentication;

public sealed class EnrichmentUser
{
	private string _username;

	private string _firstName;

	private string _lastName;

	private string _displayName;

	public int Id { get; set; }

	public int WorkerId { get; set; }

	public string Username
	{
		get
		{
			return _username;
		}
		set
		{
			Guard.AssertIsValidString("Username", value, 1);
			_username = value;
		}
	}

	public int PayrollRepairFacilityId { get; set; }

	public bool IsServiceWriter { get; set; }

	public Guid SessionKey { get; set; }

	public string FirstName
	{
		get
		{
			return _firstName;
		}
		set
		{
			Guard.AssertIsValidString("FirstName", value, 0, 35);
			_firstName = value;
		}
	}

	public string LastName
	{
		get
		{
			return _lastName;
		}
		set
		{
			Guard.AssertIsValidString("LastName", value, 0, 35);
			_lastName = value;
		}
	}

	public string DisplayName
	{
		get
		{
			return _displayName;
		}
		set
		{
			Guard.AssertIsValidString("DisplayName", value, 0, 50, isNullValid: true);
			_displayName = value;
		}
	}

	public Guid? WorkerAttachmentGuid { get; set; }

	public List<string> PermissionCodes { get; set; }

	public List<int> PermittedLocations { get; set; }

	public EnrichmentUser()
	{
		PermissionCodes = new List<string>();
		PermittedLocations = new List<int>();
	}
}
