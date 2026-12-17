using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.User;

public sealed class AppUser
{
	private int? _id;

	private string _userName;

	private string _password;

	private bool _isActive;

	private List<int> _roleIDs = new List<int>();

	public int? ID
	{
		get
		{
			return _id;
		}
		set
		{
			_id = value;
		}
	}

	public string UserName
	{
		get
		{
			return _userName;
		}
		set
		{
			_userName = value;
		}
	}

	public string Password
	{
		get
		{
			return _password;
		}
		set
		{
			_password = value;
		}
	}

	public bool IsActive
	{
		get
		{
			return _isActive;
		}
		set
		{
			_isActive = value;
		}
	}

	public List<int> RoleIDs
	{
		get
		{
			return _roleIDs;
		}
		set
		{
			_roleIDs = value;
		}
	}
}
