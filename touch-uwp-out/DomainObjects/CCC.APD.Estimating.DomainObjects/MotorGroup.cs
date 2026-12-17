using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

[DataContract]
public sealed class MotorGroup
{
	private short _id;

	private short _order;

	private string _description;

	private string _description1;

	private string _description2;

	private int _vehicleModelFlags;

	private short _vehicleEngineFlags;

	private short _vehicleBeginYear;

	private short _vehicleEndYear;

	private long? _repairMethodsUid;

	[IgnoreDataMember]
	public MotorGroupPrimaryKey PrimaryKey => new MotorGroupPrimaryKey
	{
		GroupID = ID,
		GroupOrder = Order
	};

	[DataMember(Name = "id")]
	public short ID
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

	[IgnoreDataMember]
	public string Description
	{
		get
		{
			if (string.IsNullOrEmpty(_description))
			{
				_description = MotorUtility.GetDescription(Description1, Description2, null, null);
			}
			return _description;
		}
	}

	[DataMember(Name = "d1")]
	public string Description1
	{
		get
		{
			return _description1;
		}
		set
		{
			Guard.AssertIsValidString("Description", value, 1, 40);
			_description1 = value;
		}
	}

	[DataMember(Name = "d2")]
	public string Description2
	{
		get
		{
			return _description2;
		}
		set
		{
			Guard.AssertIsValidString("Description", value, 1, 40, isNullValid: true);
			_description2 = value;
		}
	}

	[DataMember(Name = "o")]
	public short Order
	{
		get
		{
			return _order;
		}
		set
		{
			_order = value;
		}
	}

	[DataMember(Name = "mf")]
	public int VehicleModelFlags
	{
		get
		{
			return _vehicleModelFlags;
		}
		set
		{
			Guard.AssertRange("ModelFlags", value, 1, 134217727);
			_vehicleModelFlags = value;
		}
	}

	[DataMember(Name = "ef")]
	public short VehicleEngineFlags
	{
		get
		{
			return _vehicleEngineFlags;
		}
		set
		{
			Guard.AssertRange("EngineFlags", value, (short)1, (short)2047);
			_vehicleEngineFlags = value;
		}
	}

	[DataMember(Name = "by")]
	public short VehicleBeginYear
	{
		get
		{
			return _vehicleBeginYear;
		}
		set
		{
			Guard.AssertRange("VehicleBeginYear", value, (short)1950, (short)2050);
			_vehicleBeginYear = value;
		}
	}

	[DataMember(Name = "ey")]
	public short VehicleEndYear
	{
		get
		{
			return _vehicleEndYear;
		}
		set
		{
			Guard.AssertRange("VehicleBeginEnd", value, (short)1950, (short)2050);
			_vehicleEndYear = value;
		}
	}

	[DataMember(Name = "uid")]
	public long? RepairMethodsUid
	{
		get
		{
			return _repairMethodsUid;
		}
		set
		{
			_repairMethodsUid = value;
		}
	}
}
