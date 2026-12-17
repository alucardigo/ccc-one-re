using System;

namespace CCC.Touch.DomainObjects.User;

public class UserLockStamp
{
	private string _machineName;

	public int UserId { get; set; }

	public string MachineName
	{
		get
		{
			return _machineName;
		}
		set
		{
			_machineName = value.SafeLeft(20);
		}
	}

	public DateTime? LockDateTime { get; set; }
}
