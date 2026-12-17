using System.Collections.Generic;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Core.DomainObjects;

public sealed class SopRegion
{
	private string _name;

	private readonly List<SopRegionState> _states = new List<SopRegionState>();

	private readonly List<SopRegionRepairFacility> _repairFacilities = new List<SopRegionRepairFacility>();

	public int? Id { get; set; }

	public int RepairerId { get; set; }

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

	public SopRegionType Type { get; set; }

	public int CreatedByUserId { get; set; }

	public List<SopRegionState> States
	{
		get
		{
			return _states;
		}
		set
		{
			_states.Clear();
			if (value != null)
			{
				_states.AddRange(value);
			}
		}
	}

	public List<SopRegionRepairFacility> RepairFacilities
	{
		get
		{
			return _repairFacilities;
		}
		set
		{
			_repairFacilities.Clear();
			if (value != null)
			{
				_repairFacilities.AddRange(value);
			}
		}
	}
}
