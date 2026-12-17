using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Worker;

public sealed class Team
{
	private int _id;

	private TeamType _teamType;

	private string _repairFacilityName;

	private string _name;

	private string _description;

	private bool _isActive;

	private bool _isAllocationUsed;

	private int _memberCount;

	public int ID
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

	public TeamType TeamType
	{
		get
		{
			return _teamType;
		}
		set
		{
			_teamType = value;
		}
	}

	public string RepairFacilityName
	{
		get
		{
			return _repairFacilityName;
		}
		set
		{
			_repairFacilityName = value;
		}
	}

	public string Name
	{
		get
		{
			return _name;
		}
		set
		{
			Guard.AssertIsValidString("Name", value, 1, 50);
			_name = value;
		}
	}

	public string Description
	{
		get
		{
			return _description;
		}
		set
		{
			Guard.AssertIsValidString("Description", value, 0, 100, isNullValid: true);
			_description = value;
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

	public bool IsAllocationUsed
	{
		get
		{
			return _isAllocationUsed;
		}
		set
		{
			_isAllocationUsed = value;
		}
	}

	public int MemberCount
	{
		get
		{
			return _memberCount;
		}
		set
		{
			_memberCount = value;
		}
	}
}
