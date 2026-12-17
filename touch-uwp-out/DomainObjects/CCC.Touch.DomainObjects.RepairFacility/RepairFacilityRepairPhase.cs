using System.Collections.Generic;
using System.Runtime.Serialization;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.RepairFacility;

[DataContract(Name = "rfrp")]
public sealed class RepairFacilityRepairPhase
{
	private string _name;

	private string _description;

	[DataMember(Name = "id")]
	public int? Id { get; set; }

	[DataMember(Name = "oid")]
	public int? OriginalId { get; set; }

	[DataMember(Name = "pid")]
	public int PlanId { get; set; }

	[DataMember(Name = "n")]
	public string Name
	{
		get
		{
			return _name;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("Name", trimmedString, 0, 50, isNullValid: true);
			_name = trimmedString;
		}
	}

	[DataMember(Name = "d")]
	public string Description
	{
		get
		{
			return _description;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("Description", trimmedString, 0, 1000, isNullValid: true);
			_description = trimmedString;
		}
	}

	[DataMember(Name = "fh")]
	public decimal? FixedDurationHours { get; set; }

	[DataMember(Name = "br")]
	public decimal? BurnRate { get; set; }

	[DataMember(Name = "flp")]
	public bool IsFixedLengthPhase => FixedDurationHours.HasValue;

	[DataMember(Name = "lc")]
	public List<RepairFacilityRepairPhaseLaborCalc> LaborCalculations { get; set; }

	[DataMember(Name = "lf")]
	public List<RepairFacilityRepairPhaseLaborFlagRule> LaborFlagRules { get; set; }

	public RepairFacilityRepairPhase()
	{
		LaborCalculations = new List<RepairFacilityRepairPhaseLaborCalc>();
		LaborFlagRules = new List<RepairFacilityRepairPhaseLaborFlagRule>();
	}
}
