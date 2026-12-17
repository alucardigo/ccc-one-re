using System;
using System.Security.Principal;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.User;

public sealed class WorkerIdentity : IIdentity
{
	private int _workerID;

	private string _username;

	private string _firstName;

	private string _lastName;

	private string _displayName;

	public string AuthenticationType => "Basic authentication";

	public bool IsAuthenticated => true;

	public string Name
	{
		get
		{
			return _username;
		}
		set
		{
			Guard.AssertIsValidString("username", value, 1, 50);
			_username = value;
		}
	}

	public int UserID
	{
		get
		{
			if (!int.TryParse(Name, out var result))
			{
				throw new Exception("Identity name not set!");
			}
			return result;
		}
	}

	public int WorkerID
	{
		get
		{
			return _workerID;
		}
		private set
		{
			_workerID = value;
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
			_displayName = value;
		}
	}

	public string FirstName
	{
		get
		{
			return _firstName;
		}
		set
		{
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
			_lastName = value;
		}
	}

	public WorkerIdentity(int userID, int workerID, string displayName, string firstName, string lastName)
	{
		Name = $"{userID}";
		WorkerID = workerID;
		DisplayName = displayName;
		FirstName = firstName;
		LastName = lastName;
	}
}
